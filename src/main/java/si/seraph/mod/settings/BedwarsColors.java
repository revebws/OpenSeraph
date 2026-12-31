package si.seraph.mod.settings;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BedwarsColors implements ColorSettings {
   @NotNull
   private final ColorConfig winsColors;
   @NotNull
   private final ColorConfig winstreakColors;
   @NotNull
   private final ColorConfig bblrColors;
   @NotNull
   private final ColorConfig wlrColors;
   @NotNull
   private final ColorConfig bedsColors;
   @NotNull
   private final ColorConfig finalsColors;
   @NotNull
   private final ColorConfig kdrColors;
   @NotNull
   private final ColorConfig fkdrColors;
   @NotNull
   private final ColorConfig pingColors;
   @NotNull
   private final ColorConfig healthColors;
   @NotNull
   private final ColorConfig nwLevelColors;

   public BedwarsColors(
      @NotNull ColorConfig winsColors,
      @NotNull ColorConfig winstreakColors,
      @NotNull ColorConfig bblrColors,
      @NotNull ColorConfig wlrColors,
      @NotNull ColorConfig bedsColors,
      @NotNull ColorConfig finalsColors,
      @NotNull ColorConfig kdrColors,
      @NotNull ColorConfig fkdrColors,
      @NotNull ColorConfig pingColors,
      @NotNull ColorConfig healthColors,
      @NotNull ColorConfig nwLevelColors
   ) {
      this.winsColors = winsColors;
      this.winstreakColors = winstreakColors;
      this.bblrColors = bblrColors;
      this.wlrColors = wlrColors;
      this.bedsColors = bedsColors;
      this.finalsColors = finalsColors;
      this.kdrColors = kdrColors;
      this.fkdrColors = fkdrColors;
      this.pingColors = pingColors;
      this.healthColors = healthColors;
      this.nwLevelColors = nwLevelColors;
   }

   @NotNull
   public final ColorConfig getWinsColors() {
      return this.winsColors;
   }

   @NotNull
   public final ColorConfig getWinstreakColors() {
      return this.winstreakColors;
   }

   @NotNull
   public final ColorConfig getBblrColors() {
      return this.bblrColors;
   }

   @NotNull
   public final ColorConfig getWlrColors() {
      return this.wlrColors;
   }

   @NotNull
   public final ColorConfig getBedsColors() {
      return this.bedsColors;
   }

   @NotNull
   public final ColorConfig getFinalsColors() {
      return this.finalsColors;
   }

   @NotNull
   public final ColorConfig getKdrColors() {
      return this.kdrColors;
   }

   @NotNull
   public final ColorConfig getFkdrColors() {
      return this.fkdrColors;
   }

   @NotNull
   @Override
   public ColorConfig getPingColors() {
      return this.pingColors;
   }

   @NotNull
   @Override
   public ColorConfig getHealthColors() {
      return this.healthColors;
   }

   @NotNull
   @Override
   public ColorConfig getNwLevelColors() {
      return this.nwLevelColors;
   }

   @NotNull
   public final ColorConfig component1() {
      return this.winsColors;
   }

   @NotNull
   public final ColorConfig component2() {
      return this.winstreakColors;
   }

   @NotNull
   public final ColorConfig component3() {
      return this.bblrColors;
   }

   @NotNull
   public final ColorConfig component4() {
      return this.wlrColors;
   }

   @NotNull
   public final ColorConfig component5() {
      return this.bedsColors;
   }

   @NotNull
   public final ColorConfig component6() {
      return this.finalsColors;
   }

   @NotNull
   public final ColorConfig component7() {
      return this.kdrColors;
   }

   @NotNull
   public final ColorConfig component8() {
      return this.fkdrColors;
   }

   @NotNull
   public final ColorConfig component9() {
      return this.pingColors;
   }

   @NotNull
   public final ColorConfig component10() {
      return this.healthColors;
   }

   @NotNull
   public final ColorConfig component11() {
      return this.nwLevelColors;
   }

   @NotNull
   public final BedwarsColors copy(
      @NotNull ColorConfig winsColors,
      @NotNull ColorConfig winstreakColors,
      @NotNull ColorConfig bblrColors,
      @NotNull ColorConfig wlrColors,
      @NotNull ColorConfig bedsColors,
      @NotNull ColorConfig finalsColors,
      @NotNull ColorConfig kdrColors,
      @NotNull ColorConfig fkdrColors,
      @NotNull ColorConfig pingColors,
      @NotNull ColorConfig healthColors,
      @NotNull ColorConfig nwLevelColors
   ) {
      return new BedwarsColors(
         winsColors, winstreakColors, bblrColors, wlrColors, bedsColors, finalsColors, kdrColors, fkdrColors, pingColors, healthColors, nwLevelColors
      );
   }

   @NotNull
   @Override
   public String toString() {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("BedwarsColors(winsColors=")
         .append(this.winsColors)
         .append(", winstreakColors=")
         .append(this.winstreakColors)
         .append(", bblrColors=")
         .append(this.bblrColors)
         .append(", wlrColors=")
         .append(this.wlrColors)
         .append(", bedsColors=")
         .append(this.bedsColors)
         .append(", finalsColors=")
         .append(this.finalsColors)
         .append(", kdrColors=")
         .append(this.kdrColors)
         .append(", fkdrColors=")
         .append(this.fkdrColors)
         .append(", pingColors=")
         .append(this.pingColors)
         .append(", healthColors=")
         .append(this.healthColors)
         .append(", nwLevelColors=")
         .append(this.nwLevelColors)
         .append(')');
      return stringBuilder.toString();
   }

   @Override
   public int hashCode() {
      int hash = this.winsColors.hashCode();
      hash = hash * 31 + this.winstreakColors.hashCode();
      hash = hash * 31 + this.bblrColors.hashCode();
      hash = hash * 31 + this.wlrColors.hashCode();
      hash = hash * 31 + this.bedsColors.hashCode();
      hash = hash * 31 + this.finalsColors.hashCode();
      hash = hash * 31 + this.kdrColors.hashCode();
      hash = hash * 31 + this.fkdrColors.hashCode();
      hash = hash * 31 + this.pingColors.hashCode();
      hash = hash * 31 + this.healthColors.hashCode();
      return hash * 31 + this.nwLevelColors.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof BedwarsColors)) {
         return false;
      } else {
         BedwarsColors bedwarsColors = (BedwarsColors)other;
         if (!Intrinsics.areEqual(this.winsColors, bedwarsColors.winsColors)) {
            return false;
         } else if (!Intrinsics.areEqual(this.winstreakColors, bedwarsColors.winstreakColors)) {
            return false;
         } else if (!Intrinsics.areEqual(this.bblrColors, bedwarsColors.bblrColors)) {
            return false;
         } else if (!Intrinsics.areEqual(this.wlrColors, bedwarsColors.wlrColors)) {
            return false;
         } else if (!Intrinsics.areEqual(this.bedsColors, bedwarsColors.bedsColors)) {
            return false;
         } else if (!Intrinsics.areEqual(this.finalsColors, bedwarsColors.finalsColors)) {
            return false;
         } else if (!Intrinsics.areEqual(this.kdrColors, bedwarsColors.kdrColors)) {
            return false;
         } else if (!Intrinsics.areEqual(this.fkdrColors, bedwarsColors.fkdrColors)) {
            return false;
         } else if (!Intrinsics.areEqual(this.pingColors, bedwarsColors.pingColors)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.healthColors, bedwarsColors.healthColors) && Intrinsics.areEqual(this.nwLevelColors, bedwarsColors.nwLevelColors);
         }
      }
   }
}
