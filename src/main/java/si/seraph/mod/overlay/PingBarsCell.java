package si.seraph.mod.overlay;

import net.minecraft.client.gui.Gui;
import net.minecraft.client.network.NetworkPlayerInfo;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.util.ChatUtil;

public final class PingBarsCell implements OverlayCell {
   @NotNull
   private final NetworkPlayerInfo networkPlayerInfo;

   public PingBarsCell(@NotNull NetworkPlayerInfo networkPlayerInfo) {
      this.networkPlayerInfo = networkPlayerInfo;
   }

   @NotNull
   public final NetworkPlayerInfo getNetworkPlayerInfo() {
      return this.networkPlayerInfo;
   }

   @Override
   public int getWidth() {
      return 10;
   }

   @Override
   public void draw(float x, float y, int width) {
      PlayerHeadCells.accessResetRenderState();
      int responseTime = this.networkPlayerInfo.getResponseTime();
      int barLevel = responseTime < 0 ? 5 : (responseTime < 150 ? 0 : (responseTime < 300 ? 1 : (responseTime < 600 ? 2 : (responseTime < 1000 ? 3 : 4))));
      ChatUtil.getMinecraft().getTextureManager().bindTexture(Gui.icons);
      Gui.drawScaledCustomSizeModalRect((int)x, (int)y, 0.0F, 176 + barLevel * 8, 10, 8, 10, 8, 256.0F, 256.0F);
   }
}
