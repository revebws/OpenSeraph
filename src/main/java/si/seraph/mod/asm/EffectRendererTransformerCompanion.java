package si.seraph.mod.asm;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.util.EnumParticleTypes;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.SpawnParticleEvent;

public final class EffectRendererTransformerCompanion {
   private EffectRendererTransformerCompanion() {
   }

   @JvmStatic
   public final boolean onSpawnParticle(@Nullable Object particle, int particleId) {
      EntityFX maybeEntityFX = particle instanceof EntityFX ? (EntityFX)particle : null;
      if (maybeEntityFX == null) {
         return false;
      } else {
         EntityFX entityFX = maybeEntityFX;
         SpawnParticleEvent spawnParticleEvent = new SpawnParticleEvent(entityFX, EnumParticleTypes.getParticleFromId(particleId));
         Seraph.INSTANCE.getEventBus().post(spawnParticleEvent);
         return spawnParticleEvent.isCancelled();
      }
   }

   public EffectRendererTransformerCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
