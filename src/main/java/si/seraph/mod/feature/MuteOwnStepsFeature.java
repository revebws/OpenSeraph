package si.seraph.mod.feature;

import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.event.PlaySoundEvent;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.KotlinDefaults;

public final class MuteOwnStepsFeature {
   @Subscribe
   public final void onPlaySound(@NotNull PlaySoundEvent event) {
      if (SettingsAccess.settings().isMuteOwnSteps()
         && KotlinDefaults.contains(event.getSound().getSoundLocation().getResourcePath(), "step", false, 2, null)
         && ChatUtil.getMinecraft().thePlayer != null) {
         Vec3 vec = new Vec3(event.getSound().getXPosF(), event.getSound().getYPosF(), event.getSound().getZPosF());
         double distance = ChatUtil.getMinecraft().thePlayer.getPositionVector().distanceTo(vec);
         if (distance < 0.001) {
            event.setCancelled(true);
         }
      }
   }
}
