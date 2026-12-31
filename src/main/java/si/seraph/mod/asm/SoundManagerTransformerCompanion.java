package si.seraph.mod.asm;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.SoundEventAccessorComposite;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.PlaySoundEvent;
import si.seraph.mod.event.SoundCategoryVolumeEvent;

public final class SoundManagerTransformerCompanion {

   private SoundManagerTransformerCompanion() {
   }

   @JvmStatic
   public final boolean onPlaySound(@Nullable SoundEventAccessorComposite soundEventAccessorComposite, @NotNull ISound iSound) {
      if (soundEventAccessorComposite == null) {
         return false;
      } else {
         PlaySoundEvent playSoundEvent = new PlaySoundEvent(iSound, soundEventAccessorComposite);
         Seraph.INSTANCE.getEventBus().post(playSoundEvent);
         return playSoundEvent.isCancelled();
      }
   }

   @JvmStatic
   public final float onCategoryVolume(float volume) {
      SoundCategoryVolumeEvent soundCategoryVolumeEvent = new SoundCategoryVolumeEvent(volume);
      Seraph.INSTANCE.getEventBus().post(soundCategoryVolumeEvent);
      return soundCategoryVolumeEvent.getVolume();
   }

   public SoundManagerTransformerCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
