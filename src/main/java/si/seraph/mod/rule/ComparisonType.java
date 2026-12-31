package si.seraph.mod.rule;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum ComparisonType {
   EQUALS,
   NOT_EQUALS,
   LESS_THAN,
   LESS_EQUALS,
   GREATER_THAN,
   GREATER_EQUALS;

   private static final ComparisonType[] comparisonTypes = createValues();
   private static final EnumEntries enumEntries = EnumEntriesKt.enumEntries(comparisonTypes);

   @NotNull
   public static EnumEntries<ComparisonType> getEnumEntries() {
      return enumEntries;
   }

   private static final ComparisonType[] createValues() {
      return new ComparisonType[]{EQUALS, NOT_EQUALS, LESS_THAN, LESS_EQUALS, GREATER_THAN, GREATER_EQUALS};
   }
}
