package si.seraph.mod.event;

import kotlin.jvm.internal.DefaultConstructorMarker;

public abstract class Event {
   private boolean stopped;

   public Event(boolean stopped) {
      this.stopped = stopped;
   }

   public Event(boolean stopped, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this((mask & 1) == 0 && stopped);
   }

   public final boolean isStopped() {
      return this.stopped;
   }

   public final void setStopped(boolean stopped) {
      this.stopped = stopped;
   }

   public Event() {
      this(false, 1, null);
   }
}
