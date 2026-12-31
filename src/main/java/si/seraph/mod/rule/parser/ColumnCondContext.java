package si.seraph.mod.rule.parser;

import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.tree.TerminalNode;

public class ColumnCondContext extends ExprContext {
   public Token token;

   public TerminalNode getIdNode() {
      return this.getToken(16, 0);
   }

   public ColumnCondContext(ExprContext exprContext) {
      this.copyFrom(exprContext);
   }
}
