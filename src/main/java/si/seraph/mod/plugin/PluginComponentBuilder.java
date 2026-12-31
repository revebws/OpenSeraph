package si.seraph.mod.plugin;

import java.util.Locale;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.event.ClickEvent;
import net.minecraft.event.HoverEvent.Action;
import net.minecraft.event.HoverEvent;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatStyle;
import net.minecraft.util.EnumChatFormatting;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.mozilla.javascript.Context;

public final class PluginComponentBuilder {
   @NotNull
   private final ChatComponentText chatComponentText = new ChatComponentText("");
   @NotNull
   private ChatComponentText currentPart = new ChatComponentText("");
   @NotNull
   private ChatStyle chatStyle = new ChatStyle();

   @NotNull
   public final PluginComponentBuilder text(@Nullable Object content) {
      this.flushCurrentPart();
      String contentText = Context.toString(content);
      this.currentPart = new ChatComponentText(contentText);
      return this;
   }

   @NotNull
   public final PluginComponentBuilder color(@NotNull String colorChar) {
      EnumChatFormatting[] enumChatFormattings = EnumChatFormatting.values();
      int i = 0;
      int formattingCount = enumChatFormattings.length;

      EnumChatFormatting matchedFormatting;
      while (true) {
         if (i >= formattingCount) {
            matchedFormatting = null;
            break;
         }

         EnumChatFormatting formatting = enumChatFormattings[i];
         if (Intrinsics.areEqual(formatting.getFriendlyName(), colorChar.toLowerCase(Locale.ROOT))
            || Intrinsics.areEqual(formatting.toString(), '§' + colorChar.toLowerCase(Locale.ROOT))) {
            matchedFormatting = formatting;
            break;
         }

         i++;
      }

      EnumChatFormatting enumChatFormatting = matchedFormatting;
      this.chatStyle.setColor(enumChatFormatting);
      return this;
   }

   @NotNull
   public final PluginComponentBuilder bold() {
      this.chatStyle.setBold(true);
      return this;
   }

   @NotNull
   public final PluginComponentBuilder italic() {
      this.chatStyle.setItalic(true);
      return this;
   }

   @NotNull
   public final PluginComponentBuilder underline() {
      this.chatStyle.setUnderlined(true);
      return this;
   }

   @NotNull
   public final PluginComponentBuilder strikethrough() {
      this.chatStyle.setStrikethrough(true);
      return this;
   }

   @NotNull
   public final PluginComponentBuilder hoverText(@Nullable Object content) {
      String hoverString = Context.toString(content);
      this.chatStyle.setChatHoverEvent(new HoverEvent(Action.SHOW_TEXT, new ChatComponentText(hoverString)));
      return this;
   }

   @NotNull
   public final PluginComponentBuilder clickCommand(@NotNull String command) {
      this.chatStyle.setChatClickEvent(new ClickEvent(net.minecraft.event.ClickEvent.Action.RUN_COMMAND, command));
      return this;
   }

   @NotNull
   public final PluginComponentBuilder clickUrl(@NotNull String url) {
      this.chatStyle.setChatClickEvent(new ClickEvent(net.minecraft.event.ClickEvent.Action.OPEN_URL, url));
      return this;
   }

   @NotNull
   public final PluginComponentBuilder clickSuggest(@NotNull String suggestion) {
      this.chatStyle.setChatClickEvent(new ClickEvent(net.minecraft.event.ClickEvent.Action.SUGGEST_COMMAND, suggestion));
      return this;
   }

   @NotNull
   public final ChatComponentText build() {
      this.flushCurrentPart();
      return this.chatComponentText;
   }

   private final void flushCurrentPart() {
      if (this.currentPart.getUnformattedTextForChat().length() > 0) {
         this.currentPart.setChatStyle(this.chatStyle);
         this.chatComponentText.appendSibling(this.currentPart);
         this.currentPart = new ChatComponentText("");
         this.chatStyle = new ChatStyle();
      }
   }
}
