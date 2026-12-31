package si.seraph.mod.feature;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

import kotlin.text.StringsKt;
import net.hypixel.data.type.GameType;
import net.minecraft.block.BlockPumpkin;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemDye;
import net.minecraft.item.ItemRecord;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.RenderEntityItemEvent;
import si.seraph.mod.event.SpawnParticleEvent;
import si.seraph.mod.event.Subscribe;

public final class DuelsPerformanceFeature {
   @Subscribe
   public final void onRenderEntityItem(@NotNull RenderEntityItemEvent event) {
      if (Seraph.INSTANCE.getGameModeInfo().isPlaying(GameType.DUELS) && Seraph.INSTANCE.getSettingsView().isDuelsPerformance()) {
         Item item = event.getEntityItem().getEntityItem().getItem();
         if (item instanceof ItemDye
            || item instanceof ItemRecord
            || ParticleCatalog.getHiddenItems().contains(item.getUnlocalizedName())
            || item instanceof ItemBlock
               && (
                  ((ItemBlock)item).getBlock() instanceof BlockPumpkin
                     || ParticleCatalog.getHiddenItems().contains(((ItemBlock)item).getBlock().getUnlocalizedName())
               )) {
            event.setCancelled(true);
         }
      }
   }

   @Subscribe
   public final void onSpawnParticle(@NotNull SpawnParticleEvent event) {
      if (Seraph.INSTANCE.getGameModeInfo().isPlaying(GameType.DUELS)
         && Seraph.INSTANCE.getSettingsView().isDuelsPerformance()
         && event.getEnumParticleTypes() != null) {
         List iterable = ParticleCatalog.getHiddenParticles();
         boolean isHidden;
         if ((Object)iterable instanceof Collection && ((Collection)iterable).isEmpty()) {
            isHidden = false;
         } else {
            Iterator iterator = iterable.iterator();

            while (true) {
               if (!iterator.hasNext()) {
                  isHidden = false;
                  break;
               }

               String particleName = (String)iterator.next();
               if (StringsKt.equals(particleName, event.getEnumParticleTypes().getParticleName(), true)) {
                  isHidden = true;
                  break;
               }
            }
         }

         if (isHidden) {
            event.setCancelled(true);
         }
      }
   }
}
