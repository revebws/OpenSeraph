package si.seraph.mod.feature.render;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.ranges.RangesKt;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.RenderLivingPostEvent;
import si.seraph.mod.event.RenderLivingPreEvent;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.resource.ClientLogos;

public final class PatAnimationRenderer {
   @NotNull
   public static final PatAnimationRenderer INSTANCE = new PatAnimationRenderer();

   private PatAnimationRenderer() {
   }

   @NotNull
   public final Pair<Float, Float> getSquishTransform(@NotNull PatAnimation state, @NotNull Entity entity, float partialTicks) {
      float progress = state.getProgress(partialTicks);
      float eased = (float)(1 - Math.pow(1 - progress, 2.0));
      float squishAmount = 0.2F / entity.height;
      return TuplesKt.to(eased, (float)(1 - squishAmount * Math.sin(eased * Math.PI)));
   }

   @Subscribe
   public final void onRenderLivingPre(@NotNull RenderLivingPreEvent event) {
      if (Seraph.INSTANCE.getSettingsView().isPatpatModToggle()) {
         PatAnimation activeAnimation = PatTargetTracker.INSTANCE.getAnimation(event.getEntityLivingBase());
         if (activeAnimation != null) {
            PatAnimation patAnimation = activeAnimation;
            GlStateManager.pushMatrix();
            GlStateManager.scale(1.0F, this.getSquishTransform(patAnimation, event.getEntityLivingBase(), event.getPartialTicks()).getSecond().floatValue(), 1.0F);
         }
      }
   }

   @Subscribe
   public final void onRenderLivingPost(@NotNull RenderLivingPostEvent event) {
      if (Seraph.INSTANCE.getSettingsView().isPatpatModToggle()) {
         PatAnimation activeAnimation = PatTargetTracker.INSTANCE.getAnimation(event.getEntityLivingBase());
         if (activeAnimation != null) {
            PatAnimation patAnimation = activeAnimation;
            GlStateManager.popMatrix();
            Pair transform = this.getSquishTransform(patAnimation, event.getEntityLivingBase(), event.getPartialTicks());
            float easedProgress = ((Number)transform.component1()).floatValue();
            float heightScale = ((Number)transform.component2()).floatValue();
            int frame = RangesKt.coerceAtMost((int)Math.floor(5 * easedProgress), 4);
            this.renderPatHand(event.getX(), event.getY(), event.getZ(), event.getEntityLivingBase().height, heightScale, frame);
         }
      }
   }

   private final void renderPatHand(double x, double y, double z, float entityHeight, float heightScale, int frame) {
      GlStateManager.pushMatrix();
      GlStateManager.translate(x, y, z);
      float scaledHeight = entityHeight * heightScale;
      GlStateManager.translate(0.0F, scaledHeight + 0.11F, 0.0F);
      float playerViewY = Minecraft.getMinecraft().getRenderManager().playerViewY;
      float playerViewX = Minecraft.getMinecraft().getRenderManager().playerViewX;
      GlStateManager.rotate(-playerViewY, 0.0F, 1.0F, 0.0F);
      GlStateManager.rotate(playerViewX, 1.0F, 0.0F, 0.0F);
      GlStateManager.scale(0.85F, 0.85F, 0.85F);
      ClientLogos.patpatLogo.bind();
      GlStateManager.enableBlend();
      GlStateManager.blendFunc(770, 771);
      GlStateManager.disableLighting();
      float frameWidth = 0.2F;
      float minU = frame * frameWidth;
      float maxU = minU + frameWidth;
      Tessellator tessellator = Tessellator.getInstance();
      WorldRenderer worldRenderer = tessellator.getWorldRenderer();
      worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
      worldRenderer.pos(-0.5, 0.5, 0.0).tex(minU, 0.0).color(255, 255, 255, 255).endVertex();
      worldRenderer.pos(0.5, 0.5, 0.0).tex(maxU, 0.0).color(255, 255, 255, 255).endVertex();
      worldRenderer.pos(0.5, -0.5, 0.0).tex(maxU, 1.0).color(255, 255, 255, 255).endVertex();
      worldRenderer.pos(-0.5, -0.5, 0.0).tex(minU, 1.0).color(255, 255, 255, 255).endVertex();
      tessellator.draw();
      GlStateManager.enableLighting();
      GlStateManager.disableBlend();
      GlStateManager.popMatrix();
   }
}
