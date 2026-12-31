package si.seraph.mod.overlay.hud;

import java.util.Comparator;

import kotlin.comparisons.ComparisonsKt;

import si.seraph.mod.api.HypixelData;

public final class ByBedwarsStarsComparator implements Comparator {
   @Override
   public final int compare(Object first, Object second) {
      HypixelData hypixelData = (HypixelData)second;
      Comparable secondStars = hypixelData.getStars();
      hypixelData = (HypixelData)first;
      Comparable otherStars = secondStars;
      return ComparisonsKt.compareValues(otherStars, hypixelData.getStars());
   }
}
