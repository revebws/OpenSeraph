package si.seraph.mod.rule;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum ArithmeticOperator {
   PLUS,
   MINUS,
   TIMES,
   DIVIDE;

   private static final ArithmeticOperator[] arithmeticOperators = createValues();
   private static final EnumEntries enumEntries = EnumEntriesKt.enumEntries(arithmeticOperators);

   @NotNull
   public static EnumEntries<ArithmeticOperator> getEnumEntries() {
      return enumEntries;
   }

   private static final ArithmeticOperator[] createValues() {
      return new ArithmeticOperator[]{PLUS, MINUS, TIMES, DIVIDE};
   }
}
