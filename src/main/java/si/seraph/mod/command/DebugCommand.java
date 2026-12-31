package si.seraph.mod.command;

import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.List;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KFunction;
import lombok.SneakyThrows;
import net.minecraft.event.ClickEvent.Action;
import net.minecraft.event.ClickEvent;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatStyle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.KotlinDefaults;

public final class DebugCommand extends SeraphSubCommand {
   @NotNull
   public static final DebugCommand INSTANCE = new DebugCommand();

   private DebugCommand() {
      super(
         "debug",
         null,
         '(' + KotlinDefaults.joinToString(DebugActions.getActions().keySet(), "|", null, null, 0, null, null, 62, null) + ") <args>...",
         true,
         null,
         18,
         null
      );
   }

   @NotNull
   @SneakyThrows
   public final CommandResult dumpConfig(@NotNull List<String> args) {
      Path path = Files.createTempFile("seraph", ".txt");
      KotlinDefaults.writeText(path, Seraph.INSTANCE.getSettingsView().toString(), null, new OpenOption[0], 2, null);
      ChatComponentText chatComponentText = new ChatComponentText(path.toAbsolutePath().toString());
      boolean applyStyle = false;
      ChatStyle chatStyle = new ChatStyle();
      chatStyle.setUnderlined(true);
      chatStyle.setChatClickEvent(new ClickEvent(Action.OPEN_FILE, path.toAbsolutePath().toString()));
      chatComponentText.setChatStyle(chatStyle);
      ChatUtil.sendComponent(chatComponentText);
      return CommandResult.OK;
   }

   @NotNull
   @Override
   public CommandResult execute(@NotNull List<String> args) {
      KFunction action = (KFunction)DebugActions.getActions().get(CollectionsKt.firstOrNull(args));
      if (action == null) {
         return CommandResult.WRONG_USAGE;
      } else {
         KFunction kFunction = action;
         return (CommandResult)((Function1)kFunction).invoke(CollectionsKt.drop(args, 1));
      }
   }

   @Nullable
   @Override
   public List<String> tabComplete(@NotNull List<String> args) {
      return args.size() == 1 ? TabCompletion.filterByPrefix(args, DebugActions.getActions().keySet()) : null;
   }
}
