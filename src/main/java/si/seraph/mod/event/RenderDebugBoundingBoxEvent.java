package si.seraph.mod.event;

import net.minecraft.entity.Entity;
import org.jetbrains.annotations.NotNull;

public final class RenderDebugBoundingBoxEvent extends Event {
   @NotNull
   private final Entity entity;

   public RenderDebugBoundingBoxEvent(@NotNull Entity entity) {
      super(false, 1, null);
      this.entity = entity;
   }

   @NotNull
   public final Entity getEntity() {
      return this.entity;
   }
}
