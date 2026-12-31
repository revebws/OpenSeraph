package si.seraph.mod.event;

import net.minecraft.util.AxisAlignedBB;
import org.jetbrains.annotations.NotNull;

public final class DrawSelectionBoxEvent extends CancellableEvent {
   @NotNull
   private AxisAlignedBB bb;
   private int red;
   private int green;
   private int blue;
   private int alpha;

   public DrawSelectionBoxEvent(@NotNull AxisAlignedBB bb, int red, int green, int blue, int alpha) {
      super(false, 1, null);
      this.bb = bb;
      this.red = red;
      this.green = green;
      this.blue = blue;
      this.alpha = alpha;
   }

   @NotNull
   public final AxisAlignedBB getBb() {
      return this.bb;
   }

   public final void setBb(@NotNull AxisAlignedBB value) {
      this.bb = value;
   }

   public final int getRed() {
      return this.red;
   }

   public final void setRed(int red) {
      this.red = red;
   }

   public final int getGreen() {
      return this.green;
   }

   public final void setGreen(int green) {
      this.green = green;
   }

   public final int getBlue() {
      return this.blue;
   }

   public final void setBlue(int blue) {
      this.blue = blue;
   }

   public final int getAlpha() {
      return this.alpha;
   }

   public final void setAlpha(int alpha) {
      this.alpha = alpha;
   }
}
