package si.seraph.mod.asm;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.minecraft.entity.EntityLivingBase;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.RenderLivingPostEvent;
import si.seraph.mod.event.RenderLivingPreEvent;

public final class RendererLivingEntityTransformerCompanion {

   private RendererLivingEntityTransformerCompanion() {
   }

   @Nullable
   public final EntityLivingBase getRenderedEntity() {
      return RendererLivingEntityTransformer.access$getE$cp();
   }

   public final void setRenderedEntity(@Nullable EntityLivingBase entityLivingBase) {
      RendererLivingEntityTransformer.access$setE$cp(entityLivingBase);
   }

   public final double getRenderX() {
      return RendererLivingEntityTransformer.access$getX$cp();
   }

   public final void setRenderX(double x) {
      RendererLivingEntityTransformer.access$setX$cp(x);
   }

   public final double getRenderY() {
      return RendererLivingEntityTransformer.access$getY$cp();
   }

   public final void setRenderY(double y) {
      RendererLivingEntityTransformer.access$setY$cp(y);
   }

   public final double getRenderZ() {
      return RendererLivingEntityTransformer.access$getZ$cp();
   }

   public final void setRenderZ(double z) {
      RendererLivingEntityTransformer.access$setZ$cp(z);
   }

   public final float getRenderPartialTicks() {
      return RendererLivingEntityTransformer.access$getPartial$cp();
   }

   public final void setRenderPartialTicks(float partialTicks) {
      RendererLivingEntityTransformer.access$setPartial$cp(partialTicks);
   }

   @JvmStatic
   public final void onRender(@NotNull EntityLivingBase entityLivingBase, float partialTicks, double x, double y, double z) {
      this.setRenderedEntity(entityLivingBase);
      this.setRenderX(x);
      this.setRenderY(y);
      this.setRenderZ(z);
      this.setRenderPartialTicks(partialTicks);
      Seraph.INSTANCE.getEventBus().post(new RenderLivingPreEvent(entityLivingBase, this.getRenderPartialTicks(), x, y, z));
   }

   @JvmStatic
   public final void onRenderPost() {
      Seraph.INSTANCE.getEventBus().post(new RenderLivingPostEvent(this.getRenderedEntity(), this.getRenderPartialTicks(), this.getRenderX(), this.getRenderY(), this.getRenderZ()));
      this.setRenderedEntity(null);
   }

   public RendererLivingEntityTransformerCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
