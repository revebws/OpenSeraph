package si.seraph.mod.feature.anticheat;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;

public final class NoBreakDelayCheck implements AnticheatCheck {
   @NotNull
   private final Map<UUID, Long> lastSwingStartTicks = new HashMap<>();
   @NotNull
   private final Map<UUID, Boolean> wasSwinging = new HashMap<>();
   @NotNull
   private final Map<UUID, Long> lastFlagTicks = new HashMap<>();
   @NotNull
   private final Map<UUID, Integer> streaks = new HashMap<>();
   private boolean flagged;

   @Override
   public void update(@NotNull EntityPlayer entityPlayer) {
      UUID uUID;
      long currentTick;
      boolean swinging;
      label57: {
         uUID = entityPlayer.getUniqueID();
         currentTick = entityPlayer.ticksExisted;
         if (entityPlayer.isSwingInProgress) {
            ItemStack itemStack = entityPlayer.getHeldItem();
            if (!((itemStack != null ? itemStack.getItem() : null) instanceof ItemBlock)) {
               swinging = true;
               break label57;
            }
         }

         swinging = false;
      }

      boolean isSwinging = swinging;
      boolean startedSwinging = isSwinging && !this.wasSwinging.getOrDefault(uUID, false);
      this.flagged = false;
      this.wasSwinging.put(uUID, isSwinging);
      if (startedSwinging) {
         Long previousStartTick = this.lastSwingStartTicks.put(uUID, currentTick);
         if (previousStartTick != null) {
            long previousStart = previousStartTick;
            long gap = currentTick - previousStart;
            if (1L > gap || gap > Seraph.INSTANCE.getSettingsView().getNoBreakDelayThreshold()) {
               this.streaks.remove(uUID);
            } else {
               int streak = this.streaks.getOrDefault(uUID, 0).intValue() + 1;
               this.streaks.put(uUID, streak);
               if (streak >= Seraph.INSTANCE.getSettingsView().getNoBreakDelayStreak()) {
                  Long lastFlagTick = this.lastFlagTicks.get(uUID);
                  if (lastFlagTick == null || currentTick - lastFlagTick >= Seraph.INSTANCE.getSettingsView().getNoBreakDelayCooldown()) {
                     this.flagged = true;
                     this.lastFlagTicks.put(uUID, currentTick);
                     this.streaks.remove(uUID);
                  }
               }
            }
         }
      }
   }

   @Override
   public boolean isFlagged() {
      return this.flagged;
   }

   @Override
   public void reset() {
      this.flagged = false;
   }
}
