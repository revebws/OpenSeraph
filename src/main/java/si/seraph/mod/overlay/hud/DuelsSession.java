package si.seraph.mod.overlay.hud;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.event.ClientTickEvent;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.overlay.Duels;
import si.seraph.mod.overlay.PlayerData;
import si.seraph.mod.overlay.PlayerDataExtensions;
import si.seraph.mod.util.ChatUtil;

public final class DuelsSession implements OverlaySession {
   @Nullable
   private final String serverMode;
   private boolean gameStarted;
   @NotNull
   private final OverlayGameMode overlayGameMode;

   public DuelsSession(@Nullable String serverMode) {
      this.serverMode = serverMode;
      this.overlayGameMode = OverlayGameMode.Duels;
   }

   @Nullable
   public final String getServerMode() {
      return this.serverMode;
   }

   public final boolean isGameStarted() {
      return this.gameStarted;
   }

   public final void setGameStarted(boolean gameStarted) {
      this.gameStarted = gameStarted;
   }

   @NotNull
   @Override
   public OverlayGameMode getOverlayGameMode() {
      return this.overlayGameMode;
   }

   @Subscribe
   public final void onClientTick(@NotNull ClientTickEvent event) {
      if (!this.gameStarted && Intrinsics.areEqual(ChatUtil.getSidebarObjectiveName(), "duels_game")) {
         this.gameStarted = true;
      }
   }

   @Override
   public void collectPlayers(@NotNull PlayerCollector cb) {
      WorldClient worldClient = ChatUtil.getMinecraft().theWorld;
      Scoreboard scoreboard = worldClient != null ? worldClient.getScoreboard() : null;

      for (Object entry : ChatUtil.getPlayerInfos(ChatUtil.getMinecraft())) {
         NetworkPlayerInfo networkPlayerInfo = (NetworkPlayerInfo)entry;
         ScorePlayerTeam scorePlayerTeam = scoreboard != null ? scoreboard.getPlayersTeam(networkPlayerInfo.getGameProfile().getName()) : null;
         String colorPrefix = scorePlayerTeam != null ? scorePlayerTeam.getColorPrefix() : null;
         cb.addPlayer(networkPlayerInfo, new Duels(colorPrefix));
      }
   }

   @Override
   public boolean shouldDisplay(@NotNull PlayerData player) {
      return PlayerDataExtensions.isInTabList(player);
   }
}
