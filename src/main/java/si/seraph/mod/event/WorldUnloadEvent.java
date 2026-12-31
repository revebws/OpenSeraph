package si.seraph.mod.event;

import net.minecraft.client.multiplayer.WorldClient;
import org.jetbrains.annotations.Nullable;

public final class WorldUnloadEvent extends Event {
   @Nullable
   private final WorldClient worldClient;

   public WorldUnloadEvent(@Nullable WorldClient worldClient) {
      super(false, 1, null);
      this.worldClient = worldClient;
   }

   @Nullable
   public final WorldClient getWorldClient() {
      return this.worldClient;
   }
}
