package si.seraph.mod.asm;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.Packet;
import net.minecraft.network.play.INetHandlerPlayClient;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.PacketReceiveEvent;
import si.seraph.mod.event.PacketSendEvent;
import si.seraph.mod.util.ChatUtil;

public final class S00PacketKeepAliveTransformerCompanion {

   private S00PacketKeepAliveTransformerCompanion() {
   }

   @JvmStatic
   @Nullable
   public final Packet<?> onProcessPacket(@NotNull INetHandlerPlayClient iNetHandlerPlayClient, @NotNull Packet<?> packet) {
      if (ChatUtil.getMinecraft().isCallingFromMinecraftThread()) {
         PacketReceiveEvent packetReceiveEvent = new PacketReceiveEvent((NetHandlerPlayClient)iNetHandlerPlayClient, packet);
         Seraph.INSTANCE.getEventBus().post(packetReceiveEvent);
         if (packetReceiveEvent.isCancelled()) {
            return null;
         } else {
            PacketSendEvent packetSendEvent = new PacketSendEvent((NetHandlerPlayClient)iNetHandlerPlayClient, packet);
            Seraph.INSTANCE.getEventBus().post(packetSendEvent);
            return packetSendEvent.isCancelled() ? null : packetSendEvent.getPacket();
         }
      } else {
         return packet;
      }
   }

   public S00PacketKeepAliveTransformerCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
