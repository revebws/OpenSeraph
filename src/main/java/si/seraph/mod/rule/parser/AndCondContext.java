package si.seraph.mod.rule.parser;

import java.util.List;

public class AndCondContext extends ExprContext {
   public ExprContext exprContext;
   public ExprContext right;

   public List<ExprContext> getConds() {
      return this.getRuleContexts(ExprContext.class);
   }

   public ExprContext getCond(int i) {
      return this.getRuleContext(ExprContext.class, i);
   }

   public AndCondContext(ExprContext exprContext) {
      this.copyFrom(exprContext);
   }
}
