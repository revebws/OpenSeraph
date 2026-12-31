package si.seraph.mod.util;

import java.util.Arrays;
import java.util.List;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiIngame;
import net.minecraft.client.gui.GuiNewChat;
import net.minecraft.event.ClickEvent.Action;
import net.minecraft.event.ClickEvent;
import net.minecraft.event.HoverEvent;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatStyle;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PaginationUtil {
   @NotNull
   public static final IChatComponent buildComponent(@NotNull Function1<? super ComponentBuilder, Unit> block) {
      ComponentBuilder componentBuilder = new ComponentBuilder();
      block.invoke(componentBuilder);
      return componentBuilder.getIChatComponent();
   }

   @NotNull
   public static final IChatComponent linkifyToken(@NotNull String message, @NotNull String token, @NotNull String url) {
      int tokenIndex = KotlinDefaults.indexOf(message, token, 0, false, 6, null);
      if (tokenIndex < 0) {
         return new ChatComponentText(message);
      } else {
         ChatComponentText chatComponentText = new ChatComponentText(message.substring(0, tokenIndex));
         chatComponentText.appendSibling(
            new ChatComponentText(token)
               .setChatStyle(
                  new ChatStyle()
                     .setColor(EnumChatFormatting.AQUA)
                     .setUnderlined(true)
                     .setChatClickEvent(new ClickEvent(Action.OPEN_URL, url))
                     .setChatHoverEvent(
                        new HoverEvent(net.minecraft.event.HoverEvent.Action.SHOW_TEXT, new ChatComponentText(EnumChatFormatting.GRAY + "Open " + url))
                     )
               )
         );
         chatComponentText.appendText(message.substring(tokenIndex + token.length()));
         return chatComponentText;
      }
   }

   public static final <T> void sendPaginated(
      @NotNull List<? extends T> items,
      int requestedPage,
      int pageSize,
      @Nullable String title,
      @NotNull String commandPattern,
      int chatLineId,
      @NotNull Function2<? super ComponentBuilder, ? super T, Unit> renderItem
   ) {
      int totalPages = Math.max(1, (items.size() + pageSize - 1) / pageSize);
      int currentPage = RangesKt.coerceIn(requestedPage, 1, totalPages);
      int startIndex = (currentPage - 1) * pageSize;
      List pageItems = items.subList(startIndex, Math.min(startIndex + pageSize, items.size()));
      ComponentBuilder componentBuilder = new ComponentBuilder();
      ComponentBuilder pageBuilder = componentBuilder;
      ComponentBuilder.appendSeparator$default(componentBuilder, null, 1, null);
      if (title != null) {
         componentBuilder.getComponentBuilder();
         ComponentBuilder.append$default(componentBuilder, ' ' + title, ChatUtil.accentColor(), false, null, 12, null);
         componentBuilder.getComponentBuilder();
         ComponentBuilder.appendSeparator$default(componentBuilder, null, 1, null);
      }

      componentBuilder.getComponentBuilder();

      for (Object item : pageItems) {
         ((Function2)renderItem).invoke(pageBuilder, item);
         pageBuilder.getComponentBuilder();
      }

      ComponentBuilder.appendSeparator$default(pageBuilder, null, 1, null);
      pageBuilder.getComponentBuilder();
      ComponentBuilder.append$default(pageBuilder, " ", null, false, null, 14, null);
      if (currentPage > 1) {
         ComponentBuilder.append$default(pageBuilder, "<< ", ChatUtil.primaryColor(), false, textScope -> {
            Action action = Action.RUN_COMMAND;
            Object[] commandArgs = new Object[]{currentPage - 1};
            ((ClickableTextBuilder)textScope).onClick(action, String.format(commandPattern, Arrays.copyOf(commandArgs, commandArgs.length)));
            ((ClickableTextBuilder)textScope).hoverText(EnumChatFormatting.YELLOW + "Go to page " + (currentPage - 1));
            return Unit.INSTANCE;
         }, 4, null);
      } else {
         ComponentBuilder.append$default(pageBuilder, "<< ", EnumChatFormatting.DARK_GRAY, false, null, 12, null);
      }

      ComponentBuilder.append$default(pageBuilder, "| ", EnumChatFormatting.GRAY, false, null, 12, null);
      int pageNumber = 1;
      if (pageNumber <= totalPages) {
         while (true) {
            int page = pageNumber;
            if (pageNumber == currentPage) {
               pageBuilder.append("" + '[' + pageNumber + "] ", EnumChatFormatting.WHITE, true, textScope -> {
                  textScope.hoverText(EnumChatFormatting.GRAY + "Current page");
                  return Unit.INSTANCE;
               });
            } else {
               ComponentBuilder.append$default(pageBuilder, "" + '[' + pageNumber + "] ", EnumChatFormatting.GRAY, false, textScope -> {
                  Action action = Action.RUN_COMMAND;
                  Object[] commandArgs = new Object[]{page};
                  ((ClickableTextBuilder)textScope).onClick(action, String.format(commandPattern, Arrays.copyOf(commandArgs, commandArgs.length)));
                  ((ClickableTextBuilder)textScope).hoverText(EnumChatFormatting.YELLOW + "Go to page " + page);
                  return Unit.INSTANCE;
               }, 4, null);
            }

            if (pageNumber == totalPages) {
               break;
            }

            pageNumber++;
         }
      }

      ComponentBuilder.append$default(pageBuilder, "| ", EnumChatFormatting.GRAY, false, null, 12, null);
      if (currentPage < totalPages) {
         ComponentBuilder.append$default(pageBuilder, ">>", ChatUtil.primaryColor(), false, textScope -> {
            Action action = Action.RUN_COMMAND;
            Object[] commandArgs = new Object[]{currentPage + 1};
            ((ClickableTextBuilder)textScope).onClick(action, String.format(commandPattern, Arrays.copyOf(commandArgs, commandArgs.length)));
            ((ClickableTextBuilder)textScope).hoverText(EnumChatFormatting.YELLOW + "Go to page " + (currentPage + 1));
            return Unit.INSTANCE;
         }, 4, null);
      } else {
         ComponentBuilder.append$default(pageBuilder, ">>", EnumChatFormatting.DARK_GRAY, false, null, 12, null);
      }

      IChatComponent iChatComponent = componentBuilder.getIChatComponent();
      if (chatLineId != 0) {
         GuiIngame guiIngame = ChatUtil.getMinecraft().ingameGUI;
         if (guiIngame != null) {
            GuiNewChat guiNewChat = guiIngame.getChatGUI();
            if (guiNewChat != null) {
               guiNewChat.printChatMessageWithOptionalDeletion(iChatComponent, chatLineId);
            }
         }
      } else {
         EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
         if (entityPlayerSP != null) {
            entityPlayerSP.addChatMessage(iChatComponent);
         }
      }
   }

}
