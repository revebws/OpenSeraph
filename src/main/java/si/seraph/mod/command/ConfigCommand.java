package si.seraph.mod.command;

import java.util.List;

import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;

public final class ConfigCommand extends SeraphSubCommand {
   @NotNull
   public static final ConfigCommand INSTANCE = new ConfigCommand();

   private ConfigCommand() {
      super("config", "sconfig", null, false, "Open the settings menu", 12, null);
   }

   @NotNull
   @Override
   public CommandResult execute(@NotNull List<String> args) {
      if (!args.isEmpty()) {
         return CommandResult.WRONG_USAGE;
      } else {
         Seraph.INSTANCE.setConfigScreenRequested(true);
         return CommandResult.OK;
      }
   }
}
