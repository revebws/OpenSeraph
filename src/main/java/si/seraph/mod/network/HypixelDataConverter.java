package si.seraph.mod.network;

import kotlin.collections.MapsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;

public final class HypixelDataConverter {

   @NotNull
   public static final JsonObject toPlayerJson(@NotNull SeraphHypixelData seraphHypixelData) {
      HypixelPlayer player = seraphHypixelData.getPlayer();
      if (player != null) {
         HypixelPlayer hypixelPlayer = player;
         Json json = Json.Default;
         json.getSerializersModule();
         JsonObject jsonObject = JsonElementKt.getJsonObject(json.encodeToJsonElement(HypixelPlayer.Companion.serializer(), hypixelPlayer));
         if (jsonObject != null) {
            return jsonObject;
         }
      }

      return new JsonObject(MapsKt.emptyMap());
   }
}
