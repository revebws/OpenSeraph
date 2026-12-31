package si.seraph.mod.plugin;

import kotlin.ranges.RangesKt;
import net.minecraft.client.entity.EntityPlayerSP;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.util.ChatUtil;

public final class PluginSelfApi {
   @NotNull
   private final PluginModule pluginContext;

   public PluginSelfApi(@NotNull PluginModule pluginContext) {
      this.pluginContext = pluginContext;
   }

   private final boolean canControlPlayer() {
      return PluginContext.INSTANCE.isAllowed(this.pluginContext.getModuleName(), "player");
   }

   public final float getYaw() {
      EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
      return entityPlayerSP != null ? entityPlayerSP.rotationYaw : 0.0F;
   }

   public final float getPitch() {
      EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
      return entityPlayerSP != null ? entityPlayerSP.rotationPitch : 0.0F;
   }

   public final double getMotionX() {
      EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
      return entityPlayerSP != null ? entityPlayerSP.motionX : 0.0;
   }

   public final double getMotionY() {
      EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
      return entityPlayerSP != null ? entityPlayerSP.motionY : 0.0;
   }

   public final double getMotionZ() {
      EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
      return entityPlayerSP != null ? entityPlayerSP.motionZ : 0.0;
   }

   public final double getSpeed() {
      EntityPlayerSP thePlayer = ChatUtil.getMinecraft().thePlayer;
      if (thePlayer == null) {
         return 0.0;
      } else {
         EntityPlayerSP entityPlayerSP = thePlayer;
         return Math.sqrt(entityPlayerSP.motionX * entityPlayerSP.motionX + entityPlayerSP.motionZ * entityPlayerSP.motionZ);
      }
   }

   public final boolean isMoving() {
      return this.getSpeed() > 0.001;
   }

   public final boolean isSprinting() {
      EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
      return entityPlayerSP != null && entityPlayerSP.isSprinting();
   }

   public final boolean isSneaking() {
      EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
      return entityPlayerSP != null && entityPlayerSP.isSneaking();
   }

   public final boolean isOnGround() {
      EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
      return entityPlayerSP != null && entityPlayerSP.onGround;
   }

   public final boolean isInWater() {
      EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
      return entityPlayerSP != null && entityPlayerSP.isInWater();
   }

   public final void setRotation(float rotationYaw, float rotationPitch) {
      if (this.canControlPlayer()) {
         EntityPlayerSP thePlayer = ChatUtil.getMinecraft().thePlayer;
         if (thePlayer != null) {
            EntityPlayerSP entityPlayerSP = thePlayer;
            entityPlayerSP.rotationYaw = rotationYaw;
            entityPlayerSP.rotationPitch = RangesKt.coerceIn(rotationPitch, -90.0F, 90.0F);
         }
      }
   }

   public final void setMotion(double motionX, double motionY, double motionZ) {
      if (this.canControlPlayer()) {
         EntityPlayerSP thePlayer = ChatUtil.getMinecraft().thePlayer;
         if (thePlayer != null) {
            EntityPlayerSP entityPlayerSP = thePlayer;
            entityPlayerSP.motionX = motionX;
            entityPlayerSP.motionY = motionY;
            entityPlayerSP.motionZ = motionZ;
         }
      }
   }

   public final void setSprinting(boolean sprinting) {
      if (this.canControlPlayer()) {
         EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
         if (entityPlayerSP != null) {
            entityPlayerSP.setSprinting(sprinting);
         }
      }
   }

   public final void setSneaking(boolean sneaking) {
      if (this.canControlPlayer()) {
         EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
         if (entityPlayerSP != null) {
            entityPlayerSP.setSneaking(sneaking);
         }
      }
   }
}
