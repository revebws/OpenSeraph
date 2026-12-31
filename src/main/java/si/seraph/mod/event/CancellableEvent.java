package si.seraph.mod.event;

import kotlin.jvm.internal.DefaultConstructorMarker;

public abstract class CancellableEvent extends Event {
   private boolean cancelled;

   public CancellableEvent(boolean cancelled) {
      super(false, 1, null);
      this.cancelled = cancelled;
   }

   public CancellableEvent(boolean cancelled, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this((mask & 1) == 0 && cancelled);
   }

   public final boolean isCancelled() {
      return this.cancelled;
   }

   public final void setCancelled(boolean cancelled) {
      this.cancelled = cancelled;
   }

   public CancellableEvent() {
      this(false, 1, null);
   }
}
