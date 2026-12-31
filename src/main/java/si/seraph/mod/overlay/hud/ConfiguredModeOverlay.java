package si.seraph.mod.overlay.hud;

import java.util.List;

import kotlin.collections.CollectionsKt;

import si.seraph.mod.overlay.ModeOverlay;
import si.seraph.mod.overlay.OverlayCell;
import si.seraph.mod.overlay.OverlayColumn;
import si.seraph.mod.overlay.PlayerData;
import si.seraph.mod.plugin.PluginColumnRegistry;

public final class ConfiguredModeOverlay implements ModeOverlay {
   final OverlayGameMode overlayGameMode;

   ConfiguredModeOverlay(OverlayGameMode overlayGameMode) {
      this.overlayGameMode = overlayGameMode;
   }

   @Override
   public List<OverlayColumn> getColumns() {
      return CollectionsKt.plus(this.overlayGameMode.getOverlayModeSettings().getColumns(), PluginColumnRegistry.INSTANCE.active());
   }

   @Override
   public OverlayCell createCompactStatCell(PlayerData player) {
      return this.overlayGameMode.getOverlayModeSettings().getCompactModeColumn().createCell(player, this.overlayGameMode);
   }
}
