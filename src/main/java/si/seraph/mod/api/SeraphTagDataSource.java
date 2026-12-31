package si.seraph.mod.api;

import java.util.List;
import java.util.UUID;

import org.jetbrains.annotations.NotNull;

public final class SeraphTagDataSource implements PlayerDataSource<List<? extends CustomTagSchema>> {
   @NotNull
   public static final SeraphTagDataSource INSTANCE = new SeraphTagDataSource();

   private SeraphTagDataSource() {
   }

   @NotNull
   public List<CustomTagSchema> fetch(@NotNull UUID uuid) {
      return ApiClient.INSTANCE.fetchSeraphTags(uuid);
   }
}
