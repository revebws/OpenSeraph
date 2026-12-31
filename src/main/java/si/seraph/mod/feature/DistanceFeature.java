package si.seraph.mod.feature;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;

import kotlin.collections.CollectionsKt;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;

public final class DistanceFeature {
   @NotNull
   private static final List<String> COMPASS_DIRECTIONS;

   @NotNull
   public static final String getCompassDirection(double deltaX, double deltaZ) {
      if (deltaX == 0.0 && deltaZ == 0.0) {
         return "here";
      } else {
         double bearing = (Math.toDegrees(Math.atan2(deltaX, -deltaZ)) + 360.0) % 360.0;
         return COMPASS_DIRECTIONS.get((int)((bearing + 22.5) / 45.0) % COMPASS_DIRECTIONS.size());
      }
   }

   public static final double distanceBetween(double x1, double y1, double z1, double x2, double y2, double z2) {
      double deltaX = x2 - x1;
      double deltaY = y2 - y1;
      double deltaZ = z2 - z1;
      return Math.sqrt(deltaX * deltaX + deltaY * deltaY + deltaZ * deltaZ);
   }

   @NotNull
   public static final String formatDistance(double meters) {
      if (meters < 1000.0) {
         return "" + MathKt.roundToInt(meters) + 'm';
      } else {
         StringBuilder stringBuilder = new StringBuilder();
         Locale locale = Locale.ROOT;
         String kilometerFormat = "%.1f";
         Object[] formatArgs = new Object[]{meters / 1000.0};
         return stringBuilder.append(String.format(locale, kilometerFormat, Arrays.copyOf(formatArgs, formatArgs.length))).append("km").toString();
      }
   }

   static {
      String[] directions = new String[]{"N", "NE", "E", "SE", "S", "SW", "W", "NW"};
      COMPASS_DIRECTIONS = CollectionsKt.listOf(directions);
   }
}
