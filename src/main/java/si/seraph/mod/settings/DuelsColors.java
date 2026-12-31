package si.seraph.mod.settings;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class DuelsColors implements ColorSettings {
   @NotNull
   private final ColorConfig winsColors;
   @NotNull
   private final ColorConfig winstreakColors;
   @NotNull
   private final ColorConfig killsColors;
   @NotNull
   private final ColorConfig kdrColors;
   @NotNull
   private final ColorConfig wlrColors;
   @NotNull
   private final ColorConfig pingColors;
   @NotNull
   private final ColorConfig healthColors;
   @NotNull
   private final ColorConfig nwLevelColors;

   public DuelsColors(
      @NotNull ColorConfig winsColors,
      @NotNull ColorConfig winstreakColors,
      @NotNull ColorConfig killsColors,
      @NotNull ColorConfig kdrColors,
      @NotNull ColorConfig wlrColors,
      @NotNull ColorConfig pingColors,
      @NotNull ColorConfig healthColors,
      @NotNull ColorConfig nwLevelColors
   ) {
      this.winsColors = winsColors;
      this.winstreakColors = winstreakColors;
      this.killsColors = killsColors;
      this.kdrColors = kdrColors;
      this.wlrColors = wlrColors;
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
   public final ColorConfig getKillsColors() {
      return this.killsColors;
   }

   @NotNull
   public final ColorConfig getKdrColors() {
      return this.kdrColors;
   }

   @NotNull
   public final ColorConfig getWlrColors() {
      return this.wlrColors;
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
      return this.killsColors;
   }

   @NotNull
   public final ColorConfig component4() {
      return this.kdrColors;
   }

   @NotNull
   public final ColorConfig component5() {
      return this.wlrColors;
   }

   @NotNull
   public final ColorConfig component6() {
      return this.pingColors;
   }

   @NotNull
   public final ColorConfig component7() {
      return this.healthColors;
   }

   @NotNull
   public final ColorConfig component8() {
      return this.nwLevelColors;
   }

   @NotNull
   public final DuelsColors copy(
      @NotNull ColorConfig winsColors,
      @NotNull ColorConfig winstreakColors,
      @NotNull ColorConfig killsColors,
      @NotNull ColorConfig kdrColors,
      @NotNull ColorConfig wlrColors,
      @NotNull ColorConfig pingColors,
      @NotNull ColorConfig healthColors,
      @NotNull ColorConfig nwLevelColors
   ) {
      return new DuelsColors(winsColors, winstreakColors, killsColors, kdrColors, wlrColors, pingColors, healthColors, nwLevelColors);
   }

   @NotNull
   @Override
   public String toString() {
      return "DuelsColors(winsColors="
         + this.winsColors
         + ", winstreakColors="
         + this.winstreakColors
         + ", killsColors="
         + this.killsColors
         + ", kdrColors="
         + this.kdrColors
         + ", wlrColors="
         + this.wlrColors
         + ", pingColors="
         + this.pingColors
         + ", healthColors="
         + this.healthColors
         + ", nwLevelColors="
         + this.nwLevelColors
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.winsColors.hashCode();
      hash = hash * 31 + this.winstreakColors.hashCode();
      hash = hash * 31 + this.killsColors.hashCode();
      hash = hash * 31 + this.kdrColors.hashCode();
      hash = hash * 31 + this.wlrColors.hashCode();
      hash = hash * 31 + this.pingColors.hashCode();
      hash = hash * 31 + this.healthColors.hashCode();
      return hash * 31 + this.nwLevelColors.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof DuelsColors)) {
         return false;
      } else {
         DuelsColors duelsColors = (DuelsColors)other;
         if (!Intrinsics.areEqual(this.winsColors, duelsColors.winsColors)) {
            return false;
         } else if (!Intrinsics.areEqual(this.winstreakColors, duelsColors.winstreakColors)) {
            return false;
         } else if (!Intrinsics.areEqual(this.killsColors, duelsColors.killsColors)) {
            return false;
         } else if (!Intrinsics.areEqual(this.kdrColors, duelsColors.kdrColors)) {
            return false;
         } else if (!Intrinsics.areEqual(this.wlrColors, duelsColors.wlrColors)) {
            return false;
         } else if (!Intrinsics.areEqual(this.pingColors, duelsColors.pingColors)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.healthColors, duelsColors.healthColors) && Intrinsics.areEqual(this.nwLevelColors, duelsColors.nwLevelColors);
         }
      }
   }
}
