package si.seraph.mod.asm;

import java.util.List;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.minecraft.entity.player.EntityPlayer;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.WindowClickEvent;

public final class PlayerControllerMPTransformerHooks {
   private PlayerControllerMPTransformerHooks() {
   }

   @JvmStatic
   @NotNull
   public final List<Object> onWindowClick(int slotId, int mouseButton, int clickMode, @NotNull EntityPlayer entityPlayer) {
      WindowClickEvent windowClickEvent = new WindowClickEvent(slotId, mouseButton, clickMode, entityPlayer);
      Seraph.INSTANCE.getEventBus().post(windowClickEvent);
      Object[] arguments = new Object[]{windowClickEvent.getSlotId(), windowClickEvent.getMouseButton(), windowClickEvent.getClickMode(), windowClickEvent.getEntityPlayer()};
      return CollectionsKt.listOf(arguments);
   }

   public PlayerControllerMPTransformerHooks(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
