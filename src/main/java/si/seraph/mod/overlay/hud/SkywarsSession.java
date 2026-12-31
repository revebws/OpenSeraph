package si.seraph.mod.overlay.hud;

import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.overlay.PlayerData;
import si.seraph.mod.overlay.PlayerDataExtensions;
import si.seraph.mod.overlay.Skywars;
import si.seraph.mod.util.ChatUtil;

public final class SkywarsSession implements OverlaySession {
   @NotNull
   private final OverlayGameMode overlayGameMode = OverlayGameMode.Skywars;

   @NotNull
   @Override
   public OverlayGameMode getOverlayGameMode() {
      return this.overlayGameMode;
   }

   @Override
   public void collectPlayers(@NotNull PlayerCollector playerCollector) {
      WorldClient worldClient = ChatUtil.getMinecraft().theWorld;
      Scoreboard scoreboard = worldClient != null ? worldClient.getScoreboard() : null;

      for (Object entry : ChatUtil.getPlayerInfos(ChatUtil.getMinecraft())) {
         NetworkPlayerInfo networkPlayerInfo = (NetworkPlayerInfo)entry;
         ScorePlayerTeam scorePlayerTeam = scoreboard != null ? scoreboard.getPlayersTeam(networkPlayerInfo.getGameProfile().getName()) : null;
         String colorPrefix = scorePlayerTeam != null ? scorePlayerTeam.getColorPrefix() : null;
         playerCollector.addPlayer(networkPlayerInfo, new Skywars(colorPrefix));
      }
   }

   @Override
   public boolean shouldDisplay(@NotNull PlayerData player) {
      return PlayerDataExtensions.isInTabList(player);
   }
}
