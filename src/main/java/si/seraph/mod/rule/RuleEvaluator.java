package si.seraph.mod.rule;

import kotlin.jvm.internal.Intrinsics;
import org.antlr.v4.runtime.BailErrorStrategy;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CodePointCharStream;
import org.antlr.v4.runtime.CommonTokenStream;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.rule.parser.AddSubExprContext;
import si.seraph.mod.rule.parser.AndCondContext;
import si.seraph.mod.rule.parser.ColumnCondContext;
import si.seraph.mod.rule.parser.ColumnExprContext;
import si.seraph.mod.rule.parser.ComparisonCondContext;
import si.seraph.mod.rule.parser.CondContext;
import si.seraph.mod.rule.parser.ExprContext;
import si.seraph.mod.rule.parser.MulDivExprContext;
import si.seraph.mod.rule.parser.NumberExprContext;
import si.seraph.mod.rule.parser.OrCondContext;
import si.seraph.mod.rule.parser.ParenCondContext;
import si.seraph.mod.rule.parser.ParenExprContext;
import si.seraph.mod.rule.parser.RuleLexer;
import si.seraph.mod.rule.parser.RuleParser;

public final class RuleEvaluator {
   private static final ConditionNode buildExpression(CondContext condContext, ParseContext parseContext) {
      ConditionNode node;
      if (condContext instanceof MulDivExprContext) {
         ConditionNode leftFactor = buildExpression(((MulDivExprContext)condContext).condContext, parseContext);
         ConditionNode rightFactor = buildExpression(((MulDivExprContext)condContext).right, parseContext);
         ConditionNode left;
         ConditionNode right;
         ArithmeticOperator arithmeticOperator;
         if (!Intrinsics.areEqual(((MulDivExprContext)condContext).token.getText(), "*")) {
            ConditionNode divisor = rightFactor;
            ConditionNode conditionNode = leftFactor;
            arithmeticOperator = ArithmeticOperator.DIVIDE;
            right = divisor;
            left = conditionNode;
         } else {
            arithmeticOperator = ArithmeticOperator.TIMES;
            right = rightFactor;
            left = leftFactor;
         }

         node = new LogicalCondition(left, right, arithmeticOperator);
      } else if (condContext instanceof AddSubExprContext) {
         ConditionNode leftTerm = buildExpression(((AddSubExprContext)condContext).condContext, parseContext);
         ConditionNode rightTerm = buildExpression(((AddSubExprContext)condContext).right, parseContext);
         ConditionNode left;
         ConditionNode right;
         ArithmeticOperator op;
         if (!Intrinsics.areEqual(((AddSubExprContext)condContext).token.getText(), "+")) {
            ConditionNode subtrahend = rightTerm;
            ConditionNode minuend = leftTerm;
            op = ArithmeticOperator.MINUS;
            right = subtrahend;
            left = minuend;
         } else {
            op = ArithmeticOperator.PLUS;
            right = rightTerm;
            left = leftTerm;
         }

         node = new LogicalCondition(left, right, op);
      } else if (condContext instanceof NumberExprContext) {
         node = new NumberExpression(Double.parseDouble(((NumberExprContext)condContext).token.getText()));
      } else if (condContext instanceof ColumnExprContext) {
         node = new ColumnValueExpression(((ColumnExprContext)condContext).token.getText(), parseContext.getColumns());
      } else {
         if (!(condContext instanceof ParenExprContext)) {
            throw new UnsupportedOperationException();
         }

         node = buildExpression(((ParenExprContext)condContext).getCondContext(), parseContext);
      }

      return node;
   }

