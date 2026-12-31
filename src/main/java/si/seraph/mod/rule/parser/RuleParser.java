package si.seraph.mod.rule.parser;

import org.antlr.v4.runtime.FailedPredicateException;
import org.antlr.v4.runtime.NoViableAltException;
import org.antlr.v4.runtime.Parser;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.RecognitionException;
import org.antlr.v4.runtime.RuleContext;
import org.antlr.v4.runtime.RuntimeMetaData;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.Vocabulary;
import org.antlr.v4.runtime.VocabularyImpl;
import org.antlr.v4.runtime.atn.ATN;
import org.antlr.v4.runtime.atn.ATNDeserializer;
import org.antlr.v4.runtime.atn.ParserATNSimulator;
import org.antlr.v4.runtime.atn.PredictionContextCache;
import org.antlr.v4.runtime.dfa.DFA;

public class RuleParser extends Parser {
   protected static final DFA[] dfas;
   protected static final PredictionContextCache predictionContextCache = new PredictionContextCache();
   public static final int AND = 1;
   public static final int OR = 2;
   public static final int LESS_EQUALS = 3;
   public static final int GREATER_EQUALS = 4;
   public static final int LESS_THAN = 5;
   public static final int GREATER_THAN = 6;
   public static final int NOT_EQUALS = 7;
   public static final int EQUALS = 8;
   public static final int LEFT_PAREN = 9;
   public static final int RIGHT_PAREN = 10;
   public static final int STAR = 11;
   public static final int SLASH = 12;
   public static final int PLUS = 13;
   public static final int MINUS = 14;
   public static final int NUM = 15;
   public static final int ID = 16;
   public static final int WS = 17;
   public static final int ANY = 18;
   public static final int RULE_SINGLE_COND = 0;
   public static final int RULE_COND = 1;
   public static final int RULE_EXPR = 2;
   public static final String[] texts = makeRuleNames();
   private static final String[] literalNames = makeLiteralNames();
   private static final String[] symbolicNames = makeSymbolicNames();
   public static final Vocabulary vocabulary = new VocabularyImpl(literalNames, symbolicNames);
   @Deprecated
   public static final String[] tokenNames = new String[symbolicNames.length];
   public static final String SERIALIZED_ATN = "\u0004\u0001\u00125\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002\u0002\u0007\u0002\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0003\u0001\u0014\b\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0005\u0001\u001c\b\u0001\n\u0001\f\u0001\u001f\t\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0003\u0002(\b\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0005\u00020\b\u0002\n\u0002\f\u00023\t\u0002\u0001\u0002\u0000\u0002\u0002\u0004\u0003\u0000\u0002\u0004\u0000\u0003\u0001\u0000\u0003\b\u0001\u0000\u000b\f\u0001\u0000\r\u000e9\u0000\u0006\u0001\u0000\u0000\u0000\u0002\u0013\u0001\u0000\u0000\u0000\u0004'\u0001\u0000\u0000\u0000\u0006\u0007\u0003\u0002\u0001\u0000\u0007\b\u0005\u0000\u0000\u0001\b\u0001\u0001\u0000\u0000\u0000\t\n\u0006\u0001￿￿\u0000\n\u000b\u0003\u0004\u0002\u0000\u000b\f\u0007\u0000\u0000\u0000\f\r\u0003\u0004\u0002\u0000\r\u0014\u0001\u0000\u0000\u0000\u000e\u0014\u0005\u0010\u0000\u0000\u000f\u0010\u0005\t\u0000\u0000\u0010\u0011\u0003\u0002\u0001\u0000\u0011\u0012\u0005\n\u0000\u0000\u0012\u0014\u0001\u0000\u0000\u0000\u0013\t\u0001\u0000\u0000\u0000\u0013\u000e\u0001\u0000\u0000\u0000\u0013\u000f\u0001\u0000\u0000\u0000\u0014\u001d\u0001\u0000\u0000\u0000\u0015\u0016\n\u0005\u0000\u0000\u0016\u0017\u0005\u0001\u0000\u0000\u0017\u001c\u0003\u0002\u0001\u0006\u0018\u0019\n\u0004\u0000\u0000\u0019\u001a\u0005\u0002\u0000\u0000\u001a\u001c\u0003\u0002\u0001\u0005\u001b\u0015\u0001\u0000\u0000\u0000\u001b\u0018\u0001\u0000\u0000\u0000\u001c\u001f\u0001\u0000\u0000\u0000\u001d\u001b\u0001\u0000\u0000\u0000\u001d\u001e\u0001\u0000\u0000\u0000\u001e\u0003\u0001\u0000\u0000\u0000\u001f\u001d\u0001\u0000\u0000\u0000 !\u0006\u0002￿￿\u0000!(\u0005\u000f\u0000\u0000\"(\u0005\u0010\u0000\u0000#$\u0005\t\u0000\u0000$%\u0003\u0004\u0002\u0000%&\u0005\n\u0000\u0000&(\u0001\u0000\u0000\u0000' \u0001\u0000\u0000\u0000'\"\u0001\u0000\u0000\u0000'#\u0001\u0000\u0000\u0000(1\u0001\u0000\u0000\u0000)*\n\u0005\u0000\u0000*+\u0007\u0001\u0000\u0000+0\u0003\u0004\u0002\u0006,-\n\u0004\u0000\u0000-.\u0007\u0002\u0000\u0000.0\u0003\u0004\u0002\u0005/)\u0001\u0000\u0000\u0000/,\u0001\u0000\u0000\u000003\u0001\u0000\u0000\u00001/\u0001\u0000\u0000\u000012\u0001\u0000\u0000\u00002\u0005\u0001\u0000\u0000\u000031\u0001\u0000\u0000\u0000\u0006\u0013\u001b\u001d'/1";
   public static final ATN atn;

