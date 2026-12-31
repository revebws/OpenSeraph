package si.seraph.mod.overlay;

import java.util.List;

import kotlin.ranges.RangesKt;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.util.ChatUtil;

public final class TagListCell implements OverlayCell {
   @NotNull
   public static final TagListCellCompanion companion = new TagListCellCompanion(null);
   @NotNull
   private final List<Tag> tags;
   private final int totalWidth;
   public static final int TAG_SPACING = 3;
   public static final int ICON_LABEL_SPACING = 1;

   public TagListCell(@NotNull List<Tag> tags) {
      this.tags = tags;
      Iterable iterable = this.tags;
      int widthSum = 0;

      for (Object entry : iterable) {
         Tag tag = (Tag)entry;
         int tagWidth = tag.calculateWidth();
         widthSum += tagWidth;
      }

      this.totalWidth = widthSum + RangesKt.coerceAtLeast((this.tags.size() - 1) * 3, 0);
   }

   @Override
   public int getWidth() {
      return this.totalWidth;
   }

   @Override
   public void draw(float x, float y, int width) {
      PlayerHeadCells.accessResetRenderState();
      float currentX = x;

      for (Tag tag : this.tags) {
         if (tag.getTexture() != null) {
            GlStateManager.color(
               (tag.getColor() >> 16 & 0xFF) / 255.0F,
               (tag.getColor() >> 8 & 0xFF) / 255.0F,
               (tag.getColor() & 0xFF) / 255.0F,
               (tag.getColor() >> 24 & 0xFF) / 255.0F
            );
            GlStateManager.bindTexture(tag.getTexture());
            Gui.drawScaledCustomSizeModalRect((int)currentX, (int)y, 0.0F, 0.0F, 1, 1, 8, 8, 1.0F, 1.0F);
            currentX += 8;
            if (tag.getLabel() != null) {
               currentX += 1;
            }
         }

         if (tag.getLabel() != null) {
            ChatUtil.getMinecraft().fontRendererObj.drawStringWithShadow(tag.getLabel(), currentX, y, tag.getColor());
            currentX += ChatUtil.getMinecraft().fontRendererObj.getStringWidth(tag.getLabel());
         }

         currentX += 3;
      }
   }
}
