package si.seraph.mod.feature.http;

import java.util.List;
import java.util.UUID;

import kotlin.jvm.functions.Function0;

import si.seraph.mod.api.ApiClient;
import si.seraph.mod.api.CustomTagSchema;

final class CustomTagFetchSupplier implements Function0<List<? extends CustomTagSchema>> {
   final String apiUrl;
   final String playerName;
   final UUID uuid;

   CustomTagFetchSupplier(String apiUrl, String playerName, UUID uuid) {
      this.apiUrl = apiUrl;
      this.playerName = playerName;
      this.uuid = uuid;
   }

   public final List<CustomTagSchema> invoke() {
      UUID uUID = this.uuid;
      return ApiClient.INSTANCE.fetchCustomTags(this.apiUrl, this.playerName, uUID);
   }
}