   private static String[] makeRuleNames() {
      return new String[]{"singleCond", "cond", "expr"};
   }

   private static String[] makeLiteralNames() {
      return new String[]{null, "'&&'", "'||'", "'<='", "'>='", "'<'", "'>'", "'!='", "'=='", "'('", "')'", "'*'", "'/'", "'+'", "'-'"};
   }

   private static String[] makeSymbolicNames() {
      return new String[]{null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "NUM", "ID", "WS", "ANY"};
   }

   @Deprecated
   @Override
   public String[] getTokenNames() {
      return tokenNames;
   }

   @Override
   public Vocabulary getVocabulary() {
      return vocabulary;
   }

   @Override
   public String getGrammarFileName() {
      return "Rule.g4";
   }

   @Override
   public String[] getRuleNames() {
      return texts;
   }

   @Override
   public String getSerializedATN() {
      return "\u0004\u0001\u00125\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002\u0002\u0007\u0002\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0003\u0001\u0014\b\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0005\u0001\u001c\b\u0001\n\u0001\f\u0001\u001f\t\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0003\u0002(\b\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0005\u00020\b\u0002\n\u0002\f\u00023\t\u0002\u0001\u0002\u0000\u0002\u0002\u0004\u0003\u0000\u0002\u0004\u0000\u0003\u0001\u0000\u0003\b\u0001\u0000\u000b\f\u0001\u0000\r\u000e9\u0000\u0006\u0001\u0000\u0000\u0000\u0002\u0013\u0001\u0000\u0000\u0000\u0004'\u0001\u0000\u0000\u0000\u0006\u0007\u0003\u0002\u0001\u0000\u0007\b\u0005\u0000\u0000\u0001\b\u0001\u0001\u0000\u0000\u0000\t\n\u0006\u0001\uffff\uffff\u0000\n\u000b\u0003\u0004\u0002\u0000\u000b\f\u0007\u0000\u0000\u0000\f\r\u0003\u0004\u0002\u0000\r\u0014\u0001\u0000\u0000\u0000\u000e\u0014\u0005\u0010\u0000\u0000\u000f\u0010\u0005\t\u0000\u0000\u0010\u0011\u0003\u0002\u0001\u0000\u0011\u0012\u0005\n\u0000\u0000\u0012\u0014\u0001\u0000\u0000\u0000\u0013\t\u0001\u0000\u0000\u0000\u0013\u000e\u0001\u0000\u0000\u0000\u0013\u000f\u0001\u0000\u0000\u0000\u0014\u001d\u0001\u0000\u0000\u0000\u0015\u0016\n\u0005\u0000\u0000\u0016\u0017\u0005\u0001\u0000\u0000\u0017\u001c\u0003\u0002\u0001\u0006\u0018\u0019\n\u0004\u0000\u0000\u0019\u001a\u0005\u0002\u0000\u0000\u001a\u001c\u0003\u0002\u0001\u0005\u001b\u0015\u0001\u0000\u0000\u0000\u001b\u0018\u0001\u0000\u0000\u0000\u001c\u001f\u0001\u0000\u0000\u0000\u001d\u001b\u0001\u0000\u0000\u0000\u001d\u001e\u0001\u0000\u0000\u0000\u001e\u0003\u0001\u0000\u0000\u0000\u001f\u001d\u0001\u0000\u0000\u0000 !\u0006\u0002\uffff\uffff\u0000!(\u0005\u000f\u0000\u0000\"(\u0005\u0010\u0000\u0000#$\u0005\t\u0000\u0000$%\u0003\u0004\u0002\u0000%&\u0005\n\u0000\u0000&(\u0001\u0000\u0000\u0000' \u0001\u0000\u0000\u0000'\"\u0001\u0000\u0000\u0000'#\u0001\u0000\u0000\u0000(1\u0001\u0000\u0000\u0000)*\n\u0005\u0000\u0000*+\u0007\u0001\u0000\u0000+0\u0003\u0004\u0002\u0006,-\n\u0004\u0000\u0000-.\u0007\u0002\u0000\u0000.0\u0003\u0004\u0002\u0005/)\u0001\u0000\u0000\u0000/,\u0001\u0000\u0000\u000003\u0001\u0000\u0000\u00001/\u0001\u0000\u0000\u000012\u0001\u0000\u0000\u00002\u0005\u0001\u0000\u0000\u000031\u0001\u0000\u0000\u0000\u0006\u0013\u001b\u001d'/1";
   }

