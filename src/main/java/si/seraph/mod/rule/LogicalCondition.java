package si.seraph.mod.rule;

import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class LogicalCondition implements ConditionNode {
   @NotNull
   private final ConditionNode left;
   @NotNull
   private final ConditionNode right;
   @NotNull
   private final ArithmeticOperator op;

   public LogicalCondition(@NotNull ConditionNode left, @NotNull ConditionNode right, @NotNull ArithmeticOperator op) {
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
   public final ArithmeticOperator getOp() {
      return this.op;
   }

   @Nullable
   @Override
   public Double evaluate(@NotNull EvaluationContext ctx) {
      Double boxedValue = this.left.evaluate(ctx);
      if (boxedValue != null) {
         double leftValue = boxedValue;
         boxedValue = this.right.evaluate(ctx);
         if (boxedValue != null) {
            double rightValue = boxedValue;
            switch (LogicalConditionSwitchMap.ordinalMap[this.op.ordinal()]) {
               case 1:
                  boxedValue = leftValue + rightValue;
                  break;
               case 2:
                  boxedValue = leftValue - rightValue;
                  break;
               case 3:
                  boxedValue = leftValue * rightValue;
                  break;
               case 4:
                  boxedValue = leftValue / rightValue;
                  break;
               default:
                  throw new NoWhenBranchMatchedException();
            }

            return boxedValue;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }
}
