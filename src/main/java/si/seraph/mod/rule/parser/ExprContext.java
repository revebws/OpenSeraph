package si.seraph.mod.rule.parser;

import org.antlr.v4.runtime.ParserRuleContext;

public class ExprContext extends ParserRuleContext {
   public ExprContext(ParserRuleContext parserRuleContext, int invokingState) {
      super(parserRuleContext, invokingState);
   }

   @Override
   public int getRuleIndex() {
      return 1;
   }

   public ExprContext() {
   }

   public void copyFrom(ExprContext exprContext) {
      super.copyFrom(exprContext);
   }
}
