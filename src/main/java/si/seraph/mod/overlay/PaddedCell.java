package si.seraph.mod.overlay;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class PaddedCell implements OverlayCell {
   @NotNull
   private final OverlayCell cell;
   private final int leftPadding;
   private final int rightPadding;

   public PaddedCell(@NotNull OverlayCell overlayCell, int leftPadding, int rightPadding) {
      this.cell = overlayCell;
      this.leftPadding = leftPadding;
      this.rightPadding = rightPadding;
   }

   public PaddedCell(OverlayCell overlayCell, int leftPadding, int rightPadding, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(overlayCell, ((mask & 2) != 0) ? 0 : leftPadding, ((mask & 4) != 0) ? 0 : rightPadding);
   }

   @NotNull
   public final OverlayCell getCell() {
      return this.cell;
   }

   public final int getLeftPadding() {
      return this.leftPadding;
   }

   public final int getRightPadding() {
      return this.rightPadding;
   }

   @Override
   public int getWidth() {
      int width = this.cell.getWidth();
      return width > 0 ? width + this.leftPadding + this.rightPadding : 0;
   }

   @Override
   public void draw(float x, float y, int width) {
      this.cell.draw(x + this.leftPadding, y, width - this.leftPadding - this.rightPadding);
   }
}
