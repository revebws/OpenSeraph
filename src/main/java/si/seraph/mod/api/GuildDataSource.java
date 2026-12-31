package si.seraph.mod.api;

import java.util.UUID;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class GuildDataSource implements PlayerDataSource<GuildResponse> {
   @NotNull
   public static final GuildDataSource INSTANCE = new GuildDataSource();

   private GuildDataSource() {
   }

   @NotNull
   public GuildResponse fetch(@NotNull UUID uuid) {
      return ApiClient.INSTANCE.fetchGuild(uuid);
   }

   public boolean shouldEvict(@Nullable GuildResponse guildResponse) {
      return (guildResponse != null ? guildResponse.getError() : null) != null;
   }
}
