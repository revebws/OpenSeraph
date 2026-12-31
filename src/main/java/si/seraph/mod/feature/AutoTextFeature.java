package si.seraph.mod.feature;

import java.util.HashSet;

import kotlin.collections.ArrayDeque;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.minecraft.client.entity.EntityPlayerSP;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.ClientTickEvent;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.event.WorldUnloadEvent;
import si.seraph.mod.util.ChatUtil;

public final class AutoTextFeature {
   @NotNull
   public static final AutoTextFeature INSTANCE = new AutoTextFeature();
   @NotNull
   private static final ArrayDeque<String> messageQueue = new ArrayDeque<>();
   @NotNull
   private static final HashSet<String> sentMessages = new HashSet<>();
   private static long lastSentTime;
   @NotNull
   private static final Regex whitespaceRegex = new Regex("\\s+");

   private AutoTextFeature() {
   }

   private final String getCommandPrefix() {
      return StringsKt.trim(Seraph.INSTANCE.getSettingsView().getPartyChatCommand()).toString() + ' ';
   }

   private final int getMaxMessageLength() {
      return RangesKt.coerceAtLeast(100 - this.getCommandPrefix().length(), 8);
   }

   public final synchronized void queueMessage(@NotNull String message) {
      if (Seraph.INSTANCE.getSettingsView().isAlertsInPartyChat() && Seraph.INSTANCE.getGameModeInfo().isOnHypixel()) {
         CharSequence stripped = ChatUtil.stripFormatting(message);
         Regex rege = whitespaceRegex;
         String space = " ";
         String normalized = StringsKt.trim(rege.replace(stripped, space)).toString();
         if (normalized.length() != 0) {
            int maxLength = this.getMaxMessageLength();
            String truncated = normalized.length() <= maxLength ? normalized : StringsKt.trimEnd(StringsKt.take(normalized, maxLength - 3)).toString() + "...";
            if (sentMessages.add(truncated)) {
               if (messageQueue.size() < Seraph.INSTANCE.getSettingsView().getPartyChatQueueLimit()) {
                  messageQueue.addLast(truncated);
               }
            }
         }
      }
   }

   @Subscribe
   public final synchronized void onClientTick(@NotNull ClientTickEvent event) {
      if (!messageQueue.isEmpty()) {
         if (Seraph.INSTANCE.getSettingsView().isAlertsInPartyChat() && Seraph.INSTANCE.getGameModeInfo().isOnHypixel()) {
            long now = System.currentTimeMillis();
            if (now - lastSentTime >= Seraph.INSTANCE.getSettingsView().getPartyChatIntervalSeconds() * 1000L) {
               String nextMessage = messageQueue.removeFirst();
               EntityPlayerSP thePlayer = ChatUtil.getMinecraft().thePlayer;
               if (thePlayer != null) {
                  EntityPlayerSP entityPlayerSP = thePlayer;
                  lastSentTime = now;
                  entityPlayerSP.sendChatMessage(this.getCommandPrefix() + nextMessage);
               }
            }
         } else {
            messageQueue.clear();
         }
      }
   }

   @Subscribe
   public final synchronized void onWorldUnload(@NotNull WorldUnloadEvent event) {
      messageQueue.clear();
      sentMessages.clear();
   }
}
