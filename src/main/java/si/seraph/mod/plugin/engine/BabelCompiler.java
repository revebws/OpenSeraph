package si.seraph.mod.plugin.engine;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.path.PathsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import lombok.SneakyThrows;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.ContextFactory;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;

import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.util.KotlinDefaults;
import si.seraph.mod.util.KotlinInterop;

public final class BabelCompiler {
   @NotNull
   public static final BabelCompiler INSTANCE = new BabelCompiler();
   @NotNull
   private static final List<String> babelPlugins;
   @NotNull
   private static final String CONSOLE_SHIM = "var console = { log: function () {}, warn: function () {}, error: function () {},\n\tinfo: function () {}, debug: function () {}, trace: function () {} };";
   @NotNull
   private static final ContextFactory contextFactory = new ContextFactory();
   @NotNull
   private static final LinkedHashSet<String> usedCacheKeys = new LinkedHashSet<>();
   @Nullable
   private static Scriptable scriptable;
   private static boolean transpilerUnavailable;

   private BabelCompiler() {
   }

   @NotNull
   public final Path getCacheDir(@NotNull Path pluginDir) {
      return pluginDir.resolve(".compiled");
   }

   @NotNull
   public final String compile(@NotNull String source, @NotNull String fileName, @NotNull Path cacheDir) {
      String cacheKey = this.computeCacheKey(source);
      LinkedHashSet linkedHashSetx = usedCacheKeys;
      synchronized (linkedHashSetx) {
         usedCacheKeys.add(cacheKey);
      }

      String cached = this.readCached(cacheDir, cacheKey);
      if (cached != null) {
         return cached;
      } else {
         String compiled = contextFactory.call(context -> {
            int optimizationLevel = context.getOptimizationLevel();
            int languageVersion = context.getLanguageVersion();
            context.setOptimizationLevel(-1);
            context.setLanguageVersion(200);

            Object result;
            try {
               Scriptable babelScope = INSTANCE.getBabelScope(context);
               if (babelScope != null) {
                  Scriptable scriptable = babelScope;
                  BabelCompiler babelCompiler = INSTANCE;

                  try {
                     result = KotlinInterop.constructResult(babelCompiler.transform(context, scriptable, source));
                  } catch (Throwable throwable) {
                     result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
                  }

                  Throwable failure = KotlinInterop.exceptionOrNullResult(result);
                  if (failure != null) {
                     Throwable compileError = failure;
                     SeraphInitializer.getLogger().error("Could not translate '" + fileName + "' for the plugin engine", compileError);
                  }

                  return (String)(KotlinInterop.getOrNull(result));
               }

               result = null;
            } finally {
               context.setOptimizationLevel(optimizationLevel);
               context.setLanguageVersion(languageVersion);
            }

            return (String)result;
         });
         if (compiled == null) {
            SeraphInitializer.getLogger().warn("Falling back to the limited module rewriter for '" + fileName + '\'');
            return EsModuleTranspiler.INSTANCE.transpile(source);
         } else {
            this.writeCached(cacheDir, cacheKey, compiled);
            return compiled;
         }
      }
   }

   public final void markUsed(@NotNull String source) {
      String cacheKey = this.computeCacheKey(source);
      LinkedHashSet linkedHashSetx = usedCacheKeys;
      synchronized (linkedHashSetx) {
         usedCacheKeys.add(cacheKey);
      }
   }

   public final void pruneCache(@NotNull Path cacheDir) {
      LinkOption[] linkOptions = new LinkOption[0];
      if (Files.exists(cacheDir, Arrays.copyOf(linkOptions, linkOptions.length))) {
         LinkedHashSet linkedHashSetx = usedCacheKeys;
         Set snapshot;
         synchronized (linkedHashSetx) {
            Set keysCopy = CollectionsKt.toSet(usedCacheKeys);
            snapshot = keysCopy;
         }

         Set keptKeys = snapshot;

         Object result;
         try {
            for (Object file : KotlinDefaults.listDirectoryEntries(cacheDir, null, 1, null)) {
               Path path = (Path)file;
               if (Intrinsics.areEqual(PathsKt.getExtension(path), "js") && !keptKeys.contains(StringsKt.removeSuffix(PathsKt.getName(path), ".js"))) {
                  Files.deleteIfExists(path);
               }
            }

            result = KotlinInterop.constructResult(Unit.INSTANCE);
         } catch (Throwable throwable) {
            result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
         }

         Throwable failure = KotlinInterop.exceptionOrNullResult(result);
         if (failure != null) {
            Throwable pruneError = failure;
            SeraphInitializer.getLogger().warn("Could not tidy the plugin compilation cache", pruneError);
         }
      }
   }

   public final void clearUsedKeys() {
      LinkedHashSet linkedHashSetx = usedCacheKeys;
      synchronized (linkedHashSetx) {
         usedCacheKeys.clear();
      }
   }

   private final String transform(Context context, Scriptable scriptable, String source) {
      ScriptableObject.putProperty(scriptable, "__seraphSource", source);
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("{ plugins: [");
      stringBuilder.append(KotlinDefaults.joinToString(babelPlugins, ",", null, null, 0, null, it -> '\'' + it + '\'', 30, null));
      stringBuilder.append("], sourceType: 'unambiguous', compact: false, babelrc: false, configFile: false }");
      String options = stringBuilder.toString();
      Object transformed = context.evaluateString(scriptable, "Babel.transform(__seraphSource, " + options + ").code", "seraph-transpiler", 1, null);
      return Context.toString(transformed);
   }

