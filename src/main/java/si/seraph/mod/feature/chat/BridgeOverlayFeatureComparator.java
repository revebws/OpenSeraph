package si.seraph.mod.feature.chat;

import java.util.Comparator;

import kotlin.comparisons.ComparisonsKt;
import net.minecraft.scoreboard.Score;

public final class BridgeOverlayFeatureComparator implements Comparator {
   @Override
   public final int compare(Object first, Object second) {
      Score score = (Score)first;
      Comparable scorePoints = score.getScorePoints();
      score = (Score)second;
      Comparable leftKey = scorePoints;
      return ComparisonsKt.compareValues(leftKey, score.getScorePoints());
   }
}
