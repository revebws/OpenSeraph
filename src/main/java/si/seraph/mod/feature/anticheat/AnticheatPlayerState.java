package si.seraph.mod.feature.anticheat;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemBlock;
import org.jetbrains.annotations.NotNull;

public final class AnticheatPlayerState {
   private double horizontalSpeed;
   private int ticksExisted;
   private int fastTicks;
   private int blockingSwingTicks;
   private int lastFastTick;
   private int lastSneakTick;
   private double motionZ;
   private int scaffoldSwingCount;
   private double motionY;
   private boolean scaffoldCountSuppressed;
   private double motionX;
   private int fastWindowStartTick;

   public final double getHorizontalSpeed() {
      return this.horizontalSpeed;
   }

   public final void setHorizontalSpeed(double horizontalSpeed) {
      this.horizontalSpeed = horizontalSpeed;
   }

   public final int getTicksExisted() {
      return this.ticksExisted;
   }

   public final void setTicksExisted(int ticksExisted) {
      this.ticksExisted = ticksExisted;
   }

   public final int getFastTicks() {
      return this.fastTicks;
   }

   public final void setFastTicks(int fastTicks) {
      this.fastTicks = fastTicks;
   }

   public final int getBlockingSwingTicks() {
      return this.blockingSwingTicks;
   }

   public final void setBlockingSwingTicks(int blockingSwingTicks) {
      this.blockingSwingTicks = blockingSwingTicks;
   }

   public final int getLastFastTick() {
      return this.lastFastTick;
   }

   public final void setLastFastTick(int lastFastTick) {
      this.lastFastTick = lastFastTick;
   }

   public final int getLastSneakTick() {
      return this.lastSneakTick;
   }

   public final void setLastSneakTick(int lastSneakTick) {
      this.lastSneakTick = lastSneakTick;
   }

   public final double getMotionZ() {
      return this.motionZ;
   }

   public final void setMotionZ(double motionZ) {
      this.motionZ = motionZ;
   }

   public final int getScaffoldSwingCount() {
      return this.scaffoldSwingCount;
   }

   public final void setScaffoldSwingCount(int scaffoldSwingCount) {
      this.scaffoldSwingCount = scaffoldSwingCount;
   }

   public final double getMotionY() {
      return this.motionY;
   }

   public final void setMotionY(double motionY) {
      this.motionY = motionY;
   }

   public final boolean isScaffoldCountSuppressed() {
      return this.scaffoldCountSuppressed;
   }

   public final void setScaffoldCountSuppressed(boolean scaffoldCountSuppressed) {
      this.scaffoldCountSuppressed = scaffoldCountSuppressed;
   }

   public final double getMotionX() {
      return this.motionX;
   }

   public final void setMotionX(double motionX) {
      this.motionX = motionX;
   }

   public final void updateFrom(@NotNull EntityPlayer entityPlayer) {
      int ticksExisted = entityPlayer.ticksExisted;
      this.motionX = entityPlayer.posX - entityPlayer.lastTickPosX;
      this.motionY = entityPlayer.posY - entityPlayer.lastTickPosY;
      this.motionZ = entityPlayer.posZ - entityPlayer.lastTickPosZ;
      this.horizontalSpeed = Math.max(Math.abs(this.motionX), Math.abs(this.motionZ));
      if (ticksExisted - this.fastWindowStartTick >= 20) {
         this.fastTicks = 0;
         this.fastWindowStartTick = ticksExisted;
      }

      if (this.horizontalSpeed >= 0.3) {
         int previousFastTicks = this.fastTicks++;
         this.lastFastTick = ticksExisted;
      } else {
         this.fastTicks = 0;
      }

      if (Math.abs(this.motionY) >= 0.1) {
         this.ticksExisted = ticksExisted;
      }

      if (entityPlayer.isSneaking()) {
         this.lastSneakTick = ticksExisted;
      }

      if (entityPlayer.isSwingInProgress && entityPlayer.isBlocking()) {
         int previousSwingTicks = this.blockingSwingTicks++;
      } else {
         this.blockingSwingTicks = 0;
      }

      if (!(entityPlayer.rotationPitch >= 70.0F) || entityPlayer.getHeldItem() == null || !(entityPlayer.getHeldItem().getItem() instanceof ItemBlock)) {
         this.scaffoldSwingCount = 0;
      } else if (entityPlayer.swingProgressInt == 1) {
         if (!this.scaffoldCountSuppressed && entityPlayer.isSneaking()) {
            int previousSwingCount = this.scaffoldSwingCount++;
         } else {
            this.scaffoldSwingCount = 0;
         }
      }
   }
}