   @Override
   public ATN getATN() {
      return atn;
   }

   public RuleParser(TokenStream tokenStream) {
      super(tokenStream);
      this._interp = new ParserATNSimulator(this, atn, dfas, predictionContextCache);
   }

   public final SingleCondContext getSingleCondContext() throws RecognitionException {
      Object unused = null;
      SingleCondContext singleCondContext = new SingleCondContext(this._ctx, this.getState());
      this.enterRule(singleCondContext, 0, 0);

      try {
         this.enterOuterAlt(singleCondContext, 1);
         this.setState(6);
         this.parseCond(0);
         this.setState(7);
         this.match(-1);
      } catch (RecognitionException recognitionException) {
         singleCondContext.exception = recognitionException;
         this._errHandler.reportError(this, recognitionException);
         this._errHandler.recover(this, recognitionException);
      } finally {
         this.exitRule();
      }

      return singleCondContext;
   }

   public final ExprContext getExprContext() throws RecognitionException {
      return this.parseCond(0);
   }

   private ExprContext parseCond(int precedence) throws RecognitionException {
      Object unused = null;
      ParserRuleContext parserRuleContext = this._ctx;
      int state = this.getState();
      Object exprContext = new ExprContext(this._ctx, state);
      byte startState = 2;
      this.enterRecursionRule((ParserRuleContext)exprContext, 2, 1, precedence);

      try {
         this.enterOuterAlt((ParserRuleContext)exprContext, 1);
         this.setState(19);
         this._errHandler.sync(this);
         switch (this.getInterpreter().adaptivePredict(this._input, 0, this._ctx)) {
            case 1:
               exprContext = new ComparisonCondContext((ExprContext)exprContext);
               this._ctx = (ParserRuleContext)exprContext;
               this.setState(10);
               ((ComparisonCondContext)exprContext).condContext = this.parseExpr(0);
               this.setState(11);
               ((ComparisonCondContext)exprContext).token = this._input.LT(1);
               int operatorType = this._input.LA(1);
               if ((operatorType & -64) == 0 && (1L << operatorType & 504L) != 0L) {
                  if (this._input.LA(1) == -1) {
                     this.matchedEOF = true;
                  }

                  this._errHandler.reportMatch(this);
                  this.consume();
               } else {
                  ((ComparisonCondContext)exprContext).token = this._errHandler.recoverInline(this);
               }

               this.setState(12);
               ((ComparisonCondContext)exprContext).right = this.parseExpr(0);
               break;
            case 2:
               exprContext = new ColumnCondContext((ExprContext)exprContext);
               this._ctx = (ParserRuleContext)exprContext;
               this.setState(14);
               ((ColumnCondContext)exprContext).token = this.match(16);
               break;
            case 3:
               exprContext = new ParenCondContext((ExprContext)exprContext);
               this._ctx = (ParserRuleContext)exprContext;
               this.setState(15);
               this.match(9);
               this.setState(16);
               this.parseCond(0);
               this.setState(17);
               this.match(10);
         }

         this._ctx.stop = this._input.LT(-1);
         this.setState(29);
         this._errHandler.sync(this);

         for (int k = this.getInterpreter().adaptivePredict(this._input, 2, this._ctx);
            k != 2 && k != 0;
            k = this.getInterpreter().adaptivePredict(this._input, 2, this._ctx)
         ) {
            if (k == 1) {
               if (this._parseListeners != null) {
                  this.triggerExitRuleEvent();
               }

               Object previousContext = exprContext;
               this.setState(27);
               this._errHandler.sync(this);
               switch (this.getInterpreter().adaptivePredict(this._input, 1, this._ctx)) {
                  case 1:
                     exprContext = new AndCondContext(new ExprContext(parserRuleContext, state));
                     ((AndCondContext)exprContext).exprContext = (ExprContext)previousContext;
                     this.pushNewRecursionContext((ParserRuleContext)exprContext, startState, 1);
                     this.setState(21);
                     if (!this.precpred(this._ctx, 5)) {
                        throw new FailedPredicateException(this, "precpred(_ctx, 5)");
                     }

                     this.setState(22);
                     this.match(1);
                     this.setState(23);
                     ((AndCondContext)exprContext).right = this.parseCond(6);
                     break;
                  case 2:
                     exprContext = new OrCondContext(new ExprContext(parserRuleContext, state));
                     ((OrCondContext)exprContext).exprContext = (ExprContext)previousContext;
                     this.pushNewRecursionContext((ParserRuleContext)exprContext, startState, 1);
                     this.setState(24);
                     if (!this.precpred(this._ctx, 4)) {
                        throw new FailedPredicateException(this, "precpred(_ctx, 4)");
                     }

                     this.setState(25);
                     this.match(2);
                     this.setState(26);
                     ((OrCondContext)exprContext).right = this.parseCond(5);
               }
            }

            this.setState(31);
            this._errHandler.sync(this);
         }
      } catch (RecognitionException recognitionException) {
         ((ExprContext)exprContext).exception = recognitionException;
         this._errHandler.reportError(this, recognitionException);
         this._errHandler.recover(this, recognitionException);
      } finally {
         this.unrollRecursionContexts(parserRuleContext);
      }

      return (ExprContext)exprContext;
   }

