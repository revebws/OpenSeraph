package si.seraph.mod.util;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatStyle;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ComponentBuilder {
   @NotNull
   private final IChatComponent iChatComponent = new ChatComponentText("");

   @NotNull
   public final ComponentBuilder append(
      @NotNull String content, @Nullable EnumChatFormatting enumChatFormatting, boolean bold, @NotNull Function1<? super ClickableTextBuilder, Unit> configure
   ) {
      ChatComponentText chatComponentText = new ChatComponentText(content);
      ChatStyle chatStyle = new ChatStyle();
      if (enumChatFormatting != null) {
         chatStyle.setColor(enumChatFormatting);
      }

      if (bold) {
         chatStyle.setBold(true);
      }

      configure.invoke(new ClickableTextBuilder(chatStyle));
      chatComponentText.setChatStyle(chatStyle);
      this.iChatComponent.appendSibling(chatComponentText);
      return this;
   }

   public static ComponentBuilder append$default(
      ComponentBuilder componentBuilder, String content, EnumChatFormatting enumChatFormatting, boolean bold, Function1 callback, int mask, Object unused
   ) {
      if ((mask & 2) != 0) {
         enumChatFormatting = null;
      }

      if ((mask & 4) != 0) {
         bold = false;
      }

      if ((mask & 8) != 0) {
         callback = receiver -> Unit.INSTANCE;
      }

      return componentBuilder.append(content, enumChatFormatting, bold, callback);
   }

   @NotNull
   public final ComponentBuilder appendPrimary(@NotNull String content, boolean bold, @NotNull Function1<? super ClickableTextBuilder, Unit> configure) {
      return this.append(content, ChatUtil.primaryColor(), bold, configure);
   }

   @NotNull
   public final ComponentBuilder appendAccent(@NotNull String content, boolean bold, @NotNull Function1<? super ClickableTextBuilder, Unit> configure) {
      return this.append(content, ChatUtil.accentColor(), bold, configure);
   }

   @NotNull
   public final ComponentBuilder appendComponent(@NotNull IChatComponent component) {
      this.iChatComponent.appendSibling(component);
      return this;
   }

   @NotNull
   public final ComponentBuilder getComponentBuilder() {
      return append$default(this, "\n", null, false, null, 14, null);
   }

   @NotNull
   public final ComponentBuilder appendSeparator(@NotNull EnumChatFormatting color) {
      ChatComponentText chatComponentText = new ChatComponentText("                                        ");
      ChatStyle chatStyle = new ChatStyle();
      chatStyle.setColor(color);
      chatStyle.setStrikethrough(true);
      chatComponentText.setChatStyle(chatStyle);
      this.iChatComponent.appendSibling(chatComponentText);
      return this;
   }

   public static ComponentBuilder appendSeparator$default(ComponentBuilder componentBuilder, EnumChatFormatting enumChatFormatting, int mask, Object unused) {
      if ((mask & 1) != 0) {
         enumChatFormatting = EnumChatFormatting.DARK_GRAY;
      }

      return componentBuilder.appendSeparator(enumChatFormatting);
   }

   @NotNull
   public final IChatComponent getIChatComponent() {
      return this.iChatComponent;
   }
}
