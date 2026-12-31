package si.seraph.mod.feature.anticheat;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class AnticheatPlayerData {
   @NotNull
   private final String uuid;
   @NotNull
   private final String name;
   private final double posX;
   private final double posY;
   private final double posZ;
   private final double motionX;
   private final double motionY;
   private final double motionZ;
   private final float rotationYaw;
   private final float rotationPitch;
   private final boolean isSneaking;
   private final boolean isSprinting;
   private final boolean isSwingInProgress;
   private final boolean onGround;
   @NotNull
   private final String heldItemName;

   public AnticheatPlayerData(
      @NotNull String uuid,
      @NotNull String name,
      double posX,
      double posY,
      double posZ,
      double motionX,
      double motionY,
      double motionZ,
      float rotationYaw,
      float rotationPitch,
      boolean isSneaking,
      boolean isSprinting,
      boolean isSwingInProgress,
      boolean onGround,
      @NotNull String heldItemName
   ) {
      this.uuid = uuid;
      this.name = name;
      this.posX = posX;
      this.posY = posY;
      this.posZ = posZ;
      this.motionX = motionX;
      this.motionY = motionY;
      this.motionZ = motionZ;
      this.rotationYaw = rotationYaw;
      this.rotationPitch = rotationPitch;
      this.isSneaking = isSneaking;
      this.isSprinting = isSprinting;
      this.isSwingInProgress = isSwingInProgress;
      this.onGround = onGround;
      this.heldItemName = heldItemName;
   }

   @NotNull
   public final String getUuid() {
      return this.uuid;
   }

   @NotNull
   public final String getName() {
      return this.name;
   }

   public final double getPosX() {
      return this.posX;
   }

   public final double getPosY() {
      return this.posY;
   }

   public final double getPosZ() {
      return this.posZ;
   }

   public final double getMotionX() {
      return this.motionX;
   }

   public final double getMotionY() {
      return this.motionY;
   }

   public final double getMotionZ() {
      return this.motionZ;
   }

   public final float getRotationYaw() {
      return this.rotationYaw;
   }

   public final float getRotationPitch() {
      return this.rotationPitch;
   }

   public final boolean isSneaking() {
      return this.isSneaking;
   }

   public final boolean isSprinting() {
      return this.isSprinting;
   }

   public final boolean isSwingInProgress() {
      return this.isSwingInProgress;
   }

   public final boolean isOnGround() {
      return this.onGround;
   }

   @NotNull
   public final String getHeldItemName() {
      return this.heldItemName;
   }

   @NotNull
   public final String component1() {
      return this.uuid;
   }

   @NotNull
   public final String component2() {
      return this.name;
   }

   public final double component3() {
      return this.posX;
   }

   public final double component4() {
      return this.posY;
   }

   public final double component5() {
      return this.posZ;
   }

   public final double component6() {
      return this.motionX;
   }

   public final double component7() {
      return this.motionY;
   }

   public final double component8() {
      return this.motionZ;
   }

   public final float component9() {
      return this.rotationYaw;
   }

   public final float component10() {
      return this.rotationPitch;
   }

   public final boolean component11() {
      return this.isSneaking;
   }

   public final boolean component12() {
      return this.isSprinting;
   }

   public final boolean component13() {
      return this.isSwingInProgress;
   }

   public final boolean component14() {
      return this.onGround;
   }

   @NotNull
   public final String component15() {
      return this.heldItemName;
   }

   @NotNull
   public final AnticheatPlayerData copy(
      @NotNull String uuid,
      @NotNull String name,
      double posX,
      double posY,
      double posZ,
      double motionX,
      double motionY,
      double motionZ,
      float rotationYaw,
      float rotationPitch,
      boolean isSneaking,
      boolean isSprinting,
      boolean isSwingInProgress,
      boolean onGround,
      @NotNull String heldItemName
   ) {
      return new AnticheatPlayerData(uuid, name, posX, posY, posZ, motionX, motionY, motionZ, rotationYaw, rotationPitch, isSneaking, isSprinting, isSwingInProgress, onGround, heldItemName);
   }

   @NotNull
   @Override
   public String toString() {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("AnticheatPlayerData(uuid=")
         .append(this.uuid)
         .append(", name=")
         .append(this.name)
         .append(", posX=")
         .append(this.posX)
         .append(", posY=")
         .append(this.posY)
         .append(", posZ=")
         .append(this.posZ)
         .append(", motionX=")
         .append(this.motionX)
         .append(", motionY=")
         .append(this.motionY)
         .append(", motionZ=")
         .append(this.motionZ)
         .append(", rotationYaw=")
         .append(this.rotationYaw)
         .append(", rotationPitch=")
         .append(this.rotationPitch)
         .append(", isSneaking=")
         .append(this.isSneaking)
         .append(", isSprinting=");
      stringBuilder.append(this.isSprinting)
         .append(", isSwingInProgress=")
         .append(this.isSwingInProgress)
         .append(", onGround=")
         .append(this.onGround)
         .append(", heldItemName=")
         .append(this.heldItemName)
         .append(')');
      return stringBuilder.toString();
   }

   @Override
   public int hashCode() {
      int hash = this.uuid.hashCode();
      hash = hash * 31 + this.name.hashCode();
      hash = hash * 31 + Double.hashCode(this.posX);
      hash = hash * 31 + Double.hashCode(this.posY);
      hash = hash * 31 + Double.hashCode(this.posZ);
      hash = hash * 31 + Double.hashCode(this.motionX);
      hash = hash * 31 + Double.hashCode(this.motionY);
      hash = hash * 31 + Double.hashCode(this.motionZ);
      hash = hash * 31 + Float.hashCode(this.rotationYaw);
      hash = hash * 31 + Float.hashCode(this.rotationPitch);
      hash = hash * 31 + Boolean.hashCode(this.isSneaking);
      hash = hash * 31 + Boolean.hashCode(this.isSprinting);
      hash = hash * 31 + Boolean.hashCode(this.isSwingInProgress);
      hash = hash * 31 + Boolean.hashCode(this.onGround);
      return hash * 31 + this.heldItemName.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof AnticheatPlayerData)) {
         return false;
      } else {
         AnticheatPlayerData anticheatPlayerData = (AnticheatPlayerData)other;
         if (!Intrinsics.areEqual(this.uuid, anticheatPlayerData.uuid)) {
            return false;
         } else if (!Intrinsics.areEqual(this.name, anticheatPlayerData.name)) {
            return false;
         } else if (Double.compare(this.posX, anticheatPlayerData.posX) != 0) {
            return false;
         } else if (Double.compare(this.posY, anticheatPlayerData.posY) != 0) {
            return false;
         } else if (Double.compare(this.posZ, anticheatPlayerData.posZ) != 0) {
            return false;
         } else if (Double.compare(this.motionX, anticheatPlayerData.motionX) != 0) {
            return false;
         } else if (Double.compare(this.motionY, anticheatPlayerData.motionY) != 0) {
            return false;
         } else if (Double.compare(this.motionZ, anticheatPlayerData.motionZ) != 0) {
            return false;
         } else if (Float.compare(this.rotationYaw, anticheatPlayerData.rotationYaw) != 0) {
            return false;
         } else if (Float.compare(this.rotationPitch, anticheatPlayerData.rotationPitch) != 0) {
            return false;
         } else if (this.isSneaking != anticheatPlayerData.isSneaking) {
            return false;
         } else if (this.isSprinting != anticheatPlayerData.isSprinting) {
            return false;
         } else if (this.isSwingInProgress != anticheatPlayerData.isSwingInProgress) {
            return false;
         } else {
            return this.onGround == anticheatPlayerData.onGround && Intrinsics.areEqual(this.heldItemName, anticheatPlayerData.heldItemName);
         }
      }
   }
}
