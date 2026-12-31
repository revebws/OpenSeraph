package si.seraph.mod.overlay;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.api.HypixelData;
import si.seraph.mod.overlay.hud.OverlayGameMode;
import si.seraph.mod.rule.ValueNode;
import si.seraph.mod.util.AsyncStates;

public final class NetworkLevelColumn implements OverlayColumn, ValueNode {
   @NotNull
   @Override
   public String getLabel() {
      return "NW";
   }

   @NotNull
   @Override
   public OverlayCell createCell(@NotNull PlayerData data, @NotNull OverlayGameMode mode) {
      Double level = this.getNumericValue(data);
      if (level != null) {
         double num = level.doubleValue();
         TextCell textCell = OverlayColorUtil.formatCellDefault(
            TextCell.overlayColorUtil, num, mode.getOverlayModeSettings().getColors().getNwLevelColors(), null, 4, null
         );
         if (textCell != null) {
            return textCell;
         }
      }

      return new TextCell("-", 0, 2, null);
   }

   @Nullable
   @Override
   public Double getNumericValue(@NotNull PlayerData player) {
      HypixelData hypixelData = AsyncStates.getOrNull(player.getHypixelData());
      return hypixelData != null ? (double)hypixelData.getNetworkLevel() : null;
   }
}
