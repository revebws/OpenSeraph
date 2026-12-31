package si.seraph.mod.overlay;

import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.Scoreboard;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.overlay.hud.BedwarsSession;
import si.seraph.mod.overlay.hud.DuelsSession;
import si.seraph.mod.overlay.hud.OverlayGameMode;
import si.seraph.mod.overlay.hud.SkywarsSession;
import si.seraph.mod.rule.ValueNode;
import si.seraph.mod.util.ChatUtil;

public final class HealthColumn implements OverlayColumn, ValueNode {
   @NotNull
   @Override
   public String getLabel() {
      return "HP";
   }

   private final int getScoreboardHealth(NetworkPlayerInfo networkPlayerInfo) {
      WorldClient worldClient = ChatUtil.getMinecraft().theWorld;
      if (worldClient != null) {
         Scoreboard worldScoreboard = worldClient.getScoreboard();
         if (worldScoreboard != null) {
            Scoreboard scoreboard = worldScoreboard;
            ScoreObjective objectiveInDisplaySlot = scoreboard.getObjectiveInDisplaySlot(0);
            if (objectiveInDisplaySlot == null) {
               return 20;
            }

            ScoreObjective scoreObjective = objectiveInDisplaySlot;
            return scoreboard.getValueFromObjective(networkPlayerInfo.getGameProfile().getName(), scoreObjective).getScorePoints();
         }
      }

      return 20;
   }

   @Nullable
   @Override
   public Double getNumericValue(@NotNull PlayerData player) {
      InGamePlayerData gameData = player.getInGamePlayerData();
      Double health;
      if (gameData != null) {
         InGamePlayerData inGamePlayerData = gameData;
         health = !(inGamePlayerData.getSession() instanceof BedwarsSession)
               && !(inGamePlayerData.getSession() instanceof DuelsSession)
               && !(inGamePlayerData.getSession() instanceof SkywarsSession)
            ? null
            : (double)this.getScoreboardHealth(inGamePlayerData.getInfo());
      } else {
         health = null;
      }

      return health;
   }

   @NotNull
   @Override
   public OverlayCell createCell(@NotNull PlayerData data, @NotNull OverlayGameMode mode) {
      Double health = this.getNumericValue(data);
      if (health != null) {
         double num = health;
         return OverlayColorUtil.formatCellDefault(TextCell.overlayColorUtil, num, mode.getOverlayModeSettings().getColors().getHealthColors(), null, 4, null);
      } else {
         return new EmptyCell(0, 1, null);
      }
   }
}
