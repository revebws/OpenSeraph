package si.seraph.mod.api;

import java.util.UUID;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BlacklistDataSource implements PlayerDataSource<SeraphBlacklistData> {
   @NotNull
   public static final BlacklistDataSource INSTANCE = new BlacklistDataSource();

   private BlacklistDataSource() {
   }

   @Nullable
   public SeraphBlacklistData fetch(@NotNull UUID uuid) {
      return BlacklistBatcher.INSTANCE.lookupBlocking(uuid);
   }
}
