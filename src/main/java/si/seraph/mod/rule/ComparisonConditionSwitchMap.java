package si.seraph.mod.rule;

public final class ComparisonConditionSwitchMap {
   public static final int[] ordinalMap;

   static {
      int[] mapping = new int[ComparisonType.values().length];

      try {
         mapping[ComparisonType.EQUALS.ordinal()] = 1;
      } catch (NoSuchFieldError throwable) {
      }

      try {
         mapping[ComparisonType.NOT_EQUALS.ordinal()] = 2;
      } catch (NoSuchFieldError throwable) {
      }

      try {
         mapping[ComparisonType.LESS_THAN.ordinal()] = 3;
      } catch (NoSuchFieldError throwable) {
      }

      try {
         mapping[ComparisonType.LESS_EQUALS.ordinal()] = 4;
      } catch (NoSuchFieldError throwable) {
      }

      try {
         mapping[ComparisonType.GREATER_THAN.ordinal()] = 5;
      } catch (NoSuchFieldError throwable) {
      }

      try {
         mapping[ComparisonType.GREATER_EQUALS.ordinal()] = 6;
      } catch (NoSuchFieldError noSuchFieldError) {
      }

      ordinalMap = mapping;
   }
}
