package si.seraph.mod.util;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ColourRule {
   private final int requirement;
   @NotNull
   private final String hexColour;
   @NotNull
   private final String tailwindClass;
   @NotNull
   private final String op;
   @NotNull
   private final String minecraftColour;

   public ColourRule(int requirement, @NotNull String hexColour, @NotNull String tailwindClass, @NotNull String op, @NotNull String minecraftColour) {
      this.requirement = requirement;
      this.hexColour = hexColour;
      this.tailwindClass = tailwindClass;
      this.op = op;
      this.minecraftColour = minecraftColour;
   }

   public final int getRequirement() {
      return this.requirement;
   }

   @NotNull
   public final String getHexColour() {
      return this.hexColour;
   }

   @NotNull
   public final String getTailwindClass() {
      return this.tailwindClass;
   }

   @NotNull
   public final String getOp() {
      return this.op;
   }

   @NotNull
   public final String getMinecraftColour() {
      return this.minecraftColour;
   }

   public final int component1() {
      return this.requirement;
   }

   @NotNull
   public final String component2() {
      return this.hexColour;
   }

   @NotNull
   public final String component3() {
      return this.tailwindClass;
   }

   @NotNull
   public final String component4() {
      return this.op;
   }

   @NotNull
   public final String component5() {
      return this.minecraftColour;
   }

   @NotNull
   public final ColourRule copy(int requirement, @NotNull String hexColour, @NotNull String tailwindClass, @NotNull String op, @NotNull String minecraftColour) {
      return new ColourRule(requirement, hexColour, tailwindClass, op, minecraftColour);
   }

   @NotNull
   @Override
   public String toString() {
      return "ColourRule(requirement="
         + this.requirement
         + ", hexColour="
         + this.hexColour
         + ", tailwindClass="
         + this.tailwindClass
         + ", op="
         + this.op
         + ", minecraftColour="
         + this.minecraftColour
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = Integer.hashCode(this.requirement);
      hash = hash * 31 + this.hexColour.hashCode();
      hash = hash * 31 + this.tailwindClass.hashCode();
      hash = hash * 31 + this.op.hashCode();
      return hash * 31 + this.minecraftColour.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ColourRule)) {
         return false;
      } else {
         ColourRule colourRule = (ColourRule)other;
         if (this.requirement != colourRule.requirement) {
            return false;
         } else if (!Intrinsics.areEqual(this.hexColour, colourRule.hexColour)) {
            return false;
         } else if (!Intrinsics.areEqual(this.tailwindClass, colourRule.tailwindClass)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.op, colourRule.op) && Intrinsics.areEqual(this.minecraftColour, colourRule.minecraftColour);
         }
      }
   }
}
