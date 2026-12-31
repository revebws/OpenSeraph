package si.seraph.mod.feature.anticheat;

import net.minecraft.entity.player.EntityPlayer;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;

public final class AutoBlockCheck implements AnticheatCheck {
   private int blockingSwingTicks;

   @Override
   public void update(@NotNull EntityPlayer entityPlayer) {
      if (entityPlayer.isSwingInProgress && entityPlayer.isBlocking()) {
         int previousTicks = this.blockingSwingTicks++;
      } else {
         this.blockingSwingTicks = 0;
      }
   }

   @Override
   public boolean isFlagged() {
      return this.blockingSwingTicks > Seraph.INSTANCE.getSettingsView().getAutoBlockThreshold();
   }

   @Override
   public void reset() {
      this.blockingSwingTicks = 0;
   }
}
