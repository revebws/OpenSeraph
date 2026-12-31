package si.seraph.mod.event;

import net.minecraft.client.particle.EntityFX;
import net.minecraft.util.EnumParticleTypes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SpawnParticleEvent extends CancellableEvent {
   @NotNull
   private final EntityFX entityFX;
   @Nullable
   private final EnumParticleTypes enumParticleTypes;

   public SpawnParticleEvent(@NotNull EntityFX entityFX, @Nullable EnumParticleTypes enumParticleTypes) {
      super(false, 1, null);
      this.entityFX = entityFX;
      this.enumParticleTypes = enumParticleTypes;
   }

   @NotNull
   public final EntityFX getEntityFX() {
      return this.entityFX;
   }

   @Nullable
   public final EnumParticleTypes getEnumParticleTypes() {
      return this.enumParticleTypes;
   }
}
