package si.seraph.mod.feature.render;

import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

public final class PatAnimation {
   @NotNull
   public static final PatAnimationCompanion patAnimationCompanion = new PatAnimationCompanion(null);
   private int ticks;

   public final void tick() {
      int previousTicks = this.ticks++;
   }

   public final void restart() {
      this.ticks = 0;
   }

   public final boolean isFinished() {
      return this.ticks > 5;
   }

   public final float getProgress(float partialTicks) {
      return RangesKt.coerceAtMost((this.ticks + partialTicks) / 5.0F, 1.0F);
   }
}
