package si.seraph.mod.util;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.config.ConfigMigrator;
import si.seraph.mod.config.WebsocketConfig;

public final class ConfigFile {
   @NotNull
   public static final ConfigFile INSTANCE = new ConfigFile();
   @NotNull
   private static final Json json = KotlinDefaults.Json(null, JsonScope -> {
      JsonScope.setIgnoreUnknownKeys(true);
      JsonScope.setEncodeDefaults(true);
      return Unit.INSTANCE;
   }, 1, null);
   @NotNull
   private static final Json prettyJson = JsonKt.Json(json, JsonScope -> {
      JsonScope.setPrettyPrint(true);
      JsonScope.setEncodeDefaults(false);
      return Unit.INSTANCE;
   });

   private ConfigFile() {
   }

   @NotNull
   public final Json getJson() {
      return json;
   }

   @NotNull
   public final Json getPrettyJson() {
      return prettyJson;
   }

   @NotNull
   public final String encodePretty(@NotNull WebsocketConfig config) {
      Json json = prettyJson;
      JsonObject jsonObject = this.toVersionedJson(prettyJson, config);
      json.getSerializersModule();
      return json.encodeToString(JsonObject.Companion.serializer(), jsonObject);
   }

   @NotNull
   public final String encodeCompact(@NotNull WebsocketConfig config) {
      Json compactJson = json;
      JsonObject jsonObject = this.toVersionedJson(json, config);
      compactJson.getSerializersModule();
      return compactJson.encodeToString(JsonObject.Companion.serializer(), jsonObject);
   }

   @NotNull
   public final WebsocketConfig decode(@NotNull String config) {
      JsonObject jsonObject = JsonElementKt.getJsonObject(json.parseToJsonElement(config));
      Json decoderJson = json;
      JsonElement jsonElement = ConfigMigrator.INSTANCE.migrate(jsonObject);
      decoderJson.getSerializersModule();
      return decoderJson.decodeFromJsonElement(WebsocketConfig.Companion.serializer(), jsonElement);
   }

   @NotNull
   public final String describeMigrations(@NotNull String config) {
      Object result;
      try {
         result = KotlinInterop.constructResult(ConfigMigrator.INSTANCE.describePendingMigrations(JsonElementKt.getJsonObject(json.parseToJsonElement(config))));
      } catch (Throwable throwable) {
         result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
      }

      return (String)(KotlinInterop.exceptionOrNullResult(result) == null ? result : "unreadable");
   }

   private final JsonObject toVersionedJson(Json json, WebsocketConfig websocketConfig) {
      ConfigMigrator configMigrator = ConfigMigrator.INSTANCE;
      json.getSerializersModule();
      return configMigrator.stampVersion(JsonElementKt.getJsonObject(json.encodeToJsonElement(WebsocketConfig.Companion.serializer(), websocketConfig)));
   }
}
