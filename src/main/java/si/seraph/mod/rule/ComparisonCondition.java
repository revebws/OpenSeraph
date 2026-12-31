package si.seraph.mod.rule;

import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;

public final class ComparisonCondition implements RuleCondition {
   @NotNull
   private final ConditionNode left;
   @NotNull
   private final ConditionNode right;
   @NotNull
   private final ComparisonType op;

   public ComparisonCondition(@NotNull ConditionNode left, @NotNull ConditionNode right, @NotNull ComparisonType op) {
      this.left = left;
      this.right = right;
      this.op = op;
   }

   @NotNull
   public final ConditionNode getLeft() {
      return this.left;
   }

   @NotNull
   public final ConditionNode getRight() {
      return this.right;
   }

   @NotNull
   public final ComparisonType getOp() {
      return this.op;
   }

   @Override
   public boolean matches(@NotNull EvaluationContext ctx) {
      Double boxedValue = this.left.evaluate(ctx);
      if (boxedValue != null) {
         double leftValue = boxedValue;
         boxedValue = this.right.evaluate(ctx);
         if (boxedValue != null) {
            double rightValue = boxedValue;
            boolean matches;
            switch (ComparisonConditionSwitchMap.ordinalMap[this.op.ordinal()]) {
               case 1:
                  matches = leftValue == rightValue;
                  break;
               case 2:
                  matches = leftValue != rightValue;
                  break;
               case 3:
                  matches = leftValue < rightValue;
                  break;
               case 4:
                  matches = leftValue <= rightValue;
                  break;
               case 5:
                  matches = leftValue > rightValue;
                  break;
               case 6:
                  matches = leftValue >= rightValue;
                  break;
               default:
                  throw new NoWhenBranchMatchedException();
            }

            return matches;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }
}
