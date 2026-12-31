package si.seraph.mod.plugin;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@PluginNamedType(
   name = "movement",
   type = MovementData.class
)
public final class MovementData {
   private final double x;
   private final double y;
   private final double z;
   private final float yaw;
   private final float pitch;

   public MovementData(double x, double y, double z, float yaw, float pitch) {
      this.x = x;
      this.y = y;
      this.z = z;
      this.yaw = yaw;
      this.pitch = pitch;
   }

   public final double getX() {
      return this.x;
   }

   public final double getY() {
      return this.y;
   }

   public final double getZ() {
      return this.z;
   }

   public final float getYaw() {
      return this.yaw;
   }

   public final float getPitch() {
      return this.pitch;
   }

   public final double component1() {
      return this.x;
   }

   public final double component2() {
      return this.y;
   }

   public final double component3() {
      return this.z;
   }

   public final float component4() {
      return this.yaw;
   }

   public final float component5() {
      return this.pitch;
   }

   @NotNull
   public final MovementData copy(double x, double y, double z, float yaw, float pitch) {
      return new MovementData(x, y, z, yaw, pitch);
   }

   @NotNull
   @Override
   public String toString() {
      return "MovementData(x=" + this.x + ", y=" + this.y + ", z=" + this.z + ", yaw=" + this.yaw + ", pitch=" + this.pitch + ')';
   }

   @Override
   public int hashCode() {
      int hash = Double.hashCode(this.x);
      hash = hash * 31 + Double.hashCode(this.y);
      hash = hash * 31 + Double.hashCode(this.z);
      hash = hash * 31 + Float.hashCode(this.yaw);
      return hash * 31 + Float.hashCode(this.pitch);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof MovementData)) {
         return false;
      } else {
         MovementData movementData = (MovementData)other;
         if (Double.compare(this.x, movementData.x) != 0) {
            return false;
         } else if (Double.compare(this.y, movementData.y) != 0) {
            return false;
         } else if (Double.compare(this.z, movementData.z) != 0) {
            return false;
         } else {
            return Float.compare(this.yaw, movementData.yaw) == 0 && Float.compare(this.pitch, movementData.pitch) == 0;
         }
      }
   }
}
