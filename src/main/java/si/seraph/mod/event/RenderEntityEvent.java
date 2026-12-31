package si.seraph.mod.event;

import net.minecraft.entity.Entity;
import org.jetbrains.annotations.NotNull;

public final class RenderEntityEvent extends CancellableEvent {
   @NotNull
   private final Entity entity;
   private final float partialTicks;
   private boolean hideDebugBox;

   public RenderEntityEvent(@NotNull Entity entity, float partialTicks, boolean hideDebugBox) {
      super(false, 1, null);
      this.entity = entity;
      this.partialTicks = partialTicks;
      this.hideDebugBox = hideDebugBox;
   }

   @NotNull
   public final Entity getEntity() {
      return this.entity;
   }

   public final float getPartialTicks() {
      return this.partialTicks;
   }

   public final boolean isHideDebugBox() {
      return this.hideDebugBox;
   }

   public final void setHideDebugBox(boolean hideDebugBox) {
      this.hideDebugBox = hideDebugBox;
   }
}
