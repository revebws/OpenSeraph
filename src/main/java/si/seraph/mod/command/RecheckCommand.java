package si.seraph.mod.command;

import java.util.List;

import net.hypixel.data.type.GameType;
import net.hypixel.data.type.ServerType;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.util.ChatUtil;

public final class RecheckCommand extends SeraphSubCommand {
   @NotNull
   public static final RecheckCommand INSTANCE = new RecheckCommand();

   private RecheckCommand() {
      super("recheck", "srecheck", null, true, "Refetch player data for all players in tab", 4, null);
   }

   @NotNull
   @Override
   public CommandResult execute(@NotNull List<String> args) {
      if (!args.isEmpty()) {
         return CommandResult.WRONG_USAGE;
      } else {
         ServerType serverType = Seraph.INSTANCE.getGameModeInfo().getServerType();
         if (serverType != GameType.BEDWARS && serverType != GameType.SKYWARS && serverType != GameType.DUELS) {
            return CommandResult.WRONG_USAGE;
         } else {
            int playerCount = Seraph.INSTANCE.getOverlayManager().getTrackedPlayers().size();
            Seraph.INSTANCE.getOverlayManager().clearPlayers();
            Seraph.INSTANCE.getSeraphWebSocketClient().clearCaches();
            ChatUtil.sendMessage("Rechecking " + playerCount + " player" + (playerCount != 1 ? "s" : ""));
            return CommandResult.OK;
         }
      }
   }
}
