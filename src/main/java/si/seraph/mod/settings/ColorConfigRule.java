package si.seraph.mod.settings;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ColorConfigRule {
   @NotNull
   private final ComparisonOperator op;
   private final double number;
   private final int color;

   public ColorConfigRule(@NotNull ComparisonOperator op, double number, int color) {
      this.op = op;
      this.number = number;
      this.color = color;
   }

   @NotNull
   public final ComparisonOperator getOp() {
      return this.op;
   }

   public final double getNumber() {
      return this.number;
   }

   public final int getColor() {
      return this.color;
   }

   @NotNull
   public final ComparisonOperator component1() {
      return this.op;
   }

   public final double component2() {
      return this.number;
   }

   public final int component3() {
      return this.color;
   }

   @NotNull
   public final ColorConfigRule copy(@NotNull ComparisonOperator op, double number, int color) {
      return new ColorConfigRule(op, number, color);
   }

   @NotNull
   @Override
   public String toString() {
      return "ColorConfigRule(op=" + this.op + ", number=" + this.number + ", color=" + this.color + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.op.hashCode();
      hash = hash * 31 + Double.hashCode(this.number);
      return hash * 31 + Integer.hashCode(this.color);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ColorConfigRule)) {
         return false;
      } else {
         ColorConfigRule colorConfigRule = (ColorConfigRule)other;
         if (this.op != colorConfigRule.op) {
            return false;
         } else {
            return Double.compare(this.number, colorConfigRule.number) == 0 && this.color == colorConfigRule.color;
         }
      }
   }
}
