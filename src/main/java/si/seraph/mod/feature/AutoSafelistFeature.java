package si.seraph.mod.feature;

import java.util.HashMap;
import java.util.UUID;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import net.minecraft.client.Minecraft;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.network.play.server.S38PacketPlayerListItem.Action;
import net.minecraft.network.play.server.S38PacketPlayerListItem.AddPlayerData;
import net.minecraft.network.play.server.S38PacketPlayerListItem;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.api.ApiClient;
import si.seraph.mod.api.ApiException;
import si.seraph.mod.event.PacketReceiveEvent;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.event.WorldUnloadEvent;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.KotlinInterop;

public final class AutoSafelistFeature {
   @NotNull
   private final HashMap<String, UUID> playerIdsByName = new HashMap<>();

   @Subscribe
   public final void onPlayerListPacket(@NotNull PacketReceiveEvent event) {
      if (event.getPacket() instanceof S38PacketPlayerListItem && ((S38PacketPlayerListItem)event.getPacket()).getAction() == Action.ADD_PLAYER) {
         for (AddPlayerData addPlayerData : ((S38PacketPlayerListItem)event.getPacket()).getEntries()) {
            this.playerIdsByName.put(addPlayerData.getProfile().getName(), addPlayerData.getProfile().getId());
         }
      }
   }

   @Subscribe
   public final void onWorldUnload(@NotNull WorldUnloadEvent event) {
      this.playerIdsByName.clear();
   }

   @Subscribe
   public final void onPacketReceive(@NotNull PacketReceiveEvent event) {
      if (event.getPacket() instanceof S02PacketChat
         && ChatUtil.isChatMessage((S02PacketChat)event.getPacket())
         && Seraph.INSTANCE.getGameModeInfo().isBedwarsGameStarted()
         && Seraph.INSTANCE.getSettingsView().isAutoSafeList()) {
         String ownName = Minecraft.getMinecraft().thePlayer.getGameProfile().getName();
         Regex rege = new Regex("^(\\w+)\\b.*\\b" + Regex.Companion.escape(ownName) + "\\b.*\\. FINAL KILL!$");
         MatchResult killMatch = rege.matchEntire(ChatUtil.getStrippedText(((S02PacketChat)event.getPacket()).getChatComponent()));
         if (killMatch != null) {
            MatchResult matchResult = killMatch;
            String victimName = matchResult.getGroupValues().get(1);
            UUID victimId = this.playerIdsByName.get(victimName);
            if (victimId != null) {
               UUID uUID = victimId;
               Seraph.INSTANCE
                  .getExecutorService()
                  .submit(
                     () -> {
                        Object result;
                        try {
                           ApiClient.INSTANCE.safelistPlayer(uUID);
                           result = KotlinInterop.constructResult(Unit.INSTANCE);
                        } catch (Throwable throwable) {
                           result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
                        }

                        Object outcome = KotlinInterop.isSuccessResult(result)
                           ? KotlinInterop.constructResult("Safelisted " + victimName)
                           : KotlinInterop.constructResult(result);
                        Throwable failure = KotlinInterop.exceptionOrNullResult(outcome);
                        String message;
                        if (failure == null) {
                           message = (String)outcome;
                        } else {
                           result = failure;
                           message = result instanceof ApiException
                              ? "Failed to safelist " + victimName + ": " + ((Throwable)result).getMessage()
                              : "Error: " + ((Throwable)result).getMessage();
                        }

                        String feedback = message;
                        Minecraft.getMinecraft().addScheduledTask(() -> ChatUtil.sendMessage(feedback));
                     }
                  );
            }
         }
      }
   }
}
