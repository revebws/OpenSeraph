package si.seraph.mod.overlay.hud;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.util.BedwarsTeam;

final class CachedTeam {
   @Nullable
   private final BedwarsTeam bedwars;
   @Nullable
   private final String colorPrefix;
   @NotNull
   private final String colorSuffix;

   public CachedTeam(@Nullable BedwarsTeam bedwars, @Nullable String colorPrefix, @NotNull String colorSuffix) {
      this.bedwars = bedwars;
      this.colorPrefix = colorPrefix;
      this.colorSuffix = colorSuffix;
   }

   @Nullable
   public final BedwarsTeam getBedwars() {
      return this.bedwars;
   }

   @Nullable
   public final String getColorPrefix() {
      return this.colorPrefix;
   }

   @NotNull
   public final String getColorSuffix() {
      return this.colorSuffix;
   }

   @Nullable
   public final BedwarsTeam component1() {
      return this.bedwars;
   }

   @Nullable
   public final String component2() {
      return this.colorPrefix;
   }

   @NotNull
   public final String component3() {
      return this.colorSuffix;
   }

   @NotNull
   public final CachedTeam copy(@Nullable BedwarsTeam bedwarsTeam, @Nullable String colorPrefix, @NotNull String colorSuffix) {
      return new CachedTeam(bedwarsTeam, colorPrefix, colorSuffix);
   }

   public static CachedTeam copyDefault(CachedTeam cachedTeam, BedwarsTeam bedwarsTeam, String colorPrefix, String colorSuffix, int mask, Object unused) {
      if ((mask & 1) != 0) {
         bedwarsTeam = cachedTeam.bedwars;
      }

      if ((mask & 2) != 0) {
         colorPrefix = cachedTeam.colorPrefix;
      }

      if ((mask & 4) != 0) {
         colorSuffix = cachedTeam.colorSuffix;
      }

      return cachedTeam.copy(bedwarsTeam, colorPrefix, colorSuffix);
   }

   @NotNull
   @Override
   public String toString() {
      return "CachedTeam(bedwars=" + this.bedwars + ", colorPrefix=" + this.colorPrefix + ", colorSuffix=" + this.colorSuffix + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.bedwars == null ? 0 : this.bedwars.hashCode();
      hash = hash * 31 + (this.colorPrefix == null ? 0 : this.colorPrefix.hashCode());
      return hash * 31 + this.colorSuffix.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof CachedTeam)) {
         return false;
      } else {
         CachedTeam cachedTeam = (CachedTeam)other;
         if (this.bedwars != cachedTeam.bedwars) {
            return false;
         } else {
            return Intrinsics.areEqual(this.colorPrefix, cachedTeam.colorPrefix) && Intrinsics.areEqual(this.colorSuffix, cachedTeam.colorSuffix);
         }
      }
   }
}
