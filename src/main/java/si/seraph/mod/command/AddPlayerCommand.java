package si.seraph.mod.command;

import java.util.List;
import java.util.UUID;

import kotlin.Pair;
import kotlin.ResultKt;
import net.minecraft.client.Minecraft;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.api.ApiClient;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.KotlinInterop;

public final class AddPlayerCommand extends SeraphSubCommand {
   @NotNull
   public static final AddPlayerCommand INSTANCE = new AddPlayerCommand();

   private AddPlayerCommand() {
      super("add", "sadd", "<player>", false, "Add a player to the overlay", 8, null);
   }

   @NotNull
   @Override
   public CommandResult execute(@NotNull List<String> args) {
      if (args.size() != 1) {
         return CommandResult.WRONG_USAGE;
      } else if (Seraph.INSTANCE.getOverlayManager().isManualPlayer(args.get(0))) {
         ChatUtil.sendMessage(args.get(0) + " is already added");
         return CommandResult.OK;
      } else {
         Seraph.INSTANCE.getExecutorService().submit(() -> {
            Object lookup;
            try {
               lookup = KotlinInterop.constructResult(ApiClient.INSTANCE.resolveProfile(args.get(0)));
            } catch (Throwable throwable) {
               lookup = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
            }

            Object result = lookup;
            Minecraft.getMinecraft().addScheduledTask(() -> {
               Throwable throwable = KotlinInterop.exceptionOrNullResult(result);
               if (throwable == null) {
                  Pair foundPlayer = (Pair)result;
                  if ((Pair)result == null) {
                     ChatUtil.sendMessage("Could not find a player with the name \"" + args.get(0) + '"');
                  } else {
                     Pair playerPair = foundPlayer;
                     String name = (String)playerPair.component1();
                     UUID uUID = (UUID)playerPair.component2();
                     if (Seraph.INSTANCE.getOverlayManager().addManualPlayer(name, uUID)) {
                        ChatUtil.sendMessage("Added " + name);
                     } else {
                        ChatUtil.sendMessage(name + " is already added");
                     }
                  }
               } else {
                  Throwable error = throwable;
                  ChatUtil.sendMessage("Error: " + error.getMessage());
               }
            });
         });
         return CommandResult.OK;
      }
   }

   @Nullable
   @Override
   public List<String> tabComplete(@NotNull List<String> args) {
      return args.size() != 1 ? null : TabCompletion.filterByPrefix(args, ChatUtil.getOtherPlayerNames());
   }
}
