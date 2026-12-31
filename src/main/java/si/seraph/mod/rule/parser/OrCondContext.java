package si.seraph.mod.rule.parser;

import java.util.List;

public class OrCondContext extends ExprContext {
   public ExprContext exprContext;
   public ExprContext right;

   public List<ExprContext> getConds() {
      return this.getRuleContexts(ExprContext.class);
   }

   public ExprContext getCond(int i) {
      return this.getRuleContext(ExprContext.class, i);
   }

   public OrCondContext(ExprContext exprContext) {
      this.copyFrom(exprContext);
   }
}
