package si.seraph.mod.overlay;

import net.minecraft.client.gui.Gui;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EnumPlayerModelParts;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.util.ChatUtil;

public final class UpsideDownPlayers implements OverlayCell {
   @NotNull
   private final NetworkPlayerInfo info;

   public UpsideDownPlayers(@NotNull NetworkPlayerInfo info) {
      this.info = info;
   }

   @NotNull
   public final NetworkPlayerInfo getInfo() {
      return this.info;
   }

   @Override
   public int getWidth() {
      return 9;
   }

   @Override
   public void draw(float x, float y, int width) {
      PlayerHeadCells.accessResetRenderState();
      EntityPlayer entityPlayer = ChatUtil.getMinecraft().theWorld.getPlayerEntityByUUID(this.info.getGameProfile().getId());
      boolean isUpsideDown = entityPlayer != null
         && entityPlayer.isWearing(EnumPlayerModelParts.CAPE)
         && (this.info.getGameProfile().getName().equals("Dinnerbone") || this.info.getGameProfile().getName().equals("Grumm"));
      ChatUtil.getMinecraft().getTextureManager().bindTexture(this.info.getLocationSkin());
      int faceV = 8 + (isUpsideDown ? 8 : 0);
      int faceHeight = 8 * (isUpsideDown ? -1 : 1);
      Gui.drawScaledCustomSizeModalRect((int)x, (int)y, 8.0F, faceV, 8, faceHeight, 8, 8, 64.0F, 64.0F);
      if (entityPlayer != null && entityPlayer.isWearing(EnumPlayerModelParts.HAT)) {
         int hatV = 8 + (isUpsideDown ? 8 : 0);
         int hatHeight = 8 * (isUpsideDown ? -1 : 1);
         Gui.drawScaledCustomSizeModalRect((int)x, (int)y, 40.0F, hatV, 8, hatHeight, 8, 8, 64.0F, 64.0F);
      }
   }
}
