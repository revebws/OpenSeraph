package si.seraph.mod.command;

import java.util.List;

import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.overlay.PlayerData;
import si.seraph.mod.util.ChatUtil;

public final class RemovePlayerCommand extends SeraphSubCommand {
   @NotNull
   public static final RemovePlayerCommand INSTANCE = new RemovePlayerCommand();

   private RemovePlayerCommand() {
      super("remove", "sremove", "<player>", false, "Remove a player from the overlay", 8, null);
   }

   @NotNull
   @Override
   public CommandResult execute(@NotNull List<String> args) {
      String nameArgument = CollectionsKt.singleOrNull(args);
      if (nameArgument == null) {
         return CommandResult.WRONG_USAGE;
      } else {
         String name = nameArgument;
         PlayerData playerData = Seraph.INSTANCE.getOverlayManager().removeManualPlayer(name);
         if (playerData == null) {
            ChatUtil.sendMessage("No player named \"" + name + '"');
         } else {
            ChatUtil.sendMessage("Removed " + playerData.getName());
         }

         return CommandResult.OK;
      }
   }

   @Nullable
   @Override
   public List<String> tabComplete(@NotNull List<String> args) {
      return args.size() != 1 ? null : TabCompletion.filterByPrefix(args, Seraph.INSTANCE.getOverlayManager().getManualPlayerNames());
   }
}
