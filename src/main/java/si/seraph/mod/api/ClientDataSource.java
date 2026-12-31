package si.seraph.mod.api;

import java.util.List;
import java.util.UUID;

import org.jetbrains.annotations.NotNull;

public final class ClientDataSource implements PlayerDataSource<List<? extends SeraphClientData>> {
   @NotNull
   public static final ClientDataSource INSTANCE = new ClientDataSource();

   private ClientDataSource() {
   }

   @NotNull
   public List<SeraphClientData> fetch(@NotNull UUID uuid) {
      return ApiClient.INSTANCE.fetchClientData(uuid);
   }
}
