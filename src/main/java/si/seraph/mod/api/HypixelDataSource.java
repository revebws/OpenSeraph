package si.seraph.mod.api;

import java.util.UUID;

import org.jetbrains.annotations.NotNull;

public final class HypixelDataSource implements PlayerDataSource<HypixelData> {
   @NotNull
   public static final HypixelDataSource INSTANCE = new HypixelDataSource();

   private HypixelDataSource() {
   }

   @NotNull
   public HypixelData fetch(@NotNull UUID id) {
      return ApiClient.INSTANCE.fetchPlayer(id);
   }

   public boolean shouldEvict(@NotNull HypixelData data) {
      return data.getError() != null;
   }
}
