package si.seraph.mod.command;

import java.util.List;

import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.util.ChatUtil;

public final class ClearPlayersCommand extends SeraphSubCommand {
   @NotNull
   public static final ClearPlayersCommand INSTANCE = new ClearPlayersCommand();

   private ClearPlayersCommand() {
      super("clear", "sclear", null, false, "Clear all added players", 12, null);
   }

   @NotNull
   @Override
   public CommandResult execute(@NotNull List<String> args) {
      int removedCount = Seraph.INSTANCE.getOverlayManager().clearManualPlayers();
      if (removedCount == 0) {
         ChatUtil.sendMessage("No players to clear");
      } else {
         ChatUtil.sendMessage("Removed " + removedCount + " player" + (removedCount > 1 ? "s" : ""));
      }

      return CommandResult.OK;
   }
}
