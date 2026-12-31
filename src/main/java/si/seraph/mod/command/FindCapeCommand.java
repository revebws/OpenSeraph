package si.seraph.mod.command;

import java.util.List;

import kotlin.Pair;
import kotlin.jvm.internal.Ref.ObjectRef;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.api.ApiClient;
import si.seraph.mod.util.ChatUtil;

public final class FindCapeCommand extends SeraphSubCommand {
   @NotNull
   public static final FindCapeCommand INSTANCE = new FindCapeCommand();

   private FindCapeCommand() {
      super("findcape", null, "<player>", true, null, 16, null);
   }

   @NotNull
   @Override
   public CommandResult execute(@NotNull List<String> args) {
      if (args.size() != 1) {
         return CommandResult.WRONG_USAGE;
      } else {
         Seraph.INSTANCE
            .getExecutorService()
            .submit(
               () -> {
                  boolean isAsync = true;
                  ObjectRef objectRef = new ObjectRef();

                  try {
                     Pair profile = ApiClient.INSTANCE.resolveProfile(args.get(0));
                     if (profile != null) {
                        String name = (String)profile.component1();
                        objectRef.element = (ApiClient.INSTANCE.hasOptifineCape(name)
                           ? "§b" + name + " §r§fhas an §r§dOptifine §r§fcape!"
                           : "§b" + name + " §r§flikely has no cape.");
                        return;
                     }

                     objectRef.element = ("§b\"" + args.get(0) + "\" §r§fdoes not exist!");
                  } catch (Throwable throwable) {
                     objectRef.element = ("Error: " + throwable.getMessage());
                     SeraphInitializer.getLogger().error(throwable);
                     return;
                  } finally {
                     if (objectRef.element != null) {
                        ChatUtil.getMinecraft().addScheduledTask(() -> ChatUtil.sendMessage((String)objectRef.element));
                     }
                  }
               }
            );
         return CommandResult.OK;
      }
   }
}
