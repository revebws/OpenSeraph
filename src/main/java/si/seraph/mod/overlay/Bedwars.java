package si.seraph.mod.overlay;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.util.BedwarsTeam;

public final class Bedwars implements GameModeData {
   @NotNull
   private final BedwarsTeam team;

   public Bedwars(@NotNull BedwarsTeam team) {
      this.team = team;
   }

   @NotNull
   public final BedwarsTeam getTeam() {
      return this.team;
   }

   @NotNull
   public final BedwarsTeam component1() {
      return this.team;
   }

   @NotNull
   public final Bedwars copy(@NotNull BedwarsTeam team) {
      return new Bedwars(team);
   }

   public static Bedwars copyDefault(Bedwars bedwars, BedwarsTeam bedwarsTeam, int mask, Object unused) {
      if ((mask & 1) != 0) {
         bedwarsTeam = bedwars.team;
      }

      return bedwars.copy(bedwarsTeam);
   }

   @NotNull
   @Override
   public String toString() {
      return "Bedwars(team=" + this.team + ')';
   }

   @Override
   public int hashCode() {
      return this.team.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Bedwars)) {
         return false;
      } else {
         Bedwars bedwars = (Bedwars)other;
         return this.team == bedwars.team;
      }
   }
}
