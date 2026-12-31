package si.seraph.mod.command;

import java.util.ArrayList;
import java.util.List;

import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import net.minecraft.event.ClickEvent.Action;
import net.minecraft.util.EnumChatFormatting;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.util.BuildInfoLoader;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.ClickableTextBuilder;
import si.seraph.mod.util.ComponentBuilder;
import si.seraph.mod.util.PaginationUtil;

final class HelpCommand extends SeraphSubCommand {
   @NotNull
   public static final HelpCommand INSTANCE = new HelpCommand();

   private HelpCommand() {
      super("help", null, null, false, "Show this help menu", 14, null);
   }

   @NotNull
   @Override
   public CommandResult execute(@NotNull List<String> args) {
      int parsedPage;
      label31: {
         String pageArgument = CollectionsKt.firstOrNull(args);
         if (pageArgument != null) {
            Integer pageNumber = StringsKt.toIntOrNull(pageArgument);
            if (pageNumber != null) {
               parsedPage = pageNumber;
               break label31;
            }
         }

         parsedPage = 1;
      }

      int page = parsedPage;
      Iterable iterable = TabCompletion.getAllSubCommands();
      ArrayList visibleCommands = new ArrayList();

      for (Object element : iterable) {
         SeraphSubCommand seraphSubCommand = (SeraphSubCommand)element;
         if (!seraphSubCommand.isHidden() && seraphSubCommand.getName() != null) {
            visibleCommands.add(element);
         }
      }

      List items = visibleCommands;
      String version = BuildInfoLoader.getBuildInfo().getFullVersion();
      PaginationUtil.sendPaginated(items, page, 7, "Seraph Commands (v" + version + ')', "/seraph help %d", 72913, (sendPaginatedMessageScope, cmd) -> {
         String usageSuffix;
         StringBuilder commandBuilder;
         label19: {
            commandBuilder = new StringBuilder().append("/seraph ").append(((SeraphSubCommand)cmd).getName());
            usageSuffix = ((SeraphSubCommand)cmd).getUsage();
            if (usageSuffix != null) {
               String usage = usageSuffix;
               StringBuilder stringBuilder = commandBuilder;
               usageSuffix = ' ' + usage;
               commandBuilder = stringBuilder;
               if (usageSuffix != null) {
                  break label19;
               }
            }

            usageSuffix = "";
         }

         String commandLine = commandBuilder.append(usageSuffix).toString();
         ComponentBuilder.append$default(sendPaginatedMessageScope, "  /seraph " + ((SeraphSubCommand)cmd).getName(), ChatUtil.primaryColor(), false, textScope -> {
            ((ClickableTextBuilder)textScope).onClick(Action.SUGGEST_COMMAND, "/seraph " + ((SeraphSubCommand)cmd).getName() + ' ');
            StringBuilder hoverText = new StringBuilder().append(EnumChatFormatting.YELLOW).append(commandLine).append('\n').append(EnumChatFormatting.GRAY);
            String description = ((SeraphSubCommand)cmd).getDescription();
            if (description == null) {
               description = "No description";
            }

            ((ClickableTextBuilder)textScope).hoverText(hoverText.append(description).append('\n').append(EnumChatFormatting.DARK_GRAY).append("Click to insert command").toString());
            return Unit.INSTANCE;
         }, 4, null);
         if (((SeraphSubCommand)cmd).getUsage() != null) {
            ComponentBuilder.append$default(sendPaginatedMessageScope, ' ' + ((SeraphSubCommand)cmd).getUsage(), EnumChatFormatting.GRAY, false, null, 12, null);
         }

         if (((SeraphSubCommand)cmd).getDescription() != null) {
            ComponentBuilder.append$default(sendPaginatedMessageScope, " - " + ((SeraphSubCommand)cmd).getDescription(), EnumChatFormatting.DARK_GRAY, false, null, 12, null);
         }

         return Unit.INSTANCE;
      });
      return CommandResult.OK;
   }
}
