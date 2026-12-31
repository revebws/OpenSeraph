package si.seraph.mod.feature.chat;

import java.util.HashSet;
import java.util.Locale;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import net.hypixel.data.type.GameType;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.util.ChatComponentText;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.PacketSendEvent;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.KotlinDefaults;

public final class PartyOnlineTracker {
   @NotNull
   public static final PartyOnlineTracker INSTANCE = new PartyOnlineTracker();

   private PartyOnlineTracker() {
   }

   @Subscribe
   public final void onPacketSend(@NotNull PacketSendEvent event) {
      Packet packet = event.getPacket();
      S02PacketChat chatPacket = packet instanceof S02PacketChat ? (S02PacketChat)packet : null;
      if (chatPacket != null) {
         S02PacketChat s02PacketChat = chatPacket;
         if (Seraph.INSTANCE.getGameModeInfo().isPlaying(GameType.REPLAY) && Seraph.INSTANCE.getSettingsView().isAddAutoWhoInReplay()) {
            if (!Intrinsics.areEqual(s02PacketChat.getChatComponent().getUnformattedText().toLowerCase(Locale.ROOT), "command not supported!")) {
               return;
            }

            NetHandlerPlayClient netHandler = ChatUtil.getMinecraft().getNetHandler();
            if (netHandler == null) {
               return;
            }

            NetHandlerPlayClient netHandlerPlayClient = netHandler;
            WorldClient worldClient = ChatUtil.getMinecraft().theWorld;
            if (worldClient == null) {
               return;
            }

            Scoreboard worldScoreboard = worldClient.getScoreboard();
            if (worldScoreboard == null) {
               return;
            }

            Scoreboard scoreboard = worldScoreboard;
            HashSet onlineNames = SequencesKt.toHashSet(
               SequencesKt.map(
                  SequencesKt.filter(
                     CollectionsKt.asSequence(netHandlerPlayClient.getPlayerInfoMap()),
                     networkPlayerInfo -> !Intrinsics.areEqual(networkPlayerInfo.getGameProfile().getId(), ChatUtil.getSessionUuid())
                  ),
                  networkPlayerInfo -> {
                     ScorePlayerTeam scorePlayerTeam = scoreboard.getPlayersTeam(networkPlayerInfo.getGameProfile().getName());
                     StringBuilder stringBuilder = new StringBuilder().append(networkPlayerInfo.getGameProfile().getName());
                     if (scorePlayerTeam != null) {
                        String colorSuffix = scorePlayerTeam.getColorSuffix();
                        if (colorSuffix != null) {
                           return ChatUtil.stripFormatting(stringBuilder.append(colorSuffix).toString());
                        }
                     }

                     return ChatUtil.stripFormatting(stringBuilder.append("").toString());
                  }
               )
            );
            event.setCancelled(true);
            ChatUtil.getMinecraft()
               .thePlayer
               .addChatMessage(new ChatComponentText("ONLINE: " + KotlinDefaults.joinToString(onlineNames, ", ", null, null, 0, null, null, 62, null)));
         }
      }
   }
}
