package si.seraph.mod.command;

import java.util.List;
import java.util.Locale;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.EnumChatFormatting;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.api.AccountManager;
import si.seraph.mod.api.ApiClient;
import si.seraph.mod.api.SeraphAuthClient;
import si.seraph.mod.api.SeraphSessionSummary;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.KotlinInterop;

public final class SessionsCommand extends SeraphSubCommand {
   @NotNull
   public static final SessionsCommand INSTANCE = new SessionsCommand();

   private SessionsCommand() {
      super("sessions", null, "<list|signout-others>", false, "See and sign out the devices on your account", 10, null);
   }

   @NotNull
   @Override
   public CommandResult execute(@NotNull List<String> args) {
      if (ApiClient.INSTANCE.getSeraphSession() == null) {
         ChatUtil.sendMessage(EnumChatFormatting.YELLOW + "This game is not signed in. Run /seraph login first.");
         return CommandResult.OK;
      } else {
         String actionArgument;
         label22: {
            actionArgument = CollectionsKt.firstOrNull(args);
            if (actionArgument != null) {
               actionArgument = actionArgument.toLowerCase(Locale.ROOT);
               if (actionArgument != null) {
                  break label22;
               }
            }

            actionArgument = "list";
         }

         String action = actionArgument;
         CommandResult commandResult;
         if (Intrinsics.areEqual(action, "list")) {
            this.runWithAccessToken(
               "Seraph-Sessions",
               accessToken -> {
                  List sessions = SeraphAuthClient.INSTANCE.listSessions(accessToken);
                  if (sessions.isEmpty()) {
                     ChatUtil.sendMessage(EnumChatFormatting.GRAY + "Nothing is signed in.");
                     return Unit.INSTANCE;
                  } else {
                     ChatUtil.sendMessage(EnumChatFormatting.GRAY + "Devices signed in to your account:");

                     for (SeraphSessionSummary seraphSessionSummary : (Iterable<SeraphSessionSummary>)sessions) {
                        String currentMarker = seraphSessionSummary.isCurrent() ? "" + ' ' + EnumChatFormatting.DARK_GRAY + "(this game)" : "";
                        ChatUtil.sendMessage(
                           EnumChatFormatting.GRAY
                              + " - "
                              + EnumChatFormatting.WHITE
                              + seraphSessionSummary.getClientName()
                              + ' '
                              + EnumChatFormatting.GRAY
                              + seraphSessionSummary.getDeviceLabel()
                              + currentMarker
                        );
                     }

                     ChatUtil.sendMessage(
                        EnumChatFormatting.DARK_GRAY + "Sign one out at " + AccountManager.INSTANCE.getManageUrl() + ", or use /seraph sessions signout-others."
                     );
                     return Unit.INSTANCE;
                  }
               }
            );
            commandResult = CommandResult.OK;
         } else if (Intrinsics.areEqual(action, "signout-others")) {
            this.runWithAccessToken("Seraph-SessionsRevoke", accessToken -> {
               SeraphAuthClient.INSTANCE.signOutOtherSessions(accessToken);
               ChatUtil.sendMessage(EnumChatFormatting.GREEN + "Every other device has been signed out.");
               return Unit.INSTANCE;
            });
            commandResult = CommandResult.OK;
         } else {
            commandResult = CommandResult.WRONG_USAGE;
         }

         return commandResult;
      }
   }

   @Nullable
   @Override
   public List<String> tabComplete(@NotNull List<String> args) {
      List completions;
      if (args.size() <= 1) {
         String[] actions = new String[]{"list", "signout-others"};
         completions = TabCompletion.filterByPrefix(args, CollectionsKt.listOf(actions));
      } else {
         completions = null;
      }

      return completions;
   }

   private final void runWithAccessToken(String threadName, Function1<? super String, Unit> callback) {
      Thread thread = new Thread(() -> {
         Object result;
         try {
            callback.invoke(ApiClient.INSTANCE.getAccessToken());
            result = KotlinInterop.constructResult(Unit.INSTANCE);
         } catch (Throwable throwable) {
            result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
         }

         Throwable failure = KotlinInterop.exceptionOrNullResult(result);
         if (failure != null) {
            SeraphInitializer.getLogger().error("Seraph session command failed: " + failure.getMessage());
            StringBuilder stringBuilder = new StringBuilder().append(EnumChatFormatting.RED);
            String errorMessage = failure.getMessage();
            if (errorMessage == null) {
               errorMessage = "That did not work. Try again in a moment.";
            }

            ChatUtil.sendMessage(stringBuilder.append(errorMessage).toString());
         }
      }, threadName);
      thread.setDaemon(true);
      thread.start();
   }
}
