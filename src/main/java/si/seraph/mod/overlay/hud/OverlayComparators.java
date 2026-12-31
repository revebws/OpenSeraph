package si.seraph.mod.overlay.hud;

import java.util.Comparator;

import kotlin.comparisons.ComparisonsKt;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.overlay.PlayerData;
import si.seraph.mod.overlay.PlayerDataExtensions;

public final class OverlayComparators {
   @NotNull
   public static final OverlayComparators INSTANCE = new OverlayComparators();
   @NotNull
   private static final Comparator<PlayerData> comparator;
   @NotNull
   private static final Comparator<PlayerData> skywarsComparator;

   private OverlayComparators() {
   }

   @NotNull
   public final Comparator<PlayerData> getComparator() {
      return comparator;
   }

   @NotNull
   public final Comparator<PlayerData> getSkywarsComparator() {
      return skywarsComparator;
   }

   static {
      boolean unusedFlag = false;
      Comparator comparatorx = ComparisonsKt.nullsLast(ComparisonsKt.naturalOrder());
      comparator = ComparisonsKt.then(new ByBedwarsTeamComparator(comparatorx), PlayerDataExtensions.createStatsComparator(new ByBedwarsStarsComparator()));
      comparatorx = ComparisonsKt.nullsLast(ComparisonsKt.naturalOrder());
      skywarsComparator = ComparisonsKt.then(new BySkywarsTeamComparator(comparatorx), PlayerDataExtensions.createStatsComparator(new BySkywarsLevelComparator()));
   }
}
