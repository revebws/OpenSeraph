package si.seraph.mod.overlay;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

public final class RowCell implements OverlayCell {
   @NotNull
   private final OverlayCell[] cells;
   private final int spacing;

   public RowCell(@NotNull OverlayCell[] cells, int spacing) {
      this.cells = cells;
      this.spacing = spacing;
   }

   public RowCell(OverlayCell[] cells, int spacing, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(cells, ((mask & 2) != 0) ? 0 : spacing);
   }

   @NotNull
   public final OverlayCell[] getCells() {
      return this.cells;
   }

   public final int getSpacing() {
      return this.spacing;
   }

   @Override
   public int getWidth() {
      OverlayCell[] children = this.cells;
      int widthSum = 0;
      int visibleCount = 0;

      for (int k = children.length; visibleCount < k; visibleCount++) {
         OverlayCell overlayCell = children[visibleCount];
         int width = overlayCell.getWidth();
         widthSum += width;
      }

      children = this.cells;
      visibleCount = 0;
      int childIndex = 0;

      for (int childCount = children.length; childIndex < childCount; childIndex++) {
         OverlayCell child = children[childIndex];
         if (child.getWidth() != 0) {
            visibleCount++;
         }
      }

      return widthSum + RangesKt.coerceAtLeast((visibleCount - 1) * this.spacing, 0);
   }

   @Override
   public void draw(float x, float y, int availableWidth) {
      float currentX = x;
      OverlayCell[] cells = this.cells;
      int i = 0;

      for (int j = cells.length; i < j; i++) {
         OverlayCell overlayCell = cells[i];
         int width = overlayCell.getWidth();
         if (width != 0) {
            overlayCell.draw(currentX, y, width);
            currentX += width + this.spacing;
         }
      }
   }
}
