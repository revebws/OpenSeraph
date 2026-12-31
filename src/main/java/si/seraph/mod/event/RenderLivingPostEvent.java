package si.seraph.mod.event;

import net.minecraft.entity.EntityLivingBase;
import org.jetbrains.annotations.NotNull;

public final class RenderLivingPostEvent extends Event implements RenderLivingEvent {
   @NotNull
   private final EntityLivingBase entityLivingBase;
   private final float partialTicks;
   private final double x;
   private final double y;
   private final double z;

   public RenderLivingPostEvent(@NotNull EntityLivingBase entityLivingBase, float partialTicks, double x, double y, double z) {
      super(false, 1, null);
      this.entityLivingBase = entityLivingBase;
      this.partialTicks = partialTicks;
      this.x = x;
      this.y = y;
      this.z = z;
   }

   @NotNull
   public final EntityLivingBase getEntityLivingBase() {
      return this.entityLivingBase;
   }

   public final float getPartialTicks() {
      return this.partialTicks;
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
}
