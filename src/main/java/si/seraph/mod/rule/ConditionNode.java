package si.seraph.mod.rule;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface ConditionNode {
   @Nullable
   Double evaluate(@NotNull EvaluationContext context);
}
