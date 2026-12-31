package si.seraph.mod.overlay.hud;

import java.util.Comparator;

import si.seraph.mod.overlay.GameModeData;
import si.seraph.mod.overlay.InGamePlayerData;
import si.seraph.mod.overlay.PlayerData;
import si.seraph.mod.overlay.Skywars;

public final class BySkywarsTeamComparator implements Comparator {
   final Comparator comparator;

   public BySkywarsTeamComparator(Comparator comparator) {
      this.comparator = comparator;
   }

   @Override
   public final int compare(Object first, Object second) {
      PlayerData playerData = (PlayerData)first;
      Comparator comparatorx = this.comparator;
      InGamePlayerData inGamePlayerData = playerData.getInGamePlayerData();
      GameModeData gameModeData = inGamePlayerData != null ? inGamePlayerData.getMode() : null;
      if (!(gameModeData instanceof Skywars)) {
         gameModeData = null;
      }

      String teamPrefix = (Skywars)((GameModeData)((Skywars)gameModeData)) != null
         ? ((Skywars)((Skywars)gameModeData)).getTeamPrefix()
         : null;
      playerData = (PlayerData)second;
      String firstPrefix = teamPrefix;
      inGamePlayerData = playerData.getInGamePlayerData();
      GameModeData mode = inGamePlayerData != null ? inGamePlayerData.getMode() : null;
      if (!(mode instanceof Skywars)) {
         mode = null;
      }

      String secondPrefix = (Skywars)((GameModeData)((Skywars)mode)) != null
         ? ((Skywars)((Skywars)mode)).getTeamPrefix()
         : null;
      return comparatorx.compare(firstPrefix, secondPrefix);
   }
}