   private static final RuleCondition buildCondition(ExprContext exprContext, ParseContext parseContext) {
      RuleCondition ruleCondition;
      if (exprContext instanceof ComparisonCondContext) {
         ConditionNode left;
         ConditionNode right;
         ComparisonType comparisonType;
         label53: {
            ConditionNode leftValue = buildExpression(((ComparisonCondContext)exprContext).condContext, parseContext);
            ConditionNode rightValue = buildExpression(((ComparisonCondContext)exprContext).right, parseContext);
            String tokenText = ((ComparisonCondContext)exprContext).token.getText();
            if (tokenText != null) {
               switch (tokenText) {
                  case "<":
                     ConditionNode lessThanRight = rightValue;
                     ConditionNode lessThanLeft = leftValue;
                     comparisonType = ComparisonType.LESS_THAN;
                     right = lessThanRight;
                     left = lessThanLeft;
                     break label53;
                     
                  case ">":
                     ConditionNode greaterThanRight = rightValue;
                     ConditionNode greaterThanLeft = leftValue;
                     comparisonType = ComparisonType.GREATER_THAN;
                     right = greaterThanRight;
                     left = greaterThanLeft;
                     break label53;
                     
                  case "!=":
                     ConditionNode notEqualsRight = rightValue;
                     ConditionNode notEqualsLeft = leftValue;
                     comparisonType = ComparisonType.NOT_EQUALS;
                     right = notEqualsRight;
                     left = notEqualsLeft;
                     break label53;
                     
                  case "<=":
                     ConditionNode lessEqualsRight = rightValue;
                     ConditionNode conditionNode = leftValue;
                     comparisonType = ComparisonType.LESS_EQUALS;
                     right = lessEqualsRight;
                     left = conditionNode;
                     break label53;
                     
                  case ">=":
                     ConditionNode greaterEqualsRight = rightValue;
                     ConditionNode greaterEqualsLeft = leftValue;
                     comparisonType = ComparisonType.GREATER_EQUALS;
                     right = greaterEqualsRight;
                     left = greaterEqualsLeft;
                     break label53;
               }
            }

            comparisonType = ComparisonType.EQUALS;
            right = rightValue;
            left = leftValue;
         }

         ruleCondition = new ComparisonCondition(left, right, comparisonType);
      } else if (exprContext instanceof AndCondContext) {
         ruleCondition = new ArithmeticExpression(
            buildCondition(((AndCondContext)exprContext).exprContext, parseContext),
            buildCondition(((AndCondContext)exprContext).right, parseContext),
            LogicalOperator.AND
         );
      } else if (exprContext instanceof OrCondContext) {
         ruleCondition = new ArithmeticExpression(
            buildCondition(((OrCondContext)exprContext).exprContext, parseContext),
            buildCondition(((OrCondContext)exprContext).right, parseContext),
            LogicalOperator.OR
         );
      } else if (exprContext instanceof ColumnCondContext) {
         ruleCondition = new ComparisonCondition(
            new ColumnValueExpression(((ColumnCondContext)exprContext).token.getText(), parseContext.getColumns()),
            new NumberExpression(0.0),
            ComparisonType.NOT_EQUALS
         );
      } else {
         if (!(exprContext instanceof ParenCondContext)) {
            throw new UnsupportedOperationException();
         }

         ruleCondition = buildCondition(((ParenCondContext)exprContext).getExprContext(), parseContext);
      }

      return ruleCondition;
   }

   @NotNull
   public static final RuleCondition parseCondition(@NotNull String ruleText, @NotNull ParseContext ctx) {
      CodePointCharStream codePointCharStream = CharStreams.fromString(ruleText);
      RuleLexer ruleLexer = new RuleLexer(codePointCharStream);
      CommonTokenStream commonTokenStream = new CommonTokenStream(ruleLexer);
      RuleParser ruleParser = new RuleParser(commonTokenStream);
      Object unused = null;
      ruleParser.setErrorHandler(new BailErrorStrategy());
      ruleLexer.removeErrorListeners();
      ruleParser.removeErrorListeners();
      return buildCondition(ruleParser.getSingleCondContext().getExprContext(), ctx);
   }
}
