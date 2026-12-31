package si.seraph.mod.rule.parser;

public class ParenExprContext extends CondContext {
   public CondContext getCondContext() {
      return this.getRuleContext(CondContext.class, 0);
   }

   public ParenExprContext(CondContext condContext) {
      this.copyFrom(condContext);
   }
}
