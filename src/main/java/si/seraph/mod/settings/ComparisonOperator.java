package si.seraph.mod.settings;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum ComparisonOperator {
   LTE,
   GTE;

   private static final ComparisonOperator[] comparisonOperators = createValues();
   private static final EnumEntries enumEntries = EnumEntriesKt.enumEntries(comparisonOperators);

   @NotNull
   public static EnumEntries<ComparisonOperator> getEnumEntries() {
      return enumEntries;
   }

   private static final ComparisonOperator[] createValues() {
      return new ComparisonOperator[]{LTE, GTE};
   }
}
