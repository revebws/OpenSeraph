package si.seraph.mod.rule;

public final class ArithmeticExpressionSwitchMap {
   public static final int[] ordinalMap;

   static {
      int[] mapping = new int[LogicalOperator.values().length];

      try {
         mapping[LogicalOperator.AND.ordinal()] = 1;
      } catch (NoSuchFieldError throwable) {
      }

      try {
         mapping[LogicalOperator.OR.ordinal()] = 2;
      } catch (NoSuchFieldError noSuchFieldError) {
      }

      ordinalMap = mapping;
   }
}
