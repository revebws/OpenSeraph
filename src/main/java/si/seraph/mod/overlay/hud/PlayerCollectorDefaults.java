package si.seraph.mod.overlay.hud;

import net.minecraft.client.network.NetworkPlayerInfo;

import si.seraph.mod.overlay.GameModeData;

public final class PlayerCollectorDefaults {
   public static void addPlayerDefault(PlayerCollector playerCollector, NetworkPlayerInfo networkPlayerInfo, GameModeData gameModeData, int mask, Object marker) {
      PlayerCollector.addPlayerDefault(playerCollector, networkPlayerInfo, gameModeData, mask, marker);
   }
}
