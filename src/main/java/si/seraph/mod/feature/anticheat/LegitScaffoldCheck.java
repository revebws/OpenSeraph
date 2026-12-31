package si.seraph.mod.feature.anticheat;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemBlock;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;

public final class LegitScaffoldCheck implements AnticheatCheck {
   @NotNull
   private final Map<UUID, Long> sneakStartTicks = new HashMap<>();
   @NotNull
   private final Map<UUID, Long> sneakEndTicks = new HashMap<>();
   @NotNull
   private final Map<UUID, Boolean> wasSneaking = new HashMap<>();
   @NotNull
   private final Map<UUID, Long> lastSwingTicks = new HashMap<>();
   @NotNull
   private final Map<UUID, List<Integer>> sneakDurations = new HashMap<>();
   @NotNull
   private final Map<UUID, Long> lastFlagTicks = new HashMap<>();
   private final long flagCooldownTicks = 60L;
   private boolean flagged;

   @Override
   public void update(@NotNull EntityPlayer player) {
      if (player != Minecraft.getMinecraft().thePlayer) {
         UUID uUID = player.getUniqueID();
         long ticksExisted = player.ticksExisted;
         boolean sneaking = player.isSneaking();
         Object previousSneaking = this.wasSneaking.getOrDefault(uUID, false);
         Intrinsics.checkNotNull(previousSneaking, "null cannot be cast to non-null type kotlin.Boolean");
         boolean sneakedBefore = (Boolean)previousSneaking;
         if (sneaking && !sneakedBefore) {
            this.sneakStartTicks.put(uUID, ticksExisted);
         } else if (!sneaking && sneakedBefore) {
            this.sneakEndTicks.put(uUID, ticksExisted);
            previousSneaking = this.sneakStartTicks.getOrDefault(uUID, ticksExisted - 1L);
            Intrinsics.checkNotNull(previousSneaking, "null cannot be cast to non-null type kotlin.Long");
            long sneakStart = (Long)previousSneaking;
            int sneakDuration = (int)(ticksExisted - sneakStart);
            previousSneaking = this.sneakDurations;
            Function1 createList = uuid -> new ArrayList();
            ((List)((Map)previousSneaking).computeIfAbsent(uUID, key -> (List<Integer>)createList.invoke(key))).add(0, sneakDuration);
            if (this.sneakDurations.get(uUID).size() > 5) {
               this.sneakDurations.get(uUID).remove(5);
            }
         }

         this.wasSneaking.put(uUID, sneaking);
         if (player.isSwingInProgress) {
            if (!(player.prevSwingProgress == player.swingProgress)) {
               this.lastSwingTicks.put(uUID, ticksExisted);
            }
         }

         if (player.rotationPitch >= 60.0F && player.getHeldItem() != null && player.getHeldItem().getItem() instanceof ItemBlock && player.onGround) {
            previousSneaking = this.sneakEndTicks.getOrDefault(uUID, 0L);
            Intrinsics.checkNotNull(previousSneaking, "null cannot be cast to non-null type kotlin.Long");
            long sneakEnd = (Long)previousSneaking;
            previousSneaking = this.lastSwingTicks.getOrDefault(uUID, Long.MIN_VALUE);
            Intrinsics.checkNotNull(previousSneaking, "null cannot be cast to non-null type kotlin.Long");
            long lastSwing = (Long)previousSneaking;
            Long startTick = this.sneakStartTicks.getOrDefault(uUID, sneakEnd - 1L);
            long endTick;
            long beginTick;
            if (startTick == null) {
               beginTick = sneakEnd - 1L;
               endTick = sneakEnd;
            } else {
               beginTick = startTick;
               endTick = sneakEnd;
            }

            int lastSneakDuration = (int)(endTick - beginTick);
            int legitScaffoldThreshold = Seraph.INSTANCE.getSettingsView().getLegitScaffoldThreshold();
            boolean isShortSneak;
            if (1 <= lastSneakDuration) {
               if (lastSneakDuration <= legitScaffoldThreshold) {
                  isShortSneak = true;
               } else {
                  isShortSneak = false;
               }
            } else {
               isShortSneak = false;
            }

            boolean swungAfterSneak = lastSwing >= sneakEnd && lastSwing <= sneakEnd + 1L;

            previousSneaking = this.sneakDurations.getOrDefault(uUID, new ArrayList<>());
            Intrinsics.checkNotNull(previousSneaking, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Int?>");
            List durations = TypeIntrinsics.asMutableList(previousSneaking);
            boolean repeatedShortSneaks = durations.size() >= 3 && ((Number)durations.get(0)).intValue() <= legitScaffoldThreshold && ((Number)durations.get(1)).intValue() <= legitScaffoldThreshold && ((Number)durations.get(2)).intValue() <= legitScaffoldThreshold;

            if (isShortSneak && swungAfterSneak && repeatedShortSneaks) {
               previousSneaking = this.lastFlagTicks.getOrDefault(uUID, 0L);
               Intrinsics.checkNotNull(previousSneaking, "null cannot be cast to non-null type kotlin.Long");
               long lastFlag = (Long)previousSneaking;
               if (ticksExisted - lastFlag >= 60L) {
                  this.flagged = true;
                  this.lastFlagTicks.put(uUID, ticksExisted);
               } else {
                  this.flagged = false;
               }
            } else {
               this.flagged = false;
            }
         } else {
            this.flagged = false;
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
