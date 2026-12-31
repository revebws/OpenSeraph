package si.seraph.mod.feature.chat;

import java.util.ArrayList;
import java.util.Collection;

import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import net.hypixel.data.type.GameType;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S3APacketTabComplete;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.PacketSendEvent;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.KotlinInterop;
import si.seraph.mod.util.TabCompletionHelper;

public final class ReplayTabCompleteFeature {
   @NotNull
   public static final ReplayTabCompleteFeature INSTANCE = new ReplayTabCompleteFeature();

   private ReplayTabCompleteFeature() {
   }

   @Subscribe
   public final void onPacketSend(@NotNull PacketSendEvent event) {
      Packet packet = event.getPacket();
      S3APacketTabComplete completePacket = packet instanceof S3APacketTabComplete ? (S3APacketTabComplete)packet : null;
      if (completePacket != null) {
         S3APacketTabComplete s3APacketTabComplete = completePacket;
         if (Seraph.INSTANCE.getGameModeInfo().isPlaying(GameType.REPLAY) && Seraph.INSTANCE.getSettingsView().isFixReplayAutoComplete()) {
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
            GuiScreen guiScreen = ChatUtil.getMinecraft().currentScreen;
            GuiChat openChat = guiScreen instanceof GuiChat ? (GuiChat)guiScreen : null;
            if (openChat == null) {
               return;
            }

            GuiChat guiChat = openChat;

            Object result;
            try {
               Object fieldValue = TabCompletionHelper.INSTANCE.getInputField().get(guiChat);
               Intrinsics.checkNotNull(fieldValue, "null cannot be cast to non-null type net.minecraft.client.gui.GuiTextField");
               result = KotlinInterop.constructResult((GuiTextField)fieldValue);
            } catch (Throwable throwable) {
               result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
            }

            if (KotlinInterop.exceptionOrNullResult(result) != null) {
               return;
            }

            GuiTextField guiTextField = (GuiTextField)result;

            Object waitingResult;
            try {
               Object fieldValue = TabCompletionHelper.INSTANCE.getWaitingOnAutocompleteField().get(guiChat);
               Intrinsics.checkNotNull(fieldValue, "null cannot be cast to non-null type kotlin.Boolean");
               waitingResult = KotlinInterop.constructResult((Boolean)fieldValue);
            } catch (Throwable throwable) {
               waitingResult = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
            }

            if (KotlinInterop.exceptionOrNullResult(waitingResult) != null) {
               return;
            }

            boolean isWaiting = (Boolean)waitingResult;
            if (!isWaiting || guiTextField.getText().length() > 0) {
               return;
            }

            result = SequencesKt.toHashSet(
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
            waitingResult = s3APacketTabComplete.func_149630_c();
            Object[] completions = (Object[])waitingResult;
            ArrayList onlineCompletions = new ArrayList();
            int i = 0;

            for (int j = ((Object[])waitingResult).length; i < j; i++) {
               Object completion = completions[i];
               String completionName = (String)completion;
               if (((java.util.Collection)result).contains(completionName)) {
                  onlineCompletions.add(completion);
               }
            }

            waitingResult = onlineCompletions;
            String[] filtered = (String[])((java.util.Collection)waitingResult).toArray(new String[0]);
            event.setPacket(new S3APacketTabComplete(filtered));
         }
      }
   }
}
