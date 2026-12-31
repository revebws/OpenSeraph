package si.seraph.mod.asm;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.minecraft.network.Packet;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.PacketQueueEvent;

public final class NetHandlerPlayClientTransformerCompanion {

   private NetHandlerPlayClientTransformerCompanion() {
   }

   @JvmStatic
   public final boolean onSendPacket(@NotNull Packet<?> packet) {
      PacketQueueEvent packetQueueEvent = new PacketQueueEvent(packet);
      Seraph.INSTANCE.getEventBus().post(packetQueueEvent);
      return packetQueueEvent.isCancelled();
   }

   public NetHandlerPlayClientTransformerCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
