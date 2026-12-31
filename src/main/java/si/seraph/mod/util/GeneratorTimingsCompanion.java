package si.seraph.mod.util;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class GeneratorTimingsCompanion {
   private GeneratorTimingsCompanion() {
   }

   private final long secondsToMillis(int seconds) {
      return seconds * 1000L;
   }

   private final long minutesToMillis(int minutes) {
      return minutes * 1000L * 60L;
   }

   private final long secondsToMillis(double seconds) {
      return (long)(seconds * 1000L);
   }

   private final long minutesToMillis(double minutes) {
      return (long)(minutes * 1000L * 60L);
   }

   @Nullable
   public final GeneratorTimings forMode(@NotNull String mode) {
      GeneratorTimings generatorTimings;
      if (KotlinDefaults.startsWith(mode, "BEDWARS_EIGHT_", false, 2, null)) {
         byte eightsTierMinutes = 6;
         generatorTimings = new GeneratorTimings(eightsTierMinutes * 1000L * 60L, GeneratorTimings.getDiamondIntervals(), GeneratorTimings.getEightTeamEmeraldIntervals(), 0L, 0L, 24, null);
      } else if (KotlinDefaults.startsWith(mode, "BEDWARS_FOUR_", false, 2, null)) {
         byte foursTierMinutes = 6;
         generatorTimings = new GeneratorTimings(foursTierMinutes * 1000L * 60L, GeneratorTimings.getDiamondIntervals(), GeneratorTimings.getFourTeamEmeraldIntervals(), 0L, 0L, 24, null);
      } else {
         generatorTimings = null;
      }

      return generatorTimings;
   }

   public GeneratorTimingsCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
