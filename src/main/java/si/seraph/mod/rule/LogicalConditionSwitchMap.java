package si.seraph.mod.rule;

public final class LogicalConditionSwitchMap {
   public static final int[] ordinalMap;

   static {
      int[] mapping = new int[ArithmeticOperator.values().length];

      try {
         mapping[ArithmeticOperator.PLUS.ordinal()] = 1;
      } catch (NoSuchFieldError throwable) {
      }

      try {
         mapping[ArithmeticOperator.MINUS.ordinal()] = 2;
      } catch (NoSuchFieldError throwable) {
      }

      try {
         mapping[ArithmeticOperator.TIMES.ordinal()] = 3;
      } catch (NoSuchFieldError throwable) {
      }

      try {
         mapping[ArithmeticOperator.DIVIDE.ordinal()] = 4;
      } catch (NoSuchFieldError noSuchFieldError) {
      }

      ordinalMap = mapping;
   }
}
