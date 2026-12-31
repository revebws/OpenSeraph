package si.seraph.mod.event;

import net.minecraft.client.entity.EntityPlayerSP;
import org.jetbrains.annotations.NotNull;

public final class DropItemEvent extends CancellableEvent {
   @NotNull
   private final EntityPlayerSP entityPlayerSP;
   private final boolean dropStack;

   public DropItemEvent(@NotNull EntityPlayerSP entityPlayerSP, boolean dropStack) {
      super(false, 1, null);
      this.entityPlayerSP = entityPlayerSP;
      this.dropStack = dropStack;
   }

   @NotNull
   public final EntityPlayerSP getEntityPlayerSP() {
      return this.entityPlayerSP;
   }

   public final boolean isDropStack() {
      return this.dropStack;
   }
}
