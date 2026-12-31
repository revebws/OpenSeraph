package si.seraph.mod.rule.parser;

import java.util.List;

import org.antlr.v4.runtime.Token;

public class MulDivExprContext extends CondContext {
   public CondContext condContext;
   public Token token;
   public CondContext right;

   public List<CondContext> getExprs() {
      return this.getRuleContexts(CondContext.class);
   }

   public CondContext getExpr(int i) {
      return this.getRuleContext(CondContext.class, i);
   }

   public MulDivExprContext(CondContext condContext) {
      this.copyFrom(condContext);
   }
}
