package si.seraph.mod.plugin;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@PluginNamedType(
   name = "entityVelocity",
   type = EntityVelocityData.class
)
public final class EntityVelocityData {
   private final int entityId;
   private final double motionX;
   private final double motionY;
   private final double motionZ;

   public EntityVelocityData(int entityId, double motionX, double motionY, double motionZ) {
      this.entityId = entityId;
      this.motionX = motionX;
      this.motionY = motionY;
      this.motionZ = motionZ;
   }

   public final int getEntityId() {
      return this.entityId;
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

   public final int component1() {
      return this.entityId;
   }

   public final double component2() {
      return this.motionX;
   }

   public final double component3() {
      return this.motionY;
   }

   public final double component4() {
      return this.motionZ;
   }

   @NotNull
   public final EntityVelocityData copy(int entityId, double motionX, double motionY, double motionZ) {
      return new EntityVelocityData(entityId, motionX, motionY, motionZ);
   }

   @NotNull
   @Override
   public String toString() {
      return "EntityVelocityData(entityId=" + this.entityId + ", motionX=" + this.motionX + ", motionY=" + this.motionY + ", motionZ=" + this.motionZ + ')';
   }

   @Override
   public int hashCode() {
      int hash = Integer.hashCode(this.entityId);
      hash = hash * 31 + Double.hashCode(this.motionX);
      hash = hash * 31 + Double.hashCode(this.motionY);
      return hash * 31 + Double.hashCode(this.motionZ);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof EntityVelocityData)) {
         return false;
      } else {
         EntityVelocityData entityVelocityData = (EntityVelocityData)other;
         if (this.entityId != entityVelocityData.entityId) {
            return false;
         } else if (Double.compare(this.motionX, entityVelocityData.motionX) != 0) {
            return false;
         } else {
            return Double.compare(this.motionY, entityVelocityData.motionY) == 0 && Double.compare(this.motionZ, entityVelocityData.motionZ) == 0;
         }
      }
   }
}
