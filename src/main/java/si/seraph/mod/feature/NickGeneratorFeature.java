package si.seraph.mod.feature;

import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import net.minecraft.event.ClickEvent.Action;
import net.minecraft.event.ClickEvent;
import net.minecraft.event.HoverEvent;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.network.play.server.S3FPacketCustomPayload;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatStyle;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent.Serializer;
import net.minecraft.util.IChatComponent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.PacketReceiveEvent;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.event.TogglePerspectiveEvent;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.KotlinDefaults;
import si.seraph.mod.util.KotlinInterop;

public final class NickGeneratorFeature {
   @NotNull
   private final Regex nickSetCommandRegex = new Regex("/nick actuallyset (\\w+)");
   private long requestTime;

   @NotNull
   public final Regex getNickSetCommandRegex() {
      return this.nickSetCommandRegex;
   }

   public final long getRequestTime() {
      return this.requestTime;
   }

   public final void setRequestTime(long requestTime) {
      this.requestTime = requestTime;
   }

   public final boolean isAwaitingNick() {
      return System.currentTimeMillis() - this.requestTime < 10000L;
   }

   @Nullable
   public final String findSuggestedNick(@NotNull IChatComponent component) {
      ChatStyle chatStyle = component.getChatStyle();
      ClickEvent clickEvent = chatStyle != null ? chatStyle.getChatClickEvent() : null;
      if (clickEvent != null && clickEvent.getAction() == Action.RUN_COMMAND) {
         MatchResult matchResult = KotlinDefaults.find(this.nickSetCommandRegex, clickEvent.getValue(), 0, 2, null);
         if (matchResult != null) {
            return matchResult.getGroupValues().get(1);
         }
      }

      for (IChatComponent iChatComponent : component.getSiblings()) {
         String siblingNick = this.findSuggestedNick(iChatComponent);
         if (siblingNick != null) {
            return siblingNick;
         }
      }

      return null;
   }

   @Subscribe
   public final void onPacketReceive(@NotNull PacketReceiveEvent event) {
      if (event.getPacket() instanceof S3FPacketCustomPayload
         && this.isAwaitingNick()
         && Intrinsics.areEqual(((S3FPacketCustomPayload)event.getPacket()).getChannelName(), "MC|BOpen")) {
         ItemStack itemStack = ChatUtil.getMinecraft().thePlayer.getCurrentEquippedItem();
         if (itemStack != null && Intrinsics.areEqual(itemStack.getItem(), Items.written_book)) {
            NBTTagCompound nBTTagCompound = itemStack.getTagCompound();
            if (nBTTagCompound != null) {
               NBTTagList tagList = nBTTagCompound.getTagList("pages", 8);
               if (tagList != null) {
                  NBTTagList nBTTagList = tagList;
                  int i = 0;

                  for (int j = nBTTagList.tagCount(); i < j; i++) {
                     String stringTagAt = nBTTagList.getStringTagAt(i);
                     if (stringTagAt != null) {
                        String pageJson = stringTagAt;

                        Object result;
                        try {
                           result = KotlinInterop.constructResult(Serializer.jsonToComponent(pageJson));
                        } catch (Throwable throwable) {
                           result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
                        }

                        if (KotlinInterop.exceptionOrNullResult(result) == null) {
                           IChatComponent iChatComponent = (IChatComponent)result;
                           String nick = this.findSuggestedNick(iChatComponent);
                           if (nick != null) {
                              this.showNickOffer(nick);
                              this.requestTime = 0L;
                              event.setCancelled(true);
                              break;
                           }
                        }
                     }
                  }

                  return;
               }
            }
         }
      }
   }

