package si.seraph.mod.overlay;

import java.util.TimerTask;

import si.seraph.mod.Seraph;
import si.seraph.mod.util.ChatUtil;

public final class AutoRefreshTask extends TimerTask {
   final OverlayManager overlayManager;
   final long sessionGeneration;
   final String playerKey;
   final PlayerData playerData;
   final String playerName;
   final InGamePlayerData inGamePlayerData;
   final int attempt;

   public AutoRefreshTask(OverlayManager overlayManager, long sessionGeneration, String playerKey, PlayerData playerData, String playerName, InGamePlayerData inGamePlayerData, int attempt) {
      this.overlayManager = overlayManager;
      this.sessionGeneration = sessionGeneration;
      this.playerKey = playerKey;
      this.playerData = playerData;
      this.playerName = playerName;
      this.inGamePlayerData = inGamePlayerData;
      this.attempt = attempt;
   }

   @Override
   public void run() {
      if (OverlayManager.accessSessionGeneration(this.overlayManager).get() == this.sessionGeneration && this.overlayManager.getTrackedPlayers().get(this.playerKey) == this.playerData
         )
       {
         long fetchId = OverlayManager.accessFetchCounter(this.overlayManager).incrementAndGet();
         OverlayManager.accessLatestFetchIds(this.overlayManager).put(this.playerKey, fetchId);
         ChatUtil.supplyAsync(
            Seraph.INSTANCE, new AutoRefreshFetchTask(this.overlayManager, this.playerKey, this.playerName, this.inGamePlayerData, this.sessionGeneration, fetchId, this.attempt)
         );
      }
   }
}
