package si.seraph.mod.event;

import org.jetbrains.annotations.NotNull;

public final class RenderTickPostEvent extends Event implements RenderTickEvent {
   @NotNull
   public static final RenderTickPostEvent INSTANCE = new RenderTickPostEvent();

   private RenderTickPostEvent() {
      super(false, 1, null);
   }
}
