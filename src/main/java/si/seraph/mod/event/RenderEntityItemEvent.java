package si.seraph.mod.event;

import net.minecraft.entity.item.EntityItem;
import org.jetbrains.annotations.NotNull;

public final class RenderEntityItemEvent extends CancellableEvent {
   @NotNull
   private final EntityItem entityItem;

   public RenderEntityItemEvent(@NotNull EntityItem entityItem) {
      super(false, 1, null);
      this.entityItem = entityItem;
   }

   @NotNull
   public final EntityItem getEntityItem() {
      return this.entityItem;
   }
}
