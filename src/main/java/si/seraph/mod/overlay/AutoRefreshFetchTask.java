package si.seraph.mod.overlay;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

final class AutoRefreshFetchTask implements Function0<Unit> {
   final OverlayManager overlayManager;
   final String playerKey;
   final String playerName;
   final InGamePlayerData inGamePlayerData;
   final long sessionGeneration;
   final long fetchId;
   final int attempt;

   AutoRefreshFetchTask(OverlayManager overlayManager, String playerKey, String playerName, InGamePlayerData inGamePlayerData, long sessionGeneration, long fetchId, int attempt) {
      this.overlayManager = overlayManager;
      this.playerKey = playerKey;
      this.playerName = playerName;
      this.inGamePlayerData = inGamePlayerData;
      this.sessionGeneration = sessionGeneration;
      this.fetchId = fetchId;
      this.attempt = attempt;
   }

   public final Unit invoke() {
      OverlayManager.accessFetchPlayer(this.overlayManager, this.playerKey, this.playerName, this.inGamePlayerData, this.sessionGeneration, this.fetchId, this.attempt + 1);
      return Unit.INSTANCE;
   }
}
