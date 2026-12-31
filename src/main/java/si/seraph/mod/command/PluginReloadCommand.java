package si.seraph.mod.command;

import java.util.List;

import org.jetbrains.annotations.NotNull;

import si.seraph.mod.plugin.PluginManager;

public final class PluginReloadCommand extends SeraphSubCommand {
   @NotNull
   public static final PluginReloadCommand INSTANCE = new PluginReloadCommand();

   private PluginReloadCommand() {
      super("plugin", "splugin", null, false, "Reload the plugins", 12, null);
   }

   @NotNull
   @Override
   public CommandResult execute(@NotNull List<String> args) {
      if (args.isEmpty()) {
         PluginManager.INSTANCE.reload();
         return CommandResult.OK;
      } else {
         return CommandResult.WRONG_USAGE;
      }
   }
}
