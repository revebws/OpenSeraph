package si.seraph.mod.feature;

import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C01PacketChatMessage;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.PacketQueueEvent;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.settings.SettingsView;
import si.seraph.mod.util.ChatUtil;

public final class InternalChatSender {
   @NotNull
   public static final InternalChatSender INSTANCE = new InternalChatSender();
   private static volatile boolean sendingInternally;

   private InternalChatSender() {
   }

   public final void sendMessage(@NotNull String message) {
      EntityPlayerSP thePlayer = ChatUtil.getMinecraft().thePlayer;
      if (thePlayer != null) {
         EntityPlayerSP entityPlayerSP = thePlayer;
         sendingInternally = true;

         try {
            entityPlayerSP.sendChatMessage(message);
         } finally {
            sendingInternally = false;
         }
      }
   }

   @Subscribe
   public final void onPacketQueue(@NotNull PacketQueueEvent event) {
      if (!sendingInternally) {
         SettingsView settingsView = Seraph.INSTANCE.getSettingsView();
         if (settingsView.isAutotextEnabled() && !settingsView.getAutotext().isEmpty()) {
            if (!settingsView.isAutotextHypixelOnly() || Seraph.INSTANCE.getGameModeInfo().isOnHypixel()) {
               Packet packet = event.getPacket();
               C01PacketChatMessage chatPacket = packet instanceof C01PacketChatMessage ? (C01PacketChatMessage)packet : null;
               if (chatPacket != null) {
                  C01PacketChatMessage c01PacketChatMessage = chatPacket;
                  String expandedMessage = AliasExpander.expandCommand(c01PacketChatMessage.getMessage(), settingsView.getAutotext());
                  if (expandedMessage != null) {
                     String replacement = expandedMessage;
                     event.setCancelled(true);
                     this.sendMessage(replacement);
                  }
               }
            }
         }
      }
   }
}