   public final void showNickOffer(@NotNull String nick) {
      Object message = null;
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append(ChatUtil.primaryColor());
      stringBuilder.append(" Found: ");
      stringBuilder.append(ChatUtil.accentColor());
      stringBuilder.append(EnumChatFormatting.BOLD);
      stringBuilder.append(nick);
      stringBuilder.append(EnumChatFormatting.RESET);
      stringBuilder.append(" ");
      String foundText = stringBuilder.toString();
      message = new ChatComponentText(foundText);
      stringBuilder = new StringBuilder();
      ChatComponentText chatComponentText = (ChatComponentText)message;
      stringBuilder.append(EnumChatFormatting.GREEN);
      stringBuilder.append(EnumChatFormatting.BOLD);
      stringBuilder.append("[ACCEPT] ");
      String acceptLabel = stringBuilder.toString();
      ChatComponentText acceptButton = new ChatComponentText(acceptLabel);
      ChatStyle acceptStyle = new ChatStyle();
      net.minecraft.event.HoverEvent.Action hoverAction = net.minecraft.event.HoverEvent.Action.SHOW_TEXT;
      stringBuilder = new StringBuilder();
      net.minecraft.event.HoverEvent.Action action = hoverAction;
      ChatStyle chatStyle = acceptStyle;
      ChatComponentText styledButton = acceptButton;
      stringBuilder.append(EnumChatFormatting.RESET);
      stringBuilder.append(EnumChatFormatting.GREEN);
      stringBuilder.append("Change your nick to");
      stringBuilder.append(EnumChatFormatting.RESET);
      stringBuilder.append(EnumChatFormatting.AQUA);
      stringBuilder.append(nick);
      stringBuilder.append(EnumChatFormatting.RESET);
      stringBuilder.append(EnumChatFormatting.GREEN);
      stringBuilder.append(".");
      String acceptHoverText = stringBuilder.toString();
      IChatComponent iChatComponent = new ChatComponentText(acceptHoverText);
      message = chatComponentText.appendSibling(
         styledButton.setChatStyle(
            chatStyle.setChatHoverEvent(new HoverEvent(action, iChatComponent))
               .setChatClickEvent(new ClickEvent(Action.RUN_COMMAND, "/nick actuallyset " + nick + " respawn"))
         )
      );
      acceptButton = new ChatComponentText("" + EnumChatFormatting.LIGHT_PURPLE + EnumChatFormatting.BOLD + "[CHECK CAPE]");
      acceptStyle = new ChatStyle();
      hoverAction = net.minecraft.event.HoverEvent.Action.SHOW_TEXT;
      stringBuilder = new StringBuilder();
      action = hoverAction;
      chatStyle = acceptStyle;
      styledButton = acceptButton;
      IChatComponent messageWithAccept = (IChatComponent)message;
      stringBuilder.append(EnumChatFormatting.GREEN);
      stringBuilder.append("Checks to see if ");
      stringBuilder.append(EnumChatFormatting.RESET);
      stringBuilder.append(EnumChatFormatting.AQUA);
      stringBuilder.append(nick);
      stringBuilder.append(EnumChatFormatting.RESET);
      stringBuilder.append(EnumChatFormatting.GREEN);
      stringBuilder.append(" has an Optifine cape. Don't use this too often.");
      String capeHoverText = stringBuilder.toString();
      IChatComponent capeHoverComponent = new ChatComponentText(capeHoverText);
      ChatUtil.sendComponent(
         messageWithAccept.appendSibling(
            styledButton.setChatStyle(
               chatStyle.setChatHoverEvent(new HoverEvent(action, capeHoverComponent))
                  .setChatClickEvent(new ClickEvent(Action.RUN_COMMAND, "/seraph findcape " + nick))
            )
         )
      );
   }

   @Subscribe
   public final void onTogglePerspective(@NotNull TogglePerspectiveEvent event) {
      if (Seraph.INSTANCE.getKeyBindings().getKeyBinding().isPressed() && !this.isAwaitingNick()) {
         StringBuilder stringBuilder = new StringBuilder();
         stringBuilder.append(ChatUtil.primaryColor());
         stringBuilder.append("Generating nick...");
         ChatUtil.sendMessage(stringBuilder.toString());
         ChatUtil.getMinecraft().thePlayer.sendChatMessage("/nick help setrandom");
         this.requestTime = System.currentTimeMillis();
      }
   }
}
