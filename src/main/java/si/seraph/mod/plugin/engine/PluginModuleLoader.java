package si.seraph.mod.plugin.engine;

import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

import kotlin.collections.ArrayDeque;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;

import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.util.KotlinDefaults;

public final class PluginModuleLoader {
   @NotNull
   private final Path baseDir;
   @NotNull
   private final Scriptable scope;
   @NotNull
   private final Function1<String, Object> loadedModule;
   @NotNull
   private final Map<String, Object> moduleCache;
   @NotNull
   private final ArrayDeque<Path> loadingStack;

   public PluginModuleLoader(@NotNull Path baseDir, @NotNull Scriptable scope, @NotNull Function1<? super String, ? extends Object> loadedModule) {
      this.baseDir = baseDir;
      this.scope = scope;
      this.loadedModule = (Function1)loadedModule;
      this.moduleCache = new LinkedHashMap<>();
      this.loadingStack = new ArrayDeque<>();
   }

   public PluginModuleLoader(Path path, Scriptable scriptable, Function1 callback, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(path, scriptable, ((mask & 4) != 0) ? ScriptContextHolder.INSTANCE : callback);
   }

   @Nullable
   public final Object require(@NotNull Context cx, @NotNull String specifier) {
      Object resolved = this.loadedModule.invoke(specifier);
      if (resolved != null) {
         return resolved;
      } else {
         resolved = this.resolveModulePath(specifier);
         if (resolved == null) {
            SeraphInitializer.getLogger().error("Plugin require() failed: could not resolve module '" + specifier + '\'');
            return Context.getUndefinedValue();
         } else {
            Path path = (Path)resolved;
            String cacheKey = path.toString();
            resolved = this.moduleCache.get(cacheKey);
            if (resolved != null) {
               return resolved;
            } else {
               Scriptable scriptable = cx.newObject(this.scope);
               Scriptable moduleObject = cx.newObject(this.scope);
               ScriptableObject.putProperty(moduleObject, "exports", scriptable);
               this.moduleCache.put(cacheKey, scriptable);
               Object property = ScriptableObject.getProperty(this.scope, "module");
               Object previousExports = ScriptableObject.getProperty(this.scope, "exports");
               Object previousFilename = ScriptableObject.getProperty(this.scope, "__filename");
               Object previousDirname = ScriptableObject.getProperty(this.scope, "__dirname");
               ScriptableObject.putProperty(this.scope, "module", moduleObject);
               ScriptableObject.putProperty(this.scope, "exports", scriptable);
               ScriptableObject.putProperty(this.scope, "__filename", path.toString());
               ScriptableObject.putProperty(this.scope, "__dirname", path.getParent().toString());
               this.loadingStack.addLast(path);

               try {
                  String fileName = path.getFileName().toString();
                  String compiledSource = BabelCompiler.INSTANCE
                     .compile(KotlinDefaults.readText(path, null, 1, null), fileName, BabelCompiler.INSTANCE.getCacheDir(this.baseDir));
                  cx.evaluateString(this.scope, compiledSource, fileName, 1, null);
               } finally {
                  this.loadingStack.removeLast();
                  this.restoreGlobal("module", property);
                  this.restoreGlobal("exports", previousExports);
                  this.restoreGlobal("__filename", previousFilename);
                  this.restoreGlobal("__dirname", previousDirname);
               }

               Object finalExports = ScriptableObject.getProperty(moduleObject, "exports");
               this.moduleCache.put(cacheKey, finalExports);
               return finalExports;
            }
         }
      }
   }

   private final void restoreGlobal(String propertyName, Object previous) {
      if (Intrinsics.areEqual(previous, Scriptable.NOT_FOUND)) {
         ScriptableObject.deleteProperty(this.scope, propertyName);
      } else {
         ScriptableObject.putProperty(this.scope, propertyName, previous);
      }
   }

   private final Path resolveModulePath(String specifier) {
      Path currentDir;
      label19: {
         currentDir = this.loadingStack.lastOrNull();
         if (currentDir != null) {
            currentDir = currentDir.getParent();
            if (currentDir != null) {
               break label19;
            }
         }

         currentDir = this.baseDir;
      }

      Path path = currentDir;
      Path exactPath = path.resolve(specifier).normalize();
      LinkOption[] linkOptions = new LinkOption[0];
      if (Files.isRegularFile(exactPath, Arrays.copyOf(linkOptions, linkOptions.length))) {
         return exactPath;
      } else {
         Path jsPath = path.resolve(specifier + ".js").normalize();
         linkOptions = new LinkOption[0];
         return Files.isRegularFile(jsPath, Arrays.copyOf(linkOptions, linkOptions.length)) ? jsPath : null;
      }
   }
}
