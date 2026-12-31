package si.seraph.mod.command;

import java.util.List;

import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.Sys;

import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.api.AccountManager;
import si.seraph.mod.api.ApiClient;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.KotlinInterop;

public final class ApiKeyCommand extends SeraphSubCommand {
   @NotNull
   public static final ApiKeyCommand INSTANCE = new ApiKeyCommand();

   private ApiKeyCommand() {
      super("apikey", "sapikey", "<value?>", false, "Set the Hypixel API key", 8, null);
   }

   @NotNull
   @Override
   public CommandResult execute(@NotNull List<String> args) {
      if (args.isEmpty()) {
         StringBuilder stringBuilder = new StringBuilder();
         stringBuilder.append("1. Go to https://developer.hypixel.net/").append('\n');
         stringBuilder.append("2. Click on \"Get API Key\"").append('\n');
         stringBuilder.append("3. Run \"/seraph apikey <key>\"").append('\n');
         stringBuilder.append("It is kept on your Seraph account, so every install you sign in picks it up.").append('\n');
         String message = stringBuilder.toString();
         ChatUtil.sendMessage(message);
         Sys.openURL("https://developer.hypixel.net/");
         return CommandResult.OK;
      } else {
         String keyArgument = CollectionsKt.singleOrNull(args);
         if (keyArgument == null) {
            return CommandResult.WRONG_USAGE;
         } else {
            String hypixelApiKey = keyArgument;
            AccountManager.INSTANCE.applyHypixelApiKey(hypixelApiKey);
            ChatUtil.sendMessage("Hypixel API key updated.");
            Thread thread = new Thread(() -> {
               Object result;
               try {
                  result = KotlinInterop.constructResult(AccountManager.INSTANCE.uploadHypixelApiKey(ApiClient.INSTANCE.getAccessToken(), hypixelApiKey));
               } catch (Throwable throwable) {
                  result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
               }

               if (KotlinInterop.isSuccessResult(result)) {
                  ChatUtil.sendMessage("Saved to your Seraph account.");
               }

               Throwable saveError = KotlinInterop.exceptionOrNullResult(result);
               if (saveError != null) {
                  SeraphInitializer.getLogger().error("Could not save the Hypixel key to the account: " + saveError.getMessage());
                  StringBuilder stringBuilder = new StringBuilder().append("Saved on this install only: ");
                  String errorMessage = saveError.getMessage();
                  if (errorMessage == null) {
                     errorMessage = "your account could not be reached";
                  }

                  ChatUtil.sendMessage(stringBuilder.append(errorMessage).toString());
               }
            }, "Seraph-ApiKey");
            thread.setDaemon(true);
            thread.start();
            return CommandResult.OK;
         }
      }
   }
}
