package si.seraph.mod.rule.parser;

public class ParenCondContext extends ExprContext {
   public ExprContext getExprContext() {
      return this.getRuleContext(ExprContext.class, 0);
   }

   public ParenCondContext(ExprContext exprContext) {
      this.copyFrom(exprContext);
   }
}
