package si.seraph.mod.plugin.engine;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

enum PromiseState {
   PENDING,
   FULFILLED,
   REJECTED;

   private static final PromiseState[] promiseStates = createValues();
   private static final EnumEntries enumEntries = EnumEntriesKt.enumEntries(promiseStates);

   @NotNull
   public static EnumEntries<PromiseState> getEnumEntries() {
      return enumEntries;
   }

   private static final PromiseState[] createValues() {
      return new PromiseState[]{PENDING, FULFILLED, REJECTED};
   }
}
