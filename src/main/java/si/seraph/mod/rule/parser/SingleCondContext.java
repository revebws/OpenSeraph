package si.seraph.mod.rule.parser;

import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.tree.TerminalNode;

public class SingleCondContext extends ParserRuleContext {
   public ExprContext getExprContext() {
      return this.getRuleContext(ExprContext.class, 0);
   }

   public TerminalNode getEofNode() {
      return this.getToken(-1, 0);
   }

   public SingleCondContext(ParserRuleContext parserRuleContext, int invokingState) {
      super(parserRuleContext, invokingState);
   }

   @Override
   public int getRuleIndex() {
      return 0;
   }
}
