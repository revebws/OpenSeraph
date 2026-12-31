package si.seraph.mod.overlay;

import org.jetbrains.annotations.NotNull;

public final class RightAlignedCell implements OverlayCell {
   @NotNull
   private final OverlayCell cell;

   public RightAlignedCell(@NotNull OverlayCell overlayCell) {
      this.cell = overlayCell;
   }

   @NotNull
   public final OverlayCell getCell() {
      return this.cell;
   }

   @Override
   public int getWidth() {
      return this.cell.getWidth();
   }

   @Override
   public void draw(float x, float y, int availableWidth) {
      int width = this.getWidth();
      this.cell.draw(x + availableWidth - width, y, width);
   }
}
