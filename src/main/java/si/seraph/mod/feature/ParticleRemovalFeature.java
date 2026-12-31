package si.seraph.mod.feature;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumParticleTypes;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.event.SpawnParticleEvent;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.util.ChatUtil;

public final class ParticleRemovalFeature {
   @Subscribe
   public final void onSpawnParticle(@NotNull SpawnParticleEvent event) {
      if (SettingsAccess.settings().isRemoveParticles() && SettingsAccess.gameModeInfo().isBedwarsGameStarted()) {
         if (event.getEnumParticleTypes() == EnumParticleTypes.REDSTONE) {
            for (EntityPlayer entityPlayer : ChatUtil.getMinecraft().theWorld.playerEntities) {
               if (entityPlayer.getDistanceSqToEntity(event.getEntityFX()) < 9.0) {
                  return;
               }
            }

            event.setCancelled(true);
         } else if (event.getEnumParticleTypes() == EnumParticleTypes.CLOUD) {
            event.setCancelled(true);
         }
      }
   }
}
