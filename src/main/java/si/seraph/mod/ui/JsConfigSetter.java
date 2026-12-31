package si.seraph.mod.ui;

import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;

import com.google.gson.Gson;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.config.ConfigMigrations;
import si.seraph.mod.config.WebsocketConfig;
import si.seraph.mod.config.WebsocketPlugins;
import si.seraph.mod.event.ConfigUpdateEvent;
import si.seraph.mod.plugin.PluginManager;
import si.seraph.mod.settings.SettingsView;
import si.seraph.mod.util.ConfigFile;
import si.seraph.mod.util.JsonFileStore;
import si.seraph.mod.util.KotlinInterop;

public final class JsConfigSetter {
   @NotNull
   public static final JsConfigSetter INSTANCE = new JsConfigSetter();

   private JsConfigSetter() {
   }

   public final void applyConfig(@Nullable String config, @Nullable String pluginsJson, boolean reloadPluginsOnChange) {
      CharSequence configChars = config;
      if (configChars != null && !StringsKt.isBlank(configChars)) {
         WebsocketPlugins websocketPlugins = Seraph.INSTANCE.getWebsocketConfig().getPlugins();

         Object result;
         try {
            WebsocketConfig websocketConfig = ConfigFile.INSTANCE.decode(config);
            WebsocketConfig value = WebsocketConfig.copy$default(
               websocketConfig,
               null,
               null,
               null,
               null,
               null,
               null,
               WebsocketPlugins.copy$default(websocketConfig.getPlugins(), false, websocketPlugins.getEnabledPlugins(), 1, null),
               63,
               null
            );
            SettingsView settingsView = ConfigMigrations.toSettingsView(value);
            Seraph.INSTANCE.setWebsocketConfig(value);
            Seraph.INSTANCE.setSettingsView(settingsView);
            result = KotlinInterop.constructResult(Unit.INSTANCE);
         } catch (Throwable throwable) {
            result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
         }

         Throwable failure = KotlinInterop.exceptionOrNullResult(result);
         if (failure != null) {
            SeraphInitializer.getLogger().error("Failed to update internal config from JS", failure);
         } else {
            CharSequence pluginsChars = pluginsJson;
            if (pluginsChars != null && !StringsKt.isBlank(pluginsChars)) {
               try {
                  Type type = new PluginListTypeToken().getType();
                  List pluginEntries = new Gson().fromJson(pluginsJson, type);
                  if (pluginEntries == null) {
                     pluginEntries = CollectionsKt.emptyList();
                  }

                  for (Map pluginEntry : (Iterable<Map>)pluginEntries) {
                     Object entryResult;
                     try {
                        Object rawValue = pluginEntry.get("name");
                        String rawName = rawValue instanceof String ? (String)rawValue : null;
                        if (rawName != null) {
                           String pluginName = rawName;
                           rawValue = pluginEntry.get("config");
                           Map configMap = rawValue instanceof Map ? (Map)rawValue : null;
                           if (configMap != null) {
                              rawValue = configMap.entrySet();
                              if (rawValue != null) {
                                 Iterable iterable = (Iterable)rawValue;
                                 int capacity = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(iterable, 10)), 16);
                                 Map updates = new LinkedHashMap(capacity);

                                 for (Object item : iterable) {
                                    Entry entry = (Entry)item;
                                    Object key = entry.getKey();
                                    Object settingValue = entry.getValue();
                                    Pair update = TuplesKt.to(String.valueOf(key), settingValue);
                                    updates.put(update.getFirst(), update.getSecond());
                                 }

                                 PluginManager.INSTANCE.updatePluginConfig(pluginName, updates);
                              }
                           }

                           rawValue = pluginEntry.get("enabled");
                           Boolean enabledFlag = rawValue instanceof Boolean ? (Boolean)rawValue : null;
                           if (enabledFlag != null) {
                              boolean enabled = enabledFlag;
                              PluginManager.INSTANCE.setPluginEnabled(pluginName, enabled);
                           }
                        }

                        entryResult = KotlinInterop.constructResult(Unit.INSTANCE);
                     } catch (Throwable entryError) {
                        entryResult = KotlinInterop.constructResult(ResultKt.createFailure(entryError));
                     }

                     failure = KotlinInterop.exceptionOrNullResult(entryResult);
                     if (failure != null) {
                        SeraphInitializer.getLogger().error("Failed to apply the settings of plugin '" + pluginEntry.get("name") + '\'', failure);
                     }
                  }

                  result = KotlinInterop.constructResult(Unit.INSTANCE);
               } catch (Throwable pluginsError) {
                  result = KotlinInterop.constructResult(ResultKt.createFailure(pluginsError));
               }

               failure = KotlinInterop.exceptionOrNullResult(result);
               if (failure != null) {
                  SeraphInitializer.getLogger().error("Failed to update plugin config from JS", failure);
               }
            }

            JsonFileStore.INSTANCE.saveConfig();

            try {
               Seraph.INSTANCE.getEventBus().post(new ConfigUpdateEvent());
               result = KotlinInterop.constructResult(Unit.INSTANCE);
            } catch (Throwable throwable) {
               result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
            }

            failure = KotlinInterop.exceptionOrNullResult(result);
            if (failure != null) {
               SeraphInitializer.getLogger().error("A config listener failed while applying the new config", failure);
            }

            if (reloadPluginsOnChange && !Intrinsics.areEqual(Seraph.INSTANCE.getWebsocketConfig().getPlugins(), websocketPlugins)) {
               PluginManager.INSTANCE.reload();
            }
         }
      }
   }
}
