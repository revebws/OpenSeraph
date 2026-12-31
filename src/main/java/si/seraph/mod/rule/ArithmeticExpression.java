package si.seraph.mod.rule;

import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;

public final class ArithmeticExpression implements RuleCondition {
   @NotNull
   private final RuleCondition left;
   @NotNull
   private final RuleCondition right;
   @NotNull
   private final LogicalOperator op;

   public ArithmeticExpression(@NotNull RuleCondition left, @NotNull RuleCondition right, @NotNull LogicalOperator op) {
      this.left = left;
      this.right = right;
      this.op = op;
   }

   @NotNull
   public final RuleCondition getLeft() {
      return this.left;
   }

   @NotNull
   public final RuleCondition getRight() {
      return this.right;
   }

   @NotNull
   public final LogicalOperator getOp() {
      return this.op;
   }

   @Override
   public boolean matches(@NotNull EvaluationContext ctx) {
      boolean matches;
      switch (ArithmeticExpressionSwitchMap.ordinalMap[this.op.ordinal()]) {
         case 1:
            matches = this.left.matches(ctx) && this.right.matches(ctx);
            break;
         case 2:
            matches = this.left.matches(ctx) || this.right.matches(ctx);
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      return matches;
   }
}
