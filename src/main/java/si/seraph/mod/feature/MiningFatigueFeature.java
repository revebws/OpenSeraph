package si.seraph.mod.feature;

import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.EnumChatFormatting;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.event.ClientTickEvent;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.SoundPlayer;

public final class MiningFatigueFeature {
   private boolean fatigued;

   public final boolean isFatigued() {
      return this.fatigued;
   }

   public final void setFatigued(boolean fatigued) {
      this.fatigued = fatigued;
   }

   @Subscribe
   public final void onClientTick(@NotNull ClientTickEvent event) {
      EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
      PotionEffect potionEffect = entityPlayerSP != null ? entityPlayerSP.getActivePotionEffect(Potion.digSlowdown) : null;
      if (potionEffect != null) {
         if (!this.fatigued) {
            this.fatigued = true;
            if (SettingsAccess.settings().getMiningFatigueNotifierMode().isSound()) {
               SoundPlayer.INSTANCE.play(SettingsAccess.settings().getMiningFatigueNotifierSound(), 1.0F, 1.0F);
            }

            if (SettingsAccess.settings().getMiningFatigueNotifierMode().isTitle()) {
               StringBuilder stringBuilder = new StringBuilder();
               stringBuilder.append(EnumChatFormatting.AQUA);
               stringBuilder.append("Mining Fatigue");
               ChatUtil.showTitle$default(stringBuilder.toString(), "", 20, 0, 0, 24, null);
            }

            if (SettingsAccess.settings().getMiningFatigueNotifierMode().isMessage()) {
               ChatUtil.sendMessage("Warning: You have Mining Fatigue");
            }
         }

         if (potionEffect.getDuration() == 10) {
            if (SettingsAccess.settings().getMiningFatigueNotifierMode().isSound()) {
               SoundPlayer.INSTANCE.play(SettingsAccess.settings().getMiningFatigueNotifierSound(), 1.0F, 1.0F);
            }

            if (SettingsAccess.settings().getMiningFatigueNotifierMode().isTitle()) {
               StringBuilder stringBuilder = new StringBuilder();
               stringBuilder.append(EnumChatFormatting.AQUA);
               stringBuilder.append("Mining Fatigue is about to run out");
               ChatUtil.showTitle$default(stringBuilder.toString(), "", 20, 0, 0, 24, null);
            }

            if (SettingsAccess.settings().getMiningFatigueNotifierMode().isMessage()) {
               ChatUtil.sendMessage("Warning: Your Mining Fatigue is about to expire");
            }
         }
      } else {
         this.fatigued = false;
      }
   }
}
