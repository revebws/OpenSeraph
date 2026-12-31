package si.seraph.mod.asm;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.minecraft.client.entity.EntityPlayerSP;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.DropItemEvent;

public final class EntityPlayerSPTransformerHooks {

   private EntityPlayerSPTransformerHooks() {
   }

   @JvmStatic
   public final boolean onDropItem(@NotNull EntityPlayerSP entityPlayerSP, boolean dropStack) {
      DropItemEvent dropItemEvent = new DropItemEvent(entityPlayerSP, dropStack);
      Seraph.INSTANCE.getEventBus().post(dropItemEvent);
      return dropItemEvent.isCancelled();
   }

   public EntityPlayerSPTransformerHooks(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
