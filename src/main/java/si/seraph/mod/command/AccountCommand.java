package si.seraph.mod.command;

import java.util.List;

import kotlin.ResultKt;
import kotlin.Unit;
import net.minecraft.event.ClickEvent.Action;
import net.minecraft.util.EnumChatFormatting;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.Sys;

import si.seraph.mod.api.AccountManager;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.ClickableTextBuilder;
import si.seraph.mod.util.ComponentBuilder;
import si.seraph.mod.util.KotlinInterop;

public final class AccountCommand extends SeraphSubCommand {
   @NotNull
   public static final AccountCommand INSTANCE = new AccountCommand();

   private AccountCommand() {
      super("account", null, null, false, "Open your Seraph account", 14, null);
   }

   @NotNull
   @Override
   public CommandResult execute(@NotNull List<String> args) {
      String value = AccountManager.INSTANCE.getManageUrl();
      ComponentBuilder componentBuilder = new ComponentBuilder();
      ComponentBuilder.append$default(componentBuilder, "Your devices and keys are managed at ", EnumChatFormatting.GRAY, false, null, 12, null);
      ComponentBuilder.append$default(componentBuilder, value, EnumChatFormatting.AQUA, false, textScope -> {
         ((ClickableTextBuilder)textScope).onClick(Action.OPEN_URL, value);
         ((ClickableTextBuilder)textScope).hoverText(EnumChatFormatting.YELLOW + "Click to open your Seraph account");
         return Unit.INSTANCE;
      }, 4, null);
      ChatUtil.sendComponent(componentBuilder.getIChatComponent());

      try {
         KotlinInterop.constructResult(Sys.openURL(value));
      } catch (Throwable throwable) {
         KotlinInterop.constructResult(ResultKt.createFailure(throwable));
      }

      return CommandResult.OK;
   }
}
