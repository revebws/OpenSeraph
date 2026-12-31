package si.seraph.mod.rule.parser;

import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.tree.TerminalNode;

public class NumberExprContext extends CondContext {
   public Token token;

   public TerminalNode getNumberNode() {
      return this.getToken(15, 0);
   }

   public NumberExprContext(CondContext condContext) {
      this.copyFrom(condContext);
   }
}
