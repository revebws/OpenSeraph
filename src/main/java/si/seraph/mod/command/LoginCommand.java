package si.seraph.mod.command;

import java.util.List;

import net.minecraft.util.EnumChatFormatting;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.api.ApiClient;
import si.seraph.mod.api.DeviceLoginManager;
import si.seraph.mod.util.ChatUtil;

public final class LoginCommand extends SeraphSubCommand {
   @NotNull
   public static final LoginCommand INSTANCE = new LoginCommand();

   private LoginCommand() {
      super("login", null, null, false, "Sign this game in to your Seraph account", 14, null);
   }

   @NotNull
   @Override
   public CommandResult execute(@NotNull List<String> args) {
      if (ApiClient.INSTANCE.getSeraphSession() != null) {
         ChatUtil.sendMessage(EnumChatFormatting.YELLOW + "This game is already signed in. Use /seraph logout first to switch account.");
         return CommandResult.OK;
      } else {
         DeviceLoginManager.INSTANCE.startLogin();
         return CommandResult.OK;
      }
   }
}
