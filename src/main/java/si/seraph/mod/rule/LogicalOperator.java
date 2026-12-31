package si.seraph.mod.rule;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum LogicalOperator {
   AND,
   OR;

   private static final LogicalOperator[] logicalOperators = createValues();
   private static final EnumEntries enumEntries = EnumEntriesKt.enumEntries(logicalOperators);

   @NotNull
   public static EnumEntries<LogicalOperator> getEnumEntries() {
      return enumEntries;
   }

   private static final LogicalOperator[] createValues() {
      return new LogicalOperator[]{AND, OR};
   }
}