   private final Scriptable getBabelScope(Context context) {
      Scriptable existingScope = scriptable;
      if (existingScope != null) {
         return existingScope;
      } else if (transpilerUnavailable) {
         return null;
      } else {
         InputStream resourceAsStream = this.getClass().getResourceAsStream("/si/seraph/mod/babel.min.js");
         String loadedScript;
         if (resourceAsStream != null) {
            InputStream inputStream = resourceAsStream;
            Throwable throwable = null;

            String scriptText;
            try {
               InputStream stream = inputStream;
               scriptText = new String(ByteStreamsKt.readBytes(stream), Charsets.UTF_8);
            } catch (Throwable readError) {
               throwable = readError;
               throw readError;
            } finally {
               CloseableKt.closeFinally(inputStream, throwable);
            }

            loadedScript = scriptText;
         } else {
            loadedScript = null;
         }

         String babelScript = loadedScript;
         if (babelScript == null) {
            SeraphInitializer.getLogger().error("The bundled transpiler is missing from this build; modern plugin syntax will not work");
            transpilerUnavailable = true;
            return null;
         } else {
            long startTime = System.currentTimeMillis();
            ScriptableObject scriptableObject = context.initStandardObjects();

            Object result;
            try {
               context.evaluateString(scriptableObject, CONSOLE_SHIM, "console-shim", 1, null);
               result = KotlinInterop.constructResult(context.evaluateString(scriptableObject, babelScript, "babel.min.js", 1, null));
            } catch (Throwable throwable) {
               result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
            }

            Throwable startupError = KotlinInterop.exceptionOrNullResult(result);
            if (startupError != null) {
               SeraphInitializer.getLogger().error("Could not start the bundled transpiler", startupError);
               transpilerUnavailable = true;
            }

            if (!KotlinInterop.isSuccessResult(result)) {
               return null;
            } else {
               SeraphInitializer.getLogger().info("Plugin transpiler ready in " + (System.currentTimeMillis() - startTime) + "ms");
               scriptable = scriptableObject;
               return scriptableObject;
            }
         }
      }
   }

   @SneakyThrows
   private final String computeCacheKey(String source) {
      MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
      messageDigest.update("1".getBytes(Charsets.UTF_8));
      messageDigest.update(KotlinDefaults.joinToString(babelPlugins, ",", null, null, 0, null, null, 62, null).getBytes(Charsets.UTF_8));
      messageDigest.update(source.getBytes(Charsets.UTF_8));
      return KotlinDefaults.joinToString(messageDigest.digest(), "", null, null, 0, null, digestByte -> {
         String format = "%02x";
         Object[] formatArgs = new Object[]{Byte.valueOf(digestByte)};
         return String.format(format, Arrays.copyOf(formatArgs, formatArgs.length));
      }, 30, null);
   }

   private final String readCached(Path path, String cacheKey) {
      Path cacheFile = path.resolve(cacheKey + ".js");
      LinkOption[] linkOptions = new LinkOption[0];
      if (!Files.exists(cacheFile, Arrays.copyOf(linkOptions, linkOptions.length))) {
         return null;
      } else {
         Object result;
         try {
            result = KotlinInterop.constructResult(KotlinDefaults.readText(cacheFile, null, 1, null));
         } catch (Throwable throwable) {
            result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
         }

         return (String)(KotlinInterop.getOrNull(result));
      }
   }

   private final void writeCached(Path path, String cacheKey, String compiledSource) {
      Object result;
      try {
         LinkOption[] linkOptions = new LinkOption[0];
         if (!Files.exists(path, Arrays.copyOf(linkOptions, linkOptions.length))) {
            FileAttribute[] fileAttributes = new FileAttribute[0];
            Files.createDirectories(path, Arrays.copyOf(fileAttributes, fileAttributes.length));
         }

         KotlinDefaults.writeText(path.resolve(cacheKey + ".js"), compiledSource, null, new OpenOption[0], 2, null);
         result = KotlinInterop.constructResult(Unit.INSTANCE);
      } catch (Throwable throwable) {
         result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
      }

      Throwable writeError = KotlinInterop.exceptionOrNullResult(result);
      if (writeError != null) {
         SeraphInitializer.getLogger().warn("Could not cache the compiled form of a plugin", writeError);
      }
   }

   static {
      String[] pluginNames = new String[]{
         "transform-class-properties",
         "transform-private-methods",
         "transform-private-property-in-object",
         "transform-class-static-block",
         "transform-classes",
         "transform-object-super",
         "transform-spread",
         "transform-object-rest-spread",
         "transform-parameters",
         "transform-destructuring",
         "transform-computed-properties",
         "transform-optional-chaining",
         "transform-nullish-coalescing-operator",
         "transform-logical-assignment-operators",
         "transform-regenerator",
         "transform-for-of",
         "transform-block-scoped-functions",
         "transform-block-scoping",
         "transform-modules-commonjs"
      };
      babelPlugins = CollectionsKt.listOf(pluginNames);
   }
}
