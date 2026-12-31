package si.seraph.mod.feature.chat;

import net.minecraft.event.ClickEvent.Action;
import net.minecraft.event.ClickEvent;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.util.ChatStyle;
import net.minecraft.util.IChatComponent;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.PacketReceiveEvent;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.KotlinDefaults;

public final class ReplayMessageFeature {
   @NotNull
   public static final ReplayMessageFeature INSTANCE = new ReplayMessageFeature();

   private ReplayMessageFeature() {
   }

   @Subscribe
   public final void onPacketReceive(@NotNull PacketReceiveEvent event) {
      if (event.getPacket() instanceof S02PacketChat && ChatUtil.isChatMessage((S02PacketChat)event.getPacket())) {
         if (Seraph.INSTANCE.getGameModeInfo().isOnHypixel() && Seraph.INSTANCE.getSettingsView().isCopyReplayLink()) {
            if (KotlinDefaults.contains(ChatUtil.getStrippedText(((S02PacketChat)event.getPacket()).getChatComponent()), "Click here to watch the Replay!", false, 2, null)
               )
             {
               this.makeLinkCopyable(((S02PacketChat)event.getPacket()).getChatComponent());
            }
         }
      }
   }

   private final void makeLinkCopyable(IChatComponent iChatComponent) {
      ChatStyle chatStyle = iChatComponent.getChatStyle();
      ClickEvent clickEvent = chatStyle != null ? chatStyle.getChatClickEvent() : null;
      if (clickEvent != null && clickEvent.getAction() == Action.RUN_COMMAND) {
         chatStyle.setChatClickEvent(new ClickEvent(Action.SUGGEST_COMMAND, clickEvent.getValue()));
      }

      for (IChatComponent sibling : iChatComponent.getSiblings()) {
         this.makeLinkCopyable(sibling);
      }
   }
}
