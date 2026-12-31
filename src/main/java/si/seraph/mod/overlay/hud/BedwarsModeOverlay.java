package si.seraph.mod.overlay.hud;

import java.util.List;

import si.seraph.mod.api.HypixelData;
import si.seraph.mod.overlay.ModeOverlay;
import si.seraph.mod.overlay.OverlayCell;
import si.seraph.mod.overlay.OverlayColumn;
import si.seraph.mod.overlay.PlayerData;
import si.seraph.mod.util.BedwarsPrestige;
import si.seraph.mod.util.BedwarsPrestigeCompanion;

public final class BedwarsModeOverlay implements ModeOverlay {
   private final ModeOverlay modeOverlay;

   BedwarsModeOverlay(OverlayGameMode mode) {
      this.modeOverlay = mode.getDefaultOverlay();
   }

   @Override
   public String formatNamePrefix(HypixelData hypixel) {
      return BedwarsPrestigeCompanion.formatWithSchemeDefault(BedwarsPrestige.Companion, hypixel.getStars(), hypixel.getActivePrestige(), hypixel.getActiveStar(), null, 8, null);
   }

   @Override
   public List<OverlayColumn> getColumns() {
      return this.modeOverlay.getColumns();
   }

   @Override
   public List<OverlayCell> getHeaderCells() {
      return this.modeOverlay.getHeaderCells();
   }

   @Override
   public List<OverlayCell> getFooterCells() {
      return this.modeOverlay.getFooterCells();
   }

   @Override
   public List<OverlayCell> getCompactHeaderCells() {
      return this.modeOverlay.getCompactHeaderCells();
   }

   @Override
   public List<OverlayCell> getCompactFooterCells() {
      return this.modeOverlay.getCompactFooterCells();
   }

   @Override
   public OverlayCell createCompactStatCell(PlayerData player) {
      return this.modeOverlay.createCompactStatCell(player);
   }

   @Override
   public OverlayCell createHealthCell(PlayerData data, OverlayGameMode mode) {
      return this.modeOverlay.createHealthCell(data, mode);
   }
}
