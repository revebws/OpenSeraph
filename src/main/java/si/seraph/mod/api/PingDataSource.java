package si.seraph.mod.api;

import java.util.UUID;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PingDataSource implements PlayerDataSource<SeraphPingData> {
   @NotNull
   public static final PingDataSource INSTANCE = new PingDataSource();

   private PingDataSource() {
   }

   @Nullable
   public SeraphPingData fetch(@NotNull UUID uuid) {
      return ApiClient.INSTANCE.fetchPingData(uuid);
   }
}
