package si.seraph.mod.command;

import java.util.List;

import kotlin.ResultKt;
import kotlin.Unit;
import net.minecraft.util.EnumChatFormatting;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.api.ApiClient;
import si.seraph.mod.api.SeraphAuthClient;
import si.seraph.mod.api.SeraphSession;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.KotlinInterop;

public final class LogoutCommand extends SeraphSubCommand {
   @NotNull
   public static final LogoutCommand INSTANCE = new LogoutCommand();

   private LogoutCommand() {
      super("logout", null, null, false, "Sign this game out of your Seraph account", 14, null);
   }

   @NotNull
   @Override
   public CommandResult execute(@NotNull List<String> args) {
      SeraphSession seraphSession = ApiClient.INSTANCE.getSeraphSession();
      if (seraphSession == null) {
         ChatUtil.sendMessage(EnumChatFormatting.YELLOW + "This game is not signed in.");
         return CommandResult.OK;
      } else {
         Thread thread = new Thread(
            () -> {
               Object result;
               try {
                  SeraphAuthClient.INSTANCE.revokeToken(seraphSession.getRefreshToken());
                  result = KotlinInterop.constructResult(Unit.INSTANCE);
               } catch (Throwable throwable) {
                  result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
               }

               Throwable revokeError = KotlinInterop.exceptionOrNullResult(result);
               if (revokeError != null) {
                  SeraphInitializer.getLogger().error("Could not retire the session on the server: " + revokeError.getMessage());
               }

               SeraphAuthClient.INSTANCE.clearSession();
               ApiClient.INSTANCE.setSeraphSession(null);
               ChatUtil.sendMessage(
                  EnumChatFormatting.GREEN + "Signed out. Run " + EnumChatFormatting.YELLOW + "/seraph login" + EnumChatFormatting.GREEN + " to sign in again."
               );
            },
            "Seraph-Logout"
         );
         thread.setDaemon(true);
         thread.start();
         return CommandResult.OK;
      }
   }
}
