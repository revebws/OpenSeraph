package si.seraph.mod.settings;

public final class ComparisonOperatorSwitchMap {
   public static final int[] ordinalMap;

   static {
      int[] mapping = new int[ComparisonOperator.values().length];

      try {
         mapping[ComparisonOperator.LTE.ordinal()] = 1;
      } catch (NoSuchFieldError throwable) {
      }

      try {
         mapping[ComparisonOperator.GTE.ordinal()] = 2;
      } catch (NoSuchFieldError noSuchFieldError) {
      }

      ordinalMap = mapping;
   }
}