   public final CondContext getCondContext() throws RecognitionException {
      return this.parseExpr(0);
   }

   private CondContext parseExpr(int precedence) throws RecognitionException {
      ParserRuleContext parserRuleContext = this._ctx;
      int state = this.getState();
      Object condContext = new CondContext(this._ctx, state);
      byte startState = 4;
      this.enterRecursionRule((ParserRuleContext)condContext, 4, 2, precedence);

      try {
         this.enterOuterAlt((ParserRuleContext)condContext, 1);
         this.setState(39);
         this._errHandler.sync(this);
         switch (this._input.LA(1)) {
            case 9:
               condContext = new ParenExprContext((CondContext)condContext);
               this._ctx = (ParserRuleContext)condContext;
               this.setState(35);
               this.match(9);
               this.setState(36);
               this.parseExpr(0);
               this.setState(37);
               this.match(10);
               break;
            case 15:
               condContext = new NumberExprContext((CondContext)condContext);
               this._ctx = (ParserRuleContext)condContext;
               this.setState(33);
               ((NumberExprContext)condContext).token = this.match(15);
               break;
            case 16:
               condContext = new ColumnExprContext((CondContext)condContext);
               this._ctx = (ParserRuleContext)condContext;
               this.setState(34);
               ((ColumnExprContext)condContext).token = this.match(16);
               break;
            default:
               throw new NoViableAltException(this);
         }

         this._ctx.stop = this._input.LT(-1);
         this.setState(49);
         this._errHandler.sync(this);

         for (int k = this.getInterpreter().adaptivePredict(this._input, 5, this._ctx);
            k != 2 && k != 0;
            k = this.getInterpreter().adaptivePredict(this._input, 5, this._ctx)
         ) {
            if (k == 1) {
               if (this._parseListeners != null) {
                  this.triggerExitRuleEvent();
               }

               Object previousContext = condContext;
               this.setState(47);
               this._errHandler.sync(this);
               switch (this.getInterpreter().adaptivePredict(this._input, 4, this._ctx)) {
                  case 1:
                     condContext = new MulDivExprContext(new CondContext(parserRuleContext, state));
                     ((MulDivExprContext)condContext).condContext = (CondContext)previousContext;
                     this.pushNewRecursionContext((ParserRuleContext)condContext, startState, 2);
                     this.setState(41);
                     if (!this.precpred(this._ctx, 5)) {
                        throw new FailedPredicateException(this, "precpred(_ctx, 5)");
                     }

                     this.setState(42);
                     ((MulDivExprContext)condContext).token = this._input.LT(1);
                     int mulDivType = this._input.LA(1);
                     if (mulDivType != 11 && mulDivType != 12) {
                        ((MulDivExprContext)condContext).token = this._errHandler.recoverInline(this);
                     } else {
                        if (this._input.LA(1) == -1) {
                           this.matchedEOF = true;
                        }

                        this._errHandler.reportMatch(this);
                        this.consume();
                     }

                     this.setState(43);
                     ((MulDivExprContext)condContext).right = this.parseExpr(6);
                     break;
                  case 2:
                     condContext = new AddSubExprContext(new CondContext(parserRuleContext, state));
                     ((AddSubExprContext)condContext).condContext = (CondContext)previousContext;
                     this.pushNewRecursionContext((ParserRuleContext)condContext, startState, 2);
                     this.setState(44);
                     if (!this.precpred(this._ctx, 4)) {
                        throw new FailedPredicateException(this, "precpred(_ctx, 4)");
                     }

                     this.setState(45);
                     ((AddSubExprContext)condContext).token = this._input.LT(1);
                     int addSubType = this._input.LA(1);
                     if (addSubType != 13 && addSubType != 14) {
                        ((AddSubExprContext)condContext).token = this._errHandler.recoverInline(this);
                     } else {
                        if (this._input.LA(1) == -1) {
                           this.matchedEOF = true;
                        }

                        this._errHandler.reportMatch(this);
                        this.consume();
                     }

                     this.setState(46);
                     ((AddSubExprContext)condContext).right = this.parseExpr(5);
               }
            }

            this.setState(51);
            this._errHandler.sync(this);
         }
      } catch (RecognitionException recognitionException) {
         ((CondContext)condContext).exception = recognitionException;
         this._errHandler.reportError(this, recognitionException);
         this._errHandler.recover(this, recognitionException);
      } finally {
         this.unrollRecursionContexts(parserRuleContext);
      }

      return (CondContext)condContext;
   }

