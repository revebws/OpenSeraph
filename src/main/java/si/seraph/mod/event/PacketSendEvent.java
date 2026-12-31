package si.seraph.mod.event;

import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.Packet;
import org.jetbrains.annotations.NotNull;

public final class PacketSendEvent extends CancellableEvent {
   @NotNull
   private final NetHandlerPlayClient netHandler;
   @NotNull
   private Packet<?> packet;

   public PacketSendEvent(@NotNull NetHandlerPlayClient netHandler, @NotNull Packet<?> packet) {
      super(false, 1, null);
      this.netHandler = netHandler;
      this.packet = packet;
   }

   @NotNull
   public final NetHandlerPlayClient getNetHandler() {
      return this.netHandler;
   }

   @NotNull
   public final Packet<?> getPacket() {
      return this.packet;
   }

   public final void setPacket(@NotNull Packet<?> value) {
      this.packet = value;
   }
}
