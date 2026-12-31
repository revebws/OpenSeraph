package si.seraph.mod.settings;

import java.util.List;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ColorConfig {
   private final int defaultColor;
   @NotNull
   private final List<ColorConfigRule> rules;

   public ColorConfig(int defaultColor, @NotNull List<ColorConfigRule> rules) {
      this.defaultColor = defaultColor;
      this.rules = rules;
   }

   public final int getDefaultColor() {
      return this.defaultColor;
   }

   @NotNull
   public final List<ColorConfigRule> getRules() {
      return this.rules;
   }

   public final int component1() {
      return this.defaultColor;
   }

   @NotNull
   public final List<ColorConfigRule> component2() {
      return this.rules;
   }

   @NotNull
   public final ColorConfig copy(int defaultColor, @NotNull List<ColorConfigRule> rules) {
      return new ColorConfig(defaultColor, rules);
   }

   @NotNull
   @Override
   public String toString() {
      return "ColorConfig(defaultColor=" + this.defaultColor + ", rules=" + this.rules + ')';
   }

   @Override
   public int hashCode() {
      int hash = Integer.hashCode(this.defaultColor);
      return hash * 31 + this.rules.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ColorConfig)) {
         return false;
      } else {
         ColorConfig colorConfig = (ColorConfig)other;
         return this.defaultColor == colorConfig.defaultColor && Intrinsics.areEqual(this.rules, colorConfig.rules);
      }
   }
}
