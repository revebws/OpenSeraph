package si.seraph.mod.rule;

import org.jetbrains.annotations.NotNull;

public final class NumberExpression implements ConditionNode {
   private final double number;

   public NumberExpression(double number) {
      this.number = number;
   }

   public final double getNumber() {
      return this.number;
   }

   @NotNull
   @Override
   public Double evaluate(@NotNull EvaluationContext evaluationContext) {
      return this.number;
   }
}