   @Override
   public boolean sempred(RuleContext ruleContext, int ruleIndex, int predicateIndex) {
      switch (ruleIndex) {
         case 1:
            return this.condSempred((ExprContext)ruleContext, predicateIndex);
         case 2:
            return this.exprSempred((CondContext)ruleContext, predicateIndex);
         default:
            return true;
      }
   }

   private boolean condSempred(ExprContext exprContext, int predicateIndex) {
      switch (predicateIndex) {
         case 0:
            return this.precpred(this._ctx, 5);
         case 1:
            return this.precpred(this._ctx, 4);
         default:
            return true;
      }
   }

   private boolean exprSempred(CondContext condContext, int predicateIndex) {
      switch (predicateIndex) {
         case 2:
            return this.precpred(this._ctx, 5);
         case 3:
            return this.precpred(this._ctx, 4);
         default:
            return true;
      }
   }

   static {
      RuntimeMetaData.checkVersion("4.13.2", "4.13.2");

      for (int i = 0; i < tokenNames.length; i++) {
         tokenNames[i] = vocabulary.getLiteralName(i);
         if (tokenNames[i] == null) {
            tokenNames[i] = vocabulary.getSymbolicName(i);
         }

         if (tokenNames[i] == null) {
            tokenNames[i] = "<INVALID>";
         }
      }

      atn = new ATNDeserializer()
         .deserialize(
            "\u0004\u0001\u00125\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002\u0002\u0007\u0002\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0003\u0001\u0014\b\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0005\u0001\u001c\b\u0001\n\u0001\f\u0001\u001f\t\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0003\u0002(\b\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0005\u00020\b\u0002\n\u0002\f\u00023\t\u0002\u0001\u0002\u0000\u0002\u0002\u0004\u0003\u0000\u0002\u0004\u0000\u0003\u0001\u0000\u0003\b\u0001\u0000\u000b\f\u0001\u0000\r\u000e9\u0000\u0006\u0001\u0000\u0000\u0000\u0002\u0013\u0001\u0000\u0000\u0000\u0004'\u0001\u0000\u0000\u0000\u0006\u0007\u0003\u0002\u0001\u0000\u0007\b\u0005\u0000\u0000\u0001\b\u0001\u0001\u0000\u0000\u0000\t\n\u0006\u0001\uffff\uffff\u0000\n\u000b\u0003\u0004\u0002\u0000\u000b\f\u0007\u0000\u0000\u0000\f\r\u0003\u0004\u0002\u0000\r\u0014\u0001\u0000\u0000\u0000\u000e\u0014\u0005\u0010\u0000\u0000\u000f\u0010\u0005\t\u0000\u0000\u0010\u0011\u0003\u0002\u0001\u0000\u0011\u0012\u0005\n\u0000\u0000\u0012\u0014\u0001\u0000\u0000\u0000\u0013\t\u0001\u0000\u0000\u0000\u0013\u000e\u0001\u0000\u0000\u0000\u0013\u000f\u0001\u0000\u0000\u0000\u0014\u001d\u0001\u0000\u0000\u0000\u0015\u0016\n\u0005\u0000\u0000\u0016\u0017\u0005\u0001\u0000\u0000\u0017\u001c\u0003\u0002\u0001\u0006\u0018\u0019\n\u0004\u0000\u0000\u0019\u001a\u0005\u0002\u0000\u0000\u001a\u001c\u0003\u0002\u0001\u0005\u001b\u0015\u0001\u0000\u0000\u0000\u001b\u0018\u0001\u0000\u0000\u0000\u001c\u001f\u0001\u0000\u0000\u0000\u001d\u001b\u0001\u0000\u0000\u0000\u001d\u001e\u0001\u0000\u0000\u0000\u001e\u0003\u0001\u0000\u0000\u0000\u001f\u001d\u0001\u0000\u0000\u0000 !\u0006\u0002\uffff\uffff\u0000!(\u0005\u000f\u0000\u0000\"(\u0005\u0010\u0000\u0000#$\u0005\t\u0000\u0000$%\u0003\u0004\u0002\u0000%&\u0005\n\u0000\u0000&(\u0001\u0000\u0000\u0000' \u0001\u0000\u0000\u0000'\"\u0001\u0000\u0000\u0000'#\u0001\u0000\u0000\u0000(1\u0001\u0000\u0000\u0000)*\n\u0005\u0000\u0000*+\u0007\u0001\u0000\u0000+0\u0003\u0004\u0002\u0006,-\n\u0004\u0000\u0000-.\u0007\u0002\u0000\u0000.0\u0003\u0004\u0002\u0005/)\u0001\u0000\u0000\u0000/,\u0001\u0000\u0000\u000003\u0001\u0000\u0000\u00001/\u0001\u0000\u0000\u000012\u0001\u0000\u0000\u00002\u0005\u0001\u0000\u0000\u000031\u0001\u0000\u0000\u0000\u0006\u0013\u001b\u001d'/1"
               .toCharArray()
         );
      dfas = new DFA[atn.getNumberOfDecisions()];

      for (int j = 0; j < atn.getNumberOfDecisions(); j++) {
         dfas[j] = new DFA(atn.getDecisionState(j), j);
      }
   }
}
