package si.seraph.mod.plugin;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;

import com.google.gson.Gson;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;

import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.util.JsonFileStore;
import si.seraph.mod.util.KotlinDefaults;
import si.seraph.mod.util.KotlinInterop;

public final class PluginConfigApi extends ScriptableObject {
   @NotNull
   private final PluginModule pluginContext;
   @NotNull
   private final Map<String, PluginMetadata> pluginConfigs;
   @Nullable
   private final PluginObservableMap pluginObservableMap;

   public PluginConfigApi(
      @NotNull PluginModule pluginContext, @NotNull Map<String, PluginMetadata> pluginConfigs, @Nullable PluginObservableMap pluginObservableMap
   ) {
      this.pluginContext = pluginContext;
      this.pluginConfigs = pluginConfigs;
      this.pluginObservableMap = pluginObservableMap;
   }

   public PluginConfigApi(PluginModule pluginModule, Map pluginConfigs, PluginObservableMap pluginObservableMap, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(pluginModule, pluginConfigs, ((mask & 4) != 0) ? null : pluginObservableMap);
   }

   @NotNull
   @Override
   public String getClassName() {
      return "PluginConfigAPI";
   }

   @Nullable
   public final PluginObservableMap getLiveMap() {
      PluginObservableMap pluginObservableMap = this.pluginObservableMap;
      if (pluginObservableMap != null) {
         return pluginObservableMap;
      } else {
         PluginMetadata foundMetadata = this.pluginConfigs.get(this.pluginContext.getModuleName());
         if (foundMetadata == null) {
            return null;
         } else {
            PluginMetadata pluginMetadata = foundMetadata;
            Map configDefaults = pluginMetadata.getConfigDefaults();
            Map mutableDefaults = TypeIntrinsics.isMutableMap(configDefaults) ? configDefaults : null;
            if (mutableDefaults == null) {
               return null;
            } else {
               Map data = mutableDefaults;
               return new PluginObservableMap(data, () -> {
                  this.saveConfig(pluginMetadata);
                  return Unit.INSTANCE;
               });
            }
         }
      }
   }

   @NotNull
   @Override
   public Object get(@NotNull String name, @NotNull Scriptable start) {
      PluginObservableMap liveMap = this.getLiveMap();
      if (liveMap == null) {
         return ScriptableObject.NOT_FOUND;
      } else {
         PluginObservableMap configMap = liveMap;
         Object pluginObservableMap = configMap.get((Object)name);
         if (pluginObservableMap == null) {
            return ScriptableObject.NOT_FOUND;
         } else {
            if (pluginObservableMap instanceof PluginObservableMap) {
               PluginConfigApi pluginConfigApi = new PluginConfigApi(this.pluginContext, this.pluginConfigs, (PluginObservableMap)pluginObservableMap);
               pluginConfigApi.setParentScope(this.getParentScope());
               pluginConfigApi.setPrototype(this.getPrototype());
               return pluginConfigApi;
            } else {
               Scriptable scriptable = this.getParentScope();
               if (scriptable == null) {
                  scriptable = start;
               }

               return Context.javaToJS(pluginObservableMap, scriptable);
            }
         }
      }
   }

   @Override
   public boolean has(@NotNull String name, @NotNull Scriptable start) {
      PluginObservableMap liveMap = this.getLiveMap();
      if (liveMap == null) {
         return false;
      } else {
         PluginObservableMap pluginObservableMap = liveMap;
         return pluginObservableMap.get((Object)name) != null;
      }
   }

   @NotNull
   @Override
   public Object[] getIds() {
      PluginObservableMap liveMap = this.getLiveMap();
      if (liveMap == null) {
         return new Object[0];
      } else {
         PluginObservableMap pluginObservableMap = liveMap;
         Collection keys = pluginObservableMap.keySet();
         return keys.toArray(new Object[0]);
      }
   }

   @Override
   public void put(@NotNull String name, @NotNull Scriptable start, @NotNull Object value) {
      PluginObservableMap liveMap = this.getLiveMap();
      if (liveMap != null) {
         PluginObservableMap pluginObservableMap = liveMap;
         pluginObservableMap.put(name, value);
      }
   }

   @Override
   public void delete(@NotNull String name) {
      PluginObservableMap liveMap = this.getLiveMap();
      if (liveMap != null) {
         PluginObservableMap pluginObservableMap = liveMap;
         pluginObservableMap.remove((Object)name);
      }
   }

   private final void saveConfig(PluginMetadata pluginMetadata) {
      Object result;
      try {
         Path path = JsonFileStore.INSTANCE.getPath().resolve("plugins").resolve("config");
         LinkOption[] linkOptions = new LinkOption[0];
         if (!Files.exists(path, Arrays.copyOf(linkOptions, linkOptions.length))) {
            FileAttribute[] fileAttributes = new FileAttribute[0];
            Files.createDirectories(path, Arrays.copyOf(fileAttributes, fileAttributes.length));
         }

         File file = path.resolve(pluginMetadata.getName() + ".json").toFile();
         KotlinDefaults.writeText(file, new Gson().toJson(pluginMetadata.getConfigDefaults()), null, 2, null);
         result = KotlinInterop.constructResult(Unit.INSTANCE);
      } catch (Throwable throwable) {
         result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
      }

      Throwable failure = KotlinInterop.exceptionOrNullResult(result);
      if (failure != null) {
         SeraphInitializer.getLogger().error("Failed to save configuration for " + pluginMetadata.getName(), failure);
      }
   }
}
