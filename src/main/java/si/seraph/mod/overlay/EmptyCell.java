package si.seraph.mod.overlay;

import kotlin.jvm.internal.DefaultConstructorMarker;

public final class EmptyCell implements OverlayCell {
   private final int width;

   public EmptyCell(int width) {
      this.width = width;
   }

   public EmptyCell(int width, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(((mask & 1) != 0) ? 0 : width);
   }

   @Override
   public int getWidth() {
      return this.width;
   }

   @Override
   public void draw(float x, float y, int width) {
   }

   public EmptyCell() {
      this(0, 1, null);
   }
}
