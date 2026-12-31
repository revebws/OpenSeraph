package si.seraph.mod.overlay;

import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.client.renderer.GlStateManager;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.overlay.hud.OverlayGameMode;

public final class PlayerHeadCells {
   private static final void resetRenderState() {
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.enableAlpha();
      GlStateManager.enableBlend();
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
   }

   @NotNull
   public static final OverlayCell createHeadCell(@NotNull PlayerData data, @NotNull OverlayGameMode mode) {
      InGamePlayerData inGamePlayerData = data.getInGamePlayerData();
      if (inGamePlayerData != null) {
         NetworkPlayerInfo info = inGamePlayerData.getInfo();
         if (info != null) {
            NetworkPlayerInfo networkPlayerInfo = info;
            NetworkPlayerInfo headInfo = mode.getOverlayModeSettings().getTabList().isShowPlayerHeads() ? networkPlayerInfo : null;
            if (headInfo != null) {
               NetworkPlayerInfo shownInfo = headInfo;
               return new UpsideDownPlayers(shownInfo);
            }
         }
      }

      return new EmptyCell(0, 1, null);
   }

   public static final void accessResetRenderState() {
      resetRenderState();
   }
}
