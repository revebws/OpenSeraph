package si.seraph.mod.rule;

import org.jetbrains.annotations.NotNull;

public interface RuleCondition {
   boolean matches(@NotNull EvaluationContext context);
}
