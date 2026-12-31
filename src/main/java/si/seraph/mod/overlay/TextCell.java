package si.seraph.mod.overlay;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.util.ChatUtil;

public final class TextCell implements OverlayCell {
   @NotNull
   public static final OverlayColorUtil overlayColorUtil = new OverlayColorUtil(null);
   @NotNull
   private final String text;
   private final int color;
   private final int width;

   public TextCell(@NotNull String text, int color) {
      this.text = text;
      this.color = color;
      this.width = ChatUtil.getMinecraft().fontRendererObj.getStringWidth(this.text);
   }

   public TextCell(String text, int color, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(text, ((mask & 2) != 0) ? -1 : color);
   }

   @NotNull
   public final String getText() {
      return this.text;
   }

   public final int getColor() {
      return this.color;
   }

   @Override
   public int getWidth() {
      return this.width;
   }

   @Override
   public void draw(float x, float y, int width) {
      PlayerHeadCells.accessResetRenderState();
      ChatUtil.getMinecraft().fontRendererObj.drawStringWithShadow(this.text, x, y, this.color);
   }
}
