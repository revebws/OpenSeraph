package si.seraph.mod.overlay.hud;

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

public final class SidebarUtil {

   @NotNull
   public static final List<String> getSidebarLines() {
      WorldClient worldClient = ChatUtil.getMinecraft().theWorld;
      if (worldClient != null) {
         Scoreboard worldScoreboard = worldClient.getScoreboard();
         if (worldScoreboard != null) {
            Scoreboard scoreboard = worldScoreboard;
            ScoreObjective objectiveInDisplaySlot = scoreboard.getObjectiveInDisplaySlot(1);
            if (objectiveInDisplaySlot == null) {
               return CollectionsKt.emptyList();
            }

            ScoreObjective scoreObjective = objectiveInDisplaySlot;
            Collection sortedScores = scoreboard.getSortedScores(scoreObjective);
            Iterable iterable = sortedScores;
            ArrayList lines = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));

            for (Object entry : iterable) {
               Score score = (Score)entry;
               ScorePlayerTeam scorePlayerTeam = scoreboard.getPlayersTeam(score.getPlayerName());
               String formattedLine = ScorePlayerTeam.formatPlayerName(scorePlayerTeam, score.getPlayerName());
               CharSequence strippedLine = ChatUtil.stripFormatting(formattedLine);
               StringBuilder stringBuilder = new StringBuilder();
               int i = 0;

               for (int j = strippedLine.length(); i < j; i++) {
                  char character = strippedLine.charAt(i);
                  if (ChatUtil.getMinecraft().fontRendererObj.getCharWidth(character) != 0) {
                     stringBuilder.append(character);
                  }
               }

               String visibleLine = stringBuilder.toString();
               lines.add(visibleLine);
            }

            return lines;
         }
      }

      return CollectionsKt.emptyList();
   }
}
