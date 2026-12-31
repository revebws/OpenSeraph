package si.seraph.mod.feature;

import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C01PacketChatMessage;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.PacketQueueEvent;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.util.ChatUtil;

public final class ShoutCooldownFeature {
   @NotNull
   private static final ShoutCooldownFeatureCompanion Companion = new ShoutCooldownFeatureCompanion(null);
   private long lastShoutTime;
   @Deprecated
   @NotNull
   public static final String SHOUT_COMMAND = "/shout";

   @Subscribe
   public final void onPacketQueue(@NotNull PacketQueueEvent event) {
      if (Seraph.INSTANCE.getSettingsView().isShoutTimer()) {
         if (Seraph.INSTANCE.getGameModeInfo().isOnHypixel()) {
            Packet packet = event.getPacket();
            C01PacketChatMessage chatPacket = packet instanceof C01PacketChatMessage ? (C01PacketChatMessage)packet : null;
            if (chatPacket != null) {
               C01PacketChatMessage c01PacketChatMessage = chatPacket;
               if (this.isShoutCommand(c01PacketChatMessage.getMessage())) {
                  long remainingMillis = this.getRemainingCooldownMillis();
                  if (remainingMillis <= 0L) {
                     this.lastShoutTime = System.currentTimeMillis();
                  } else {
                     event.setCancelled(true);
                     long remainingSeconds = (remainingMillis + 999L) / 1000L;
                     ChatUtil.sendMessage(ChatUtil.primaryColor() + "You can shout again in " + ChatUtil.accentColor() + remainingSeconds + 's');
                  }
               }
            }
         }
      }
   }

   private final long getRemainingCooldownMillis() {
      long elapsed = System.currentTimeMillis() - this.lastShoutTime;
      return elapsed < 0L ? 0L : RangesKt.coerceAtLeast(Seraph.INSTANCE.getSettingsView().getShoutTimerSeconds() * 1000L - elapsed, 0L);
   }

   private final boolean isShoutCommand(String message) {
      String trimmed = StringsKt.trim(message).toString();
      return StringsKt.startsWith(trimmed, "/shout", true) && (trimmed.length() == 6 || CharsKt.isWhitespace(trimmed.charAt(6)));
   }
}
