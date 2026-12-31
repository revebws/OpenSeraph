package si.seraph.mod.feature;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.Minecraft;
import net.minecraft.init.Items;
import net.minecraft.util.EnumChatFormatting;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.ClientTickEvent;
import si.seraph.mod.event.ItemChangeEvent;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.event.WorldUnloadEvent;
import si.seraph.mod.settings.SettingsView;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.SoundPlayer;

public final class MagicMilkWarningFeature {
   private int ticksRemaining;

   @Subscribe
   public final void onClientTick(@NotNull ClientTickEvent event) {
      if (this.ticksRemaining > 0) {
         int previousTicks = this.ticksRemaining;
         this.ticksRemaining = previousTicks + -1;
         SettingsView settingsView = Seraph.INSTANCE.getSettingsView();
         if (this.ticksRemaining == 60) {
            if (settingsView.getMagicMilkTimerMode().isSound()) {
               SoundPlayer.INSTANCE.play(settingsView.getMagicMilkTimerSound(), 1.0F, 1.0F);
            }

            if (settingsView.getMagicMilkTimerMode().isTitle()) {
               StringBuilder stringBuilder = new StringBuilder();
               stringBuilder.append(EnumChatFormatting.RED);
               stringBuilder.append("Warning: Magic Milk is about to expire");
               ChatUtil.showTitle$default(stringBuilder.toString(), "", 0, 0, 0, 28, null);
            }

            if (settingsView.getMagicMilkTimerMode().isMessage()) {
               ChatUtil.sendMessage("Warning: Your Magic Milk is about to expire");
            }
         }
      }
   }

   @Subscribe
   public final void onItemChange(@NotNull ItemChangeEvent event) {
      if (Intrinsics.areEqual(event.getPlayer(), Minecraft.getMinecraft().thePlayer)
         && Intrinsics.areEqual(event.getItem().getItem(), Items.milk_bucket)
         && Seraph.INSTANCE.getGameModeInfo().isBedwarsGameStarted()) {
         this.ticksRemaining = 600;
      }
   }

   @Subscribe
   public final void onWorldUnload(@NotNull WorldUnloadEvent event) {
      this.ticksRemaining = 0;
   }
}
