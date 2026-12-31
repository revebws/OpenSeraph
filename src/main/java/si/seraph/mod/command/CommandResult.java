package si.seraph.mod.command;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum CommandResult {
   OK,
   WRONG_USAGE;

   private static final CommandResult[] commandResults = createValues();
   private static final EnumEntries enumEntries = EnumEntriesKt.enumEntries(commandResults);

   @NotNull
   public static EnumEntries<CommandResult> getEnumEntries() {
      return enumEntries;
   }

   private static final CommandResult[] createValues() {
      return new CommandResult[]{OK, WRONG_USAGE};
   }
}
