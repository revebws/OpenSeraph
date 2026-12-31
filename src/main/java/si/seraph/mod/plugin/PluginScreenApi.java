package si.seraph.mod.plugin;

import kotlin.jvm.JvmOverloads;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.util.ChatUtil;

public final class PluginScreenApi {
   @NotNull
   private final PluginModule pluginContext;

   public PluginScreenApi(@NotNull PluginModule pluginContext) {
      this.pluginContext = pluginContext;
   }

   private final boolean canRender() {
      return PluginContext.INSTANCE.isAllowed(this.pluginContext.getModuleName(), "render");
   }

   public final int getScreenWidth() {
      return new ScaledResolution(ChatUtil.getMinecraft()).getScaledWidth();
   }

   public final int getScreenHeight() {
      return new ScaledResolution(ChatUtil.getMinecraft()).getScaledHeight();
   }

   @JvmOverloads
   public final void drawText(@NotNull String text, double x, double y, long color, boolean shadow) {
      if (this.canRender()) {
         if (ChatUtil.getMinecraft().thePlayer != null) {
            if (shadow) {
               ChatUtil.getMinecraft().fontRendererObj.drawStringWithShadow(text, (float)x, (float)y, (int)color);
            } else {
               ChatUtil.getMinecraft().fontRendererObj.drawString(text, (int)x, (int)y, (int)color);
            }
         }
      }
   }

   public static void drawText$default(PluginScreenApi pluginScreenApi, String text, double x, double y, long color, boolean shadow, int mask, Object unused) {
      if ((mask & 16) != 0) {
         shadow = true;
      }

      pluginScreenApi.drawText(text, x, y, color, shadow);
   }

   public final int getTextWidth(@NotNull String text) {
      return ChatUtil.getMinecraft().fontRendererObj.getStringWidth(text);
   }

   public final void drawRect(double x, double y, double width, double height, long color) {
      if (this.canRender()) {
         Gui.drawRect((int)x, (int)y, (int)(x + width), (int)(y + height), (int)color);
      }
   }

   @JvmOverloads
   public final void drawText(@NotNull String text, double x, double y, long color) {
      drawText$default(this, text, x, y, color, false, 16, null);
   }
}
