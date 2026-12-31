package si.seraph.mod.overlay;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ColumnSplitter {
   private static final int ceilDiv(int dividend, int divisor) {
      return (dividend + divisor - 1) / divisor;
   }

   @Nullable
   public static final Object getTeamKey(@NotNull PlayerData receiver) {
      InGamePlayerData inGamePlayerData = receiver.getInGamePlayerData();
      GameModeData gameModeData = inGamePlayerData != null ? inGamePlayerData.getMode() : null;
      Object teamKey;
      if (gameModeData instanceof Bedwars) {
         teamKey = ((Bedwars)gameModeData).getTeam();
      } else if (gameModeData instanceof Skywars) {
         teamKey = ((Skywars)gameModeData).getTeamPrefix();
      } else if (gameModeData instanceof Duels) {
         teamKey = ((Duels)gameModeData).getTeamPrefix();
      } else {
         if (gameModeData != null) {
            throw new NoWhenBranchMatchedException();
         }

         teamKey = null;
      }

      return teamKey;
   }

   @Nullable
   public static final List<List<Integer>> groupByTwoTeams(@NotNull List<PlayerData> receiver) {
      LinkedHashMap teamGroups = new LinkedHashMap();
      List teamless = new ArrayList();
      Iterable iterable = receiver;
      int nextIndex = 0;

      for (Object entry : iterable) {
         int index = nextIndex++;
         if (index < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         PlayerData playerData = (PlayerData)entry;
         Object key = getTeamKey(playerData);
         if (key == null) {
            teamless.add(index);
         } else {
            Map groups = teamGroups;
            Object existing = groups.get(key);
            Object group;
            if (existing == null) {
               List newGroup = new ArrayList();
               groups.put(key, newGroup);
               group = newGroup;
            } else {
               group = existing;
            }

            ((List)group).add(index);
         }
      }

      if (teamGroups.size() != 2) {
         return null;
      } else {
         Collection teamColumns = CollectionsKt.toList(teamGroups.values());
         boolean hasTeamless = !teamless.isEmpty();
         return CollectionsKt.plus(teamColumns, (Iterable)CollectionsKt.listOfNotNull(hasTeamless ? (Object)teamless : null));
      }
   }

   @NotNull
   public static final List<List<Integer>> splitIntoColumns(@NotNull List<PlayerData> players, int maxRows, int maxColumns) {
      int rowLimit = RangesKt.coerceAtLeast(maxRows, 1);
      if (players.size() > rowLimit) {
         List teams = groupByTwoTeams(players);
         if (teams != null && (maxColumns <= 0 || maxColumns >= teams.size())) {
            int columnsPerTeam = maxColumns > 0 ? maxColumns / teams.size() : 0;
            Iterable iterable = teams;
            ArrayList columns = new ArrayList();

            for (Object teamEntry : iterable) {
               List teamIndices = (List)teamEntry;
               Iterable teamChunks = CollectionsKt.chunked(teamIndices, columnsPerTeam > 0 ? Math.max(rowLimit, ceilDiv(teamIndices.size(), columnsPerTeam)) : rowLimit);
               CollectionsKt.addAll(columns, teamChunks);
            }

            return columns;
         }
      }

      int minRows = maxColumns > 0 ? ceilDiv(players.size(), maxColumns) : 0;
      return CollectionsKt.chunked(CollectionsKt.getIndices(players), Math.max(rowLimit, Math.max(minRows, 1)));
   }
}
