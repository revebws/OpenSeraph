package si.seraph.mod.config;

import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.util.KotlinDefaults;
import si.seraph.mod.util.KotlinInterop;

public final class ConfigMigrator {
   @NotNull
   public static final ConfigMigrator INSTANCE = new ConfigMigrator();
   @NotNull
   private static final List<ConfigMigrationStep> migrations = CollectionsKt.listOf(
      new ConfigMigrationStep(1, "stamp the version onto configs written before migrations existed", ConfigMigrationScope -> Unit.INSTANCE)
   );

   private ConfigMigrator() {
   }

   public final int getVersion(@NotNull JsonObject raw) {
      JsonElement jsonElement = raw.get("config_version");
      if (jsonElement != null) {
         JsonPrimitive jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement);
         if (jsonPrimitive != null) {
            Integer intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive);
            if (intOrNull != null) {
               return intOrNull;
            }
         }
      }

      return 0;
   }

   @NotNull
   public final JsonObject migrate(@NotNull JsonObject raw) {
      int version = this.getVersion(raw);
      if (version > 1) {
         Logger logger = SeraphInitializer.getLogger();
         Object[] logArgs = new Object[]{version, 1};
         logger.warn("This config was written by a newer build (version {} against {}); leaving it as it is", logArgs);
         return raw;
      } else if (version == 1) {
         return raw;
      } else {
         ConfigFieldMove configFieldMove = new ConfigFieldMove(raw);
         Iterable iterable = migrations;
         ArrayList pendingSteps = new ArrayList();

         for (Object step : iterable) {
            ConfigMigrationStep configMigrationStep = (ConfigMigrationStep)step;
            if (configMigrationStep.getVersion() > version) {
               pendingSteps.add(step);
            }
         }

         iterable = pendingSteps;

         for (ConfigMigrationStep configMigrationStep : (Iterable<ConfigMigrationStep>)(CollectionsKt.sortedWith(iterable, new ConfigMigratorComparator()))) {
            Object result;
            try {
               configMigrationStep.getApply().invoke(configFieldMove);
               result = KotlinInterop.constructResult(Unit.INSTANCE);
            } catch (Throwable throwable) {
               result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
            }

            Throwable failure = KotlinInterop.exceptionOrNullResult(result);
            if (failure != null) {
               Logger logger = SeraphInitializer.getLogger();
               Object[] errorArgs = new Object[]{configMigrationStep.getVersion(), configMigrationStep.getSummary(), failure};
               logger.error("Config migration to version {} failed: {}", errorArgs);
            }

            if (KotlinInterop.isSuccessResult(result)) {
               Logger logger = SeraphInitializer.getLogger();
               Object[] infoArgs = new Object[]{configMigrationStep.getVersion(), configMigrationStep.getSummary()};
               logger.info("Migrated the config to version {}: {}", infoArgs);
            }
         }

         configFieldMove.set("config_version", JsonElementKt.JsonPrimitive(1));
         return configFieldMove.toJsonObject();
      }
   }

   @NotNull
   public final JsonObject stampVersion(@NotNull JsonObject encoded) {
      JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
      JsonObjectBuilder builder = jsonObjectBuilder;
      jsonObjectBuilder.put("config_version", JsonElementKt.JsonPrimitive(1));

      for (Entry entry : encoded.entrySet()) {
         String key = (String)entry.getKey();
         JsonElement jsonElement = (JsonElement)entry.getValue();
         if (!Intrinsics.areEqual(key, "config_version")) {
            builder.put(key, jsonElement);
         }
      }

      return jsonObjectBuilder.build();
   }

   @NotNull
   public final String describePendingMigrations(@NotNull JsonObject raw) {
      Object unused = null;
      int version = this.getVersion(raw);
      Iterable iterable = migrations;
      ArrayList pendingSteps = new ArrayList();

      for (Object step : iterable) {
         ConfigMigrationStep configMigrationStep = (ConfigMigrationStep)step;
         if (configMigrationStep.getVersion() > version) {
            pendingSteps.add(step);
         }
      }

      List listx = pendingSteps;
      return listx.isEmpty()
         ? "version " + version + ", nothing to apply"
         : "version "
            + version
            + ", applying "
            + KotlinDefaults.joinToString(listx, ", ", null, null, 0, null, it -> ((ConfigMigrationStep)it).getVersion() + " (" + ((ConfigMigrationStep)it).getSummary() + ')', 30, null);
   }
}
