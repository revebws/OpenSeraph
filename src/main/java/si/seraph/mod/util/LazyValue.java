package si.seraph.mod.util;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class LazyValue {
   @NotNull
   private final Object lock = new Object();
   @Nullable
   private HypixelLocation hypixelLocation;

   public final boolean updateIfChanged(@NotNull HypixelLocation hypixelLocation) {
      Object monitor = this.lock;
      boolean changed;
      synchronized (monitor) {
         if (!Intrinsics.areEqual(this.hypixelLocation, hypixelLocation)) {
            this.hypixelLocation = hypixelLocation;
            return true;
         }

         changed = false;
      }

      return changed;
   }

   public final void reset() {
      Object monitor = this.lock;
      synchronized (monitor) {
         this.hypixelLocation = null;
      }
   }
}
