package si.seraph.mod.command;

import java.util.List;
import java.util.UUID;

import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.text.StringsKt;
import net.minecraft.client.Minecraft;
import net.minecraft.util.EnumChatFormatting;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.api.ApiClient;
import si.seraph.mod.api.ApiException;
import si.seraph.mod.api.BlacklistCategories;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.KotlinDefaults;

public final class FastReportCommand extends SeraphSubCommand {
   @NotNull
   public static final FastReportCommand INSTANCE = new FastReportCommand();

   private FastReportCommand() {
      super("fastreport", "fr", "<player> <flag?>", true, "Quick report a player", null);
   }

   @Nullable
   @Override
   public List<String> tabComplete(@NotNull List<String> args) {
      List completions;
      switch (args.size()) {
         case 1:
            completions = TabCompletion.filterByPrefix(args, ChatUtil.getOtherPlayerNames());
            break;
         case 2:
            completions = TabCompletion.filterByPrefix(args, BlacklistCategories.INSTANCE.getCategoryInputs());
            break;
         default:
            completions = null;
      }

      return completions;
   }

   @NotNull
   @Override
   public CommandResult execute(@NotNull List<String> args) {
      if (args.isEmpty()) {
         return CommandResult.WRONG_USAGE;
      } else {
         Seraph.INSTANCE
            .getExecutorService()
            .submit(
               () -> {
                  boolean isAsync = false;
                  ObjectRef objectRef = new ObjectRef();

                  try {
                     String nameOrId = KotlinDefaults.replace(
                        StringsKt.trim(EnumChatFormatting.getTextWithoutFormattingCodes(CollectionsKt.getOrNull(args, 0))).toString(), "§r", "", false, 4, null
                     );
                     Minecraft.getMinecraft().thePlayer.sendChatMessage("/wdr " + nameOrId + " cheating");
                     Pair foundPlayer = ApiClient.INSTANCE.resolveProfile(nameOrId);
                     if (foundPlayer == null) {
                        objectRef.element = ("Could not find a player with the name \"" + CollectionsKt.getOrNull(args, 0) + '"');
                        return;
                     }

                     Pair playerPair = foundPlayer;
                     String playerName = (String)playerPair.component1();
                     UUID uUID = (UUID)playerPair.component2();
                     if (args.size() <= 1 || !Intrinsics.areEqual(CollectionsKt.getOrNull(args, 1), "-nick")) {
                        String categoryArgument = CollectionsKt.getOrNull(args, 1);
                        if (categoryArgument == null) {
                           return;
                        }

                        String input = categoryArgument;
                        String reportType = BlacklistCategories.INSTANCE.resolveCategory(input);
                        CharSequence joinedReason = KotlinDefaults.joinToString(CollectionsKt.drop(args, 2), ", ", null, null, 0, null, null, 62, null);
                        String reason = (String)(joinedReason.length() == 0 ? null : joinedReason);

                        try {
                           ApiClient.INSTANCE.reportPlayer(uUID, reportType, reason);
                        } catch (ApiException apiException) {
                           objectRef.element = ("Failed to blacklist " + playerName + ": " + apiException.getMessage());
                           return;
                        }

                        objectRef.element = ("Successfully blacklisted " + playerName);
                        return;
                     }
                  } catch (Throwable throwable) {
                     objectRef.element = ("Error: " + throwable.getMessage());
                     SeraphInitializer.getLogger().error(throwable);
                     return;
                  } finally {
                     if (objectRef.element != null) {
                        Minecraft.getMinecraft().addScheduledTask(() -> ChatUtil.sendMessage((String)objectRef.element));
                     }
                  }
               }
            );
         return CommandResult.OK;
      }
   }
}
