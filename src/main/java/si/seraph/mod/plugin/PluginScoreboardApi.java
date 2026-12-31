package si.seraph.mod.plugin;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import kotlin.collections.CollectionsKt;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.KotlinDefaults;

public final class PluginScoreboardApi {
   private static final String TEAM_LINE_PREFIX = "team_";

   @NotNull
   public final String getTitle() {
      WorldClient theWorld = ChatUtil.getMinecraft().theWorld;
      if (theWorld == null) {
         return "";
      } else {
         WorldClient worldClient = theWorld;
         Scoreboard worldScoreboard = worldClient.getScoreboard();
         if (worldScoreboard == null) {
            return "";
         } else {
            Scoreboard scoreboard = worldScoreboard;
            ScoreObjective objectiveInDisplaySlot = scoreboard.getObjectiveInDisplaySlot(1);
            if (objectiveInDisplaySlot == null) {
               return "";
            } else {
               ScoreObjective scoreObjective = objectiveInDisplaySlot;
               String displayName = scoreObjective.getDisplayName();
               if (displayName == null) {
                  displayName = "";
               }

               return displayName;
            }
         }
      }
   }

   @NotNull
   public final List<String> getLines() {
      WorldClient theWorld = ChatUtil.getMinecraft().theWorld;
      if (theWorld == null) {
         return CollectionsKt.emptyList();
      } else {
         WorldClient worldClient = theWorld;
         Scoreboard worldScoreboard = worldClient.getScoreboard();
         if (worldScoreboard == null) {
            return CollectionsKt.emptyList();
         } else {
            Scoreboard scoreboard = worldScoreboard;
            ScoreObjective objectiveInDisplaySlot = scoreboard.getObjectiveInDisplaySlot(1);
            if (objectiveInDisplaySlot == null) {
               return CollectionsKt.emptyList();
            } else {
               ScoreObjective scoreObjective = objectiveInDisplaySlot;
               Collection sortedScores = scoreboard.getSortedScores(scoreObjective);
               if (sortedScores == null) {
                  return CollectionsKt.emptyList();
               } else {
                  Collection scores = sortedScores;
                  List lines = new ArrayList();

                  for (Score score : (Iterable<Score>)scores) {
                     ScorePlayerTeam scorePlayerTeam = scoreboard.getPlayersTeam(score.getPlayerName());
                     String playerName = scorePlayerTeam != null ? ScorePlayerTeam.formatPlayerName(scorePlayerTeam, score.getPlayerName()) : score.getPlayerName();
                     if (!KotlinDefaults.startsWith(playerName, TEAM_LINE_PREFIX, false, 2, null)) {
                        lines.add(playerName);
                     }
                  }

                  return CollectionsKt.reversed(lines);
               }
            }
         }
      }
   }
}
