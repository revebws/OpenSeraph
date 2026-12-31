package si.seraph.mod.overlay;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Skywars implements GameModeData {
   @Nullable
   private final String teamPrefix;
   private static final String TO_STRING_PREFIX = "Skywars(teamPrefix=";

   public Skywars(@Nullable String teamPrefix) {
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
   public final Skywars copy(@Nullable String teamPrefix) {
      return new Skywars(teamPrefix);
   }

   public static Skywars copyDefault(Skywars skywars, String teamPrefix, int mask, Object unused) {
      if ((mask & 1) != 0) {
         teamPrefix = skywars.teamPrefix;
      }

      return skywars.copy(teamPrefix);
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
      } else if (!(other instanceof Skywars)) {
         return false;
      } else {
         Skywars skywars = (Skywars)other;
         return Intrinsics.areEqual(this.teamPrefix, skywars.teamPrefix);
      }
   }
}
