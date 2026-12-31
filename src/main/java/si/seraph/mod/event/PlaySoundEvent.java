package si.seraph.mod.event;

import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.SoundEventAccessorComposite;
import org.jetbrains.annotations.NotNull;

public final class PlaySoundEvent extends CancellableEvent {
   @NotNull
   private final ISound sound;
   @NotNull
   private final SoundEventAccessorComposite accessor;

   public PlaySoundEvent(@NotNull ISound sound, @NotNull SoundEventAccessorComposite accessor) {
      super(false, 1, null);
      this.sound = sound;
      this.accessor = accessor;
   }

   @NotNull
   public final ISound getSound() {
      return this.sound;
   }

   @NotNull
   public final SoundEventAccessorComposite getAccessor() {
      return this.accessor;
   }
}
