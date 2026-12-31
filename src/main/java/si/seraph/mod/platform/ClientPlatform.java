package si.seraph.mod.platform;

import net.minecraft.command.CommandHandler;
import org.jetbrains.annotations.NotNull;

public interface ClientPlatform {
   @NotNull
   CommandHandler getCommandHandler();

   @NotNull
   ClientType getClientType();

   @NotNull
   Void exitSilently(@NotNull Throwable cause);

   @NotNull
   Void failInitialization(@NotNull Throwable cause);

   @NotNull
   Void crashWithMessage(@NotNull Throwable cause, @NotNull String userFriendlyMessage);
}
