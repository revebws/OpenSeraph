package si.seraph.mod.overlay;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Duels implements GameModeData {
   @Nullable
   private final String teamPrefix;
   private static final String TO_STRING_PREFIX = "Duels(teamPrefix=";

   public Duels(@Nullable String teamPrefix) {
      this.teamPrefix = teamPrefix;
   }

   @Nullable
   public final String getTeamPrefix() {
      return this.teamPrefix;
   }

   @Nullable
   public final String component1() {
      return this.teamPrefix;
   }

   @NotNull
   public final Duels copy(@Nullable String teamPrefix) {
      return new Duels(teamPrefix);
   }

   public static Duels copyDefault(Duels duels, String teamPrefix, int mask, Object unused) {
      if ((mask & 1) != 0) {
         teamPrefix = duels.teamPrefix;
      }

      return duels.copy(teamPrefix);
   }

   @NotNull
   @Override
   public String toString() {
      return TO_STRING_PREFIX + this.teamPrefix + ')';
   }

   @Override
   public int hashCode() {
      return this.teamPrefix == null ? 0 : this.teamPrefix.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Duels)) {
         return false;
      } else {
         Duels otherDuels = (Duels)other;
         return Intrinsics.areEqual(this.teamPrefix, otherDuels.teamPrefix);
      }
   }
}
