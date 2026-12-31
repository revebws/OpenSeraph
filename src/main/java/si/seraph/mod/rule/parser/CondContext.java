package si.seraph.mod.rule.parser;

import org.antlr.v4.runtime.ParserRuleContext;

public class CondContext extends ParserRuleContext {
   public CondContext(ParserRuleContext parserRuleContext, int invokingState) {
      super(parserRuleContext, invokingState);
   }

   @Override
   public int getRuleIndex() {
      return 2;
   }

   public CondContext() {
   }

   public void copyFrom(CondContext condContext) {
      super.copyFrom(condContext);
   }
}
