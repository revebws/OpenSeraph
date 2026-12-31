package si.seraph.mod.overlay.hud;

import net.minecraft.client.network.NetworkPlayerInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.overlay.GameModeData;

public interface PlayerCollector {
   void addPlayer(@NotNull String name, @NotNull NetworkPlayerInfo info, @Nullable GameModeData gameData);

   void addPlayer(@NotNull NetworkPlayerInfo info, @Nullable GameModeData gameData);

   static void addPlayerDefault(PlayerCollector playerCollector, NetworkPlayerInfo networkPlayerInfo, GameModeData gameModeData, int mask, Object marker) {
      if (marker != null) {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target");
      } else {
         if ((mask & 2) != 0) {
            gameModeData = null;
         }

         playerCollector.addPlayer(networkPlayerInfo, gameModeData);
      }
   }
}
