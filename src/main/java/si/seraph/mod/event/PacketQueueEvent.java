package si.seraph.mod.event;

import net.minecraft.network.Packet;
import org.jetbrains.annotations.NotNull;

public final class PacketQueueEvent extends CancellableEvent {
   @NotNull
   private final Packet<?> packet;

   public PacketQueueEvent(@NotNull Packet<?> packet) {
      super(false, 1, null);
      this.packet = packet;
   }

   @NotNull
   public final Packet<?> getPacket() {
      return this.packet;
   }
}
