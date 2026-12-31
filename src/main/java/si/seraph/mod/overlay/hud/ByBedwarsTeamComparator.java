package si.seraph.mod.overlay.hud;

import java.util.Comparator;

import si.seraph.mod.overlay.Bedwars;
import si.seraph.mod.overlay.GameModeData;
import si.seraph.mod.overlay.InGamePlayerData;
import si.seraph.mod.overlay.PlayerData;
import si.seraph.mod.util.BedwarsTeam;

public final class ByBedwarsTeamComparator implements Comparator {
   final Comparator comparator;

   public ByBedwarsTeamComparator(Comparator comparator) {
      this.comparator = comparator;
   }

   @Override
   public final int compare(Object first, Object second) {
      PlayerData playerData = (PlayerData)first;
      Comparator comparatorx = this.comparator;
      InGamePlayerData inGamePlayerData = playerData.getInGamePlayerData();
      GameModeData gameModeData = inGamePlayerData == null ? null : inGamePlayerData.getMode();

      GameModeData firstBedwarsData = gameModeData instanceof Bedwars ? gameModeData : null;

      Integer firstTeamOrder;
      label48: {
         Bedwars bedwars = (Bedwars)((Bedwars)firstBedwarsData);
         if ((Bedwars)((Bedwars)firstBedwarsData) != null) {
            BedwarsTeam bedwarsTeam = bedwars.getTeam();
            if (bedwarsTeam != null) {
               firstTeamOrder = bedwarsTeam.ordinal();
               break label48;
            }
         }

         firstTeamOrder = null;
      }

      playerData = (PlayerData)second;
      inGamePlayerData = playerData.getInGamePlayerData();
      GameModeData mode = inGamePlayerData == null ? null : inGamePlayerData.getMode();

      GameModeData secondBedwarsData = mode instanceof Bedwars ? mode : null;

      Bedwars secondBedwars = (Bedwars)((Bedwars)secondBedwarsData);
      if ((Bedwars)((Bedwars)secondBedwarsData) != null) {
         BedwarsTeam team = secondBedwars.getTeam();
         if (team != null) {
            Integer secondTeamOrder = team.ordinal();
            return comparatorx.compare(firstTeamOrder, secondTeamOrder);
         }
      }

      Object missingOrder = null;
      return comparatorx.compare(firstTeamOrder, (Integer)missingOrder);
   }
}
