package si.seraph.mod.feature;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import net.hypixel.data.type.GameType;
import net.minecraft.network.play.server.S02PacketChat;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.ClientTickEvent;
import si.seraph.mod.event.PacketReceiveEvent;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.util.ChatFilter;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.KotlinDefaults;

public final class BedwarsChatCleaner {
   @NotNull
   public static final BedwarsChatCleaner INSTANCE = new BedwarsChatCleaner();
   @Nullable
   private static ChatFilter chatFilter;

   private BedwarsChatCleaner() {
   }

   @Nullable
   public final ChatFilter getChatFilter() {
      return chatFilter;
   }

   public final void setChatFilter(@Nullable ChatFilter chatFilter) {
      BedwarsChatCleaner.chatFilter = chatFilter;
   }

   @Subscribe
   public final void onClientTick(@NotNull ClientTickEvent event) {
      if (!Seraph.INSTANCE.getGameModeInfo().isPlaying(GameType.BEDWARS) || !Seraph.INSTANCE.getSettingsView().isCleanChat()) {
         chatFilter = null;
      } else if (chatFilter == null) {
         chatFilter = ChatCleaner.createChatFilter();
      }
   }

   @Subscribe(
      priority = -1000
   )
   public final void onPacketReceive(@NotNull PacketReceiveEvent event) {
      if (event.getPacket() instanceof S02PacketChat && ChatUtil.isChatMessage((S02PacketChat)event.getPacket())) {
         Lazy messageText = LazyKt.lazy(LazyThreadSafetyMode.NONE, () -> ChatUtil.getStrippedText(((S02PacketChat)event.getPacket()).getChatComponent()));
         if (chatFilter != null && chatFilter.shouldHide(((S02PacketChat)event.getPacket()).getChatComponent(), readMessage(messageText))) {
            event.setCancelled(true);
         } else if (!Seraph.INSTANCE.getGameModeInfo().isPlaying(GameType.BEDWARS)
            || !Seraph.INSTANCE.getSettingsView().isCleanChat()
            || (!KotlinDefaults.startsWith(readMessage(messageText), "+", false, 2, null) || !KotlinDefaults.contains(readMessage(messageText), "tokens!", false, 2, null))
               && (
                  !KotlinDefaults.startsWith(readMessage(messageText), "+", false, 2, null)
                     || !KotlinDefaults.contains(readMessage(messageText), "Slumber Tickets!", false, 2, null)
               )
               && (!KotlinDefaults.startsWith(readMessage(messageText), "+", false, 2, null) || !KotlinDefaults.contains(readMessage(messageText), "Bed Wars XP", false, 2, null))
               && !KotlinDefaults.startsWith(readMessage(messageText), "You purchased ", false, 2, null)
               && !Intrinsics.areEqual(readMessage(messageText), "You cannot carry any more Comfy Pillows!")
               && !KotlinDefaults.contains(readMessage(messageText), "Slumber Tickets! (", false, 2, null)
               && (
                  !KotlinDefaults.startsWith(readMessage(messageText), "You died while carrying", false, 2, null)
                     || !KotlinDefaults.contains(readMessage(messageText), "Comfy Pillows!", false, 2, null)
               )) {
            if (Seraph.INSTANCE.getGameModeInfo().isOnHypixel()
               && Seraph.INSTANCE.getSettingsView().isCleanChat()
               && (
                  Intrinsics.areEqual(readMessage(messageText), "This command is not available on this server!")
                     || KotlinDefaults.startsWith(readMessage(messageText), "You already tipped everyone that has boosters active", false, 2, null)
                     || KotlinDefaults.startsWith(readMessage(messageText), "Cross-teaming is not allowed!", false, 2, null)
                     || Intrinsics.areEqual(readMessage(messageText), "You will respawn in 5 seconds!")
                     || Intrinsics.areEqual(readMessage(messageText), "You will respawn in 4 seconds!")
                     || Intrinsics.areEqual(readMessage(messageText), "You will respawn in 3 seconds!")
                     || Intrinsics.areEqual(readMessage(messageText), "You will respawn in 2 seconds!")
                     || Intrinsics.areEqual(readMessage(messageText), "You will respawn in 1 seconds!")
                     || Intrinsics.areEqual(readMessage(messageText), "Woah there, slow down!")
                     || KotlinDefaults.startsWith(readMessage(messageText), "Teaming is not allowed", false, 2, null)
               )) {
               event.setCancelled(true);
            }
         } else {
            event.setCancelled(true);
         }
      }
   }

   private static final String readMessage(Lazy<String> lazyText) {
      return lazyText.getValue();
   }
}
