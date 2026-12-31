package si.seraph.mod.rule;

import java.util.Map;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.overlay.OverlayColumn;

public final class ColumnValueExpression implements ConditionNode {
   @NotNull
   private final ValueNode valueNode;

   public ColumnValueExpression(@NotNull String name, @NotNull Map<String, ? extends OverlayColumn> columns) {
      Object column = columns.get(name);
      ValueNode valueNode = column instanceof ValueNode ? (ValueNode)column : null;
      if (valueNode == null) {
         throw new IllegalArgumentException("Unknown or non-numeric column '" + name + '\'');
      } else {
         this.valueNode = valueNode;
      }
   }

   @NotNull
   public final ValueNode getValueNode() {
      return this.valueNode;
   }

   @Nullable
   @Override
   public Double evaluate(@NotNull EvaluationContext ctx) {
      return this.valueNode.getNumericValue(ctx.getPlayer());
   }
}
