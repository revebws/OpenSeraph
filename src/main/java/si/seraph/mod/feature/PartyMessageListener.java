package si.seraph.mod.feature;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.hypixel.data.type.GameType;
import net.hypixel.data.type.ServerType;
import net.minecraft.network.play.server.S02PacketChat;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.command.StatsCommand;
import si.seraph.mod.event.PacketReceiveEvent;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.KotlinDefaults;

public final class PartyMessageListener {
   @NotNull
   public static final PartyMessageListener INSTANCE = new PartyMessageListener();

   private PartyMessageListener() {
   }

   @Subscribe
   public final void onPacketReceive(@NotNull PacketReceiveEvent event) {
      if (event.getPacket() instanceof S02PacketChat && ChatUtil.isChatMessage((S02PacketChat)event.getPacket())) {
         Lazy messageText = LazyKt.lazy(LazyThreadSafetyMode.NONE, () -> ChatUtil.getStrippedText(((S02PacketChat)event.getPacket()).getChatComponent()));
         ServerType serverType = Seraph.INSTANCE.getGameModeInfo().getServerType();
         if (serverType instanceof GameType
            && Seraph.INSTANCE.getGameModeInfo().isOnPvpServer()
            && StringsKt.contains(readMessage(messageText), ChatUtil.getMinecraft().thePlayer.getName(), true)
            && !KotlinDefaults.startsWith(readMessage(messageText), "ONLINE: ", false, 2, null)) {
            Regex rege = new Regex("^(?:\\[[^]]+]\\s*)*(\\w+):\\s*(.*)");
            MatchResult partyMatch = KotlinDefaults.find(rege, readMessage(messageText), 0, 2, null);
            if (partyMatch == null) {
               return;
            }

            MatchResult matchResult = partyMatch;
            String senderName = matchResult.getGroupValues().get(1);
            String body = matchResult.getGroupValues().get(2);
            if (StringsKt.contains(body, ChatUtil.getMinecraft().thePlayer.getName(), true)) {
               StatsCommand.INSTANCE.execute(CollectionsKt.listOf(senderName));
            }
         }
      }
   }

   private static final String readMessage(Lazy<String> lazyText) {
      return lazyText.getValue();
   }
}
