package si.seraph.mod.overlay;

import net.minecraft.client.network.NetworkPlayerInfo;

import si.seraph.mod.overlay.hud.PlayerCollector;

public final class OverlayPlayerCollector implements PlayerCollector {
   final OverlayManager overlayManager;

   OverlayPlayerCollector(OverlayManager overlayManager) {
      this.overlayManager = overlayManager;
   }

   @Override
   public void addPlayer(String name, NetworkPlayerInfo info, GameModeData gameModeData) {
      this.overlayManager.addPlayer(name, new InGamePlayerData(info, this.overlayManager.getSession(), gameModeData));
   }

   @Override
   public void addPlayer(NetworkPlayerInfo info, GameModeData gameModeData) {
      this.addPlayer(info.getGameProfile().getName(), info, gameModeData);
   }
}
