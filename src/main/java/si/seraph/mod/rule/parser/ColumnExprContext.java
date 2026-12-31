package si.seraph.mod.rule.parser;

import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.tree.TerminalNode;

public class ColumnExprContext extends CondContext {
   public Token token;

   public TerminalNode getIdNode() {
      return this.getToken(16, 0);
   }

   public ColumnExprContext(CondContext condContext) {
      this.copyFrom(condContext);
   }
}
