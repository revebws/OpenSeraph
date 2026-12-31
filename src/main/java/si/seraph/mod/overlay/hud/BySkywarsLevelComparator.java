package si.seraph.mod.overlay.hud;

import java.util.Comparator;

import kotlin.comparisons.ComparisonsKt;

import si.seraph.mod.api.HypixelData;

public final class BySkywarsLevelComparator implements Comparator {
   @Override
   public final int compare(Object first, Object second) {
      HypixelData hypixelData = (HypixelData)second;
      Comparable secondLevel = hypixelData.getSkywarsExp();
      hypixelData = (HypixelData)first;
      Comparable otherLevel = secondLevel;
      return ComparisonsKt.compareValues(otherLevel, hypixelData.getSkywarsExp());
   }
}
