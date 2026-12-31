package si.seraph.mod.feature;

import java.util.Comparator;

import kotlin.Pair;
import kotlin.comparisons.ComparisonsKt;

public final class ByDistanceComparator implements Comparator {
   @Override
   public final int compare(Object first, Object second) {
      Pair pair = (Pair)first;
      double distance = ((Number)pair.component2()).doubleValue();
      Comparable firstDistance = distance;
      pair = (Pair)second;
      Comparable leftDistance = firstDistance;
      distance = ((Number)pair.component2()).doubleValue();
      return ComparisonsKt.compareValues(leftDistance, distance);
   }
}
