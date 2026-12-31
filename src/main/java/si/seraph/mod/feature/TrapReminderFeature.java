package si.seraph.mod.feature;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.network.play.server.S45PacketTitle.Type;
import net.minecraft.network.play.server.S45PacketTitle;
import net.minecraft.util.EnumChatFormatting;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.ClientTickEvent;
import si.seraph.mod.event.PacketReceiveEvent;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.event.WorldUnloadEvent;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.KotlinDefaults;

public final class TrapReminderFeature {
   private int ticksUntilReminder;
   private boolean eliminationOrBedLost;

   @Subscribe
   public final void onPacketReceive(@NotNull PacketReceiveEvent event) {
      if (event.getPacket() instanceof S02PacketChat && ChatUtil.isChatMessage((S02PacketChat)event.getPacket())) {
         String message = ChatUtil.getStrippedText(((S02PacketChat)event.getPacket()).getChatComponent());
         if (KotlinDefaults.contains(message, "purchased", false, 2, null) && KotlinDefaults.endsWith(message, " Trap", false, 2, null)) {
            this.ticksUntilReminder = 0;
         }

         if (Intrinsics.areEqual(message, "You have been eliminated!")) {
            this.ticksUntilReminder = 0;
            this.eliminationOrBedLost = true;
         }
      }
   }

   @Subscribe
   public final void onClientTick(@NotNull ClientTickEvent event) {
      if (this.ticksUntilReminder > 0) {
         int previousTicks = this.ticksUntilReminder;
         this.ticksUntilReminder = previousTicks + -1;
         if (this.ticksUntilReminder == 0 && Seraph.INSTANCE.getSettingsView().isMissingTrapReminder() && !this.eliminationOrBedLost) {
            ChatUtil.sendMessage(
               EnumChatFormatting.YELLOW
                  + "⚠ "
                  + ChatUtil.primaryColor()
                  + EnumChatFormatting.BOLD
                  + "REMINDER: "
                  + EnumChatFormatting.RESET
                  + ChatUtil.accentColor()
                  + "You do not have a trap"
            );
         }
      }
   }

   @Subscribe
   public final void onTitlePacket(@NotNull PacketReceiveEvent event) {
      if (event.getPacket() instanceof S45PacketTitle
         && ((S45PacketTitle)event.getPacket()).getType() == Type.TITLE
         && Intrinsics.areEqual(ChatUtil.getStrippedText(((S45PacketTitle)event.getPacket()).getMessage()), "TRAP TRIGGERED!")
         && Seraph.INSTANCE.getGameModeInfo().isBedwarsGameStarted()) {
         this.ticksUntilReminder = 20 * Seraph.INSTANCE.getSettingsView().getMissingTrapReminderSeconds();
      }

      if (event.getPacket() instanceof S45PacketTitle
         && ((S45PacketTitle)event.getPacket()).getType() == Type.TITLE
         && KotlinDefaults.contains(ChatUtil.getStrippedText(((S45PacketTitle)event.getPacket()).getMessage()), "BED DESTROYED!", false, 2, null)
         && Seraph.INSTANCE.getGameModeInfo().isBedwarsGameStarted()) {
         this.eliminationOrBedLost = true;
      }
   }

   @Subscribe
   public final void onWorldUnload(@NotNull WorldUnloadEvent event) {
      this.ticksUntilReminder = 0;
      this.eliminationOrBedLost = false;
   }
}
