package si.seraph.mod.config;

public final class ThresholdOperatorSwitchMap {
   public static final int[] ordinalMap;

   static {
      int[] mapping = new int[ThresholdOperator.values().length];

      try {
         mapping[ThresholdOperator.GTE.ordinal()] = 1;
      } catch (NoSuchFieldError throwable) {
      }

      try {
         mapping[ThresholdOperator.LTE.ordinal()] = 2;
      } catch (NoSuchFieldError noSuchFieldError) {
      }

      ordinalMap = mapping;
   }
}
