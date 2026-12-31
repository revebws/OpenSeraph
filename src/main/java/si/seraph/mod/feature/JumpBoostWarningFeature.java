package si.seraph.mod.feature;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.EnumChatFormatting;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.event.ClientTickEvent;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.settings.SettingsExtensions;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.SoundPlayer;

public final class JumpBoostWarningFeature {
   @Subscribe
   public final void onClientTick(@NotNull ClientTickEvent event) {
      if (!SettingsExtensions.isDisabled(SettingsAccess.settings().getJumpBoostReminderMode()) && ChatUtil.getMinecraft().thePlayer != null) {
         for (PotionEffect potionEffect : ChatUtil.getMinecraft().thePlayer.getActivePotionEffects()) {
            if (Intrinsics.areEqual(potionEffect.getEffectName(), "potion.jump") && potionEffect.getDuration() == 30) {
               if (SettingsAccess.settings().getJumpBoostReminderMode().isSound()) {
                  SoundPlayer.INSTANCE.play(SettingsAccess.settings().getJumpBoostReminderSound(), 1.0F, 1.0F);
               }

               if (SettingsAccess.settings().getJumpBoostReminderMode().isTitle()) {
                  StringBuilder stringBuilder = new StringBuilder();
                  stringBuilder.append(EnumChatFormatting.RED);
                  stringBuilder.append("Warning: Jump Boost");
                  ChatUtil.showTitle$default(stringBuilder.toString(), "", 0, 0, 0, 28, null);
               }

               if (SettingsAccess.settings().getJumpBoostReminderMode().isMessage()) {
                  ChatUtil.sendMessage("Warning: Your jump boost is about to expire");
               }
            }
         }
      }
   }
}
