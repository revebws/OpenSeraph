package si.seraph.mod.asm;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.util.EnumParticleTypes;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.SpawnParticleEvent;

public final class ForgeEffectRendererTransformerHooks {
   private ForgeEffectRendererTransformerHooks() {
   }

   @JvmStatic
   public final boolean onSpawnParticle(@NotNull EntityFX entityFX, int particleId) {
      SpawnParticleEvent spawnParticleEvent = new SpawnParticleEvent(entityFX, EnumParticleTypes.getParticleFromId(particleId));
      Seraph.INSTANCE.getEventBus().post(spawnParticleEvent);
      return spawnParticleEvent.isCancelled();
   }

   public ForgeEffectRendererTransformerHooks(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
