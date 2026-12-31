package si.seraph.mod.command;

import java.util.List;
import java.util.UUID;

import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import net.minecraft.client.Minecraft;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.api.ApiClient;
import si.seraph.mod.api.ApiException;
import si.seraph.mod.api.BlacklistCategories;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.KotlinDefaults;

public final class BlacklistCommand extends SeraphSubCommand {
   @NotNull
   public static final BlacklistCommand INSTANCE = new BlacklistCommand();

   private BlacklistCommand() {
      super("blacklist", "sblacklist", "<player> <report_type> <reason>...", false, "Blacklist a player", 8, null);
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
      if (args.size() < 2) {
         return CommandResult.WRONG_USAGE;
      } else {
         Seraph.INSTANCE.getExecutorService().submit(() -> {
            String response;
            try {
               response = INSTANCE.blacklistPlayer(args);
            } catch (Throwable throwable) {
               SeraphInitializer.getLogger().error(throwable);
               response = "Error: " + throwable.getMessage();
            }

            String message = response;
            Minecraft.getMinecraft().addScheduledTask(() -> ChatUtil.sendMessage(message));
         });
         return CommandResult.OK;
      }
   }

   private final String blacklistPlayer(List<String> args) {
      Pair foundPlayer = ApiClient.INSTANCE.resolveProfile(args.get(0));
      if (foundPlayer == null) {
         return "Could not find a player with the name \"" + args.get(0) + '"';
      } else {
         Pair playerPair = foundPlayer;
         String playerName = (String)playerPair.component1();
         UUID uUID = (UUID)playerPair.component2();

         String response;
         try {
            ApiClient client = ApiClient.INSTANCE;
            UUID id = uUID;
            String reportType = BlacklistCategories.INSTANCE.resolveCategory(args.get(1));
            CharSequence joinedReason = KotlinDefaults.joinToString(CollectionsKt.drop(args, 2), " ", null, null, 0, null, null, 62, null);
            CharSequence reason;
            if (StringsKt.isBlank(joinedReason)) {
               String category = reportType;
               ApiClient apiClient = client;
               Object noReason = null;
               client = apiClient;
               id = uUID;
               reportType = category;
               reason = (CharSequence)noReason;
            } else {
               reason = joinedReason;
            }

            client.reportPlayer(id, reportType, (String)reason);
            response = "Successfully blacklisted " + playerName;
         } catch (ApiException apiException) {
            response = "Failed to blacklist " + playerName + ": " + apiException.getMessage();
         }

         return response;
      }
   }
}
