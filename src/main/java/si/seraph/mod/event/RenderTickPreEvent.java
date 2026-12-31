package si.seraph.mod.event;

import org.jetbrains.annotations.NotNull;

public final class RenderTickPreEvent extends Event implements RenderTickEvent {
   @NotNull
   public static final RenderTickPreEvent INSTANCE = new RenderTickPreEvent();

   private RenderTickPreEvent() {
      super(false, 1, null);
   }
}
