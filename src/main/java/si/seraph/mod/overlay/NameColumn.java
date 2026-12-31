package si.seraph.mod.overlay;

import org.jetbrains.annotations.NotNull;

import si.seraph.mod.overlay.hud.OverlayGameMode;

public final class NameColumn implements OverlayColumn {
   @NotNull
   @Override
   public String getLabel() {
      return "Name";
   }

   @NotNull
   @Override
   public OverlayCell createCell(@NotNull PlayerData data, @NotNull OverlayGameMode mode) {
      OverlayCell overlayCell = PlayerHeadCells.createHeadCell(data, mode);
      if (overlayCell.getWidth() == 0) {
         return new TextCell(data.getFormattedName(), 0, 2, null);
      } else {
         OverlayCell[] cells = new OverlayCell[]{overlayCell, new TextCell(data.getFormattedName(), 0, 2, null)};
         return new RowCell(cells, 0, 2, null);
      }
   }
}
