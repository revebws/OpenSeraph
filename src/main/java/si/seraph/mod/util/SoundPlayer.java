package si.seraph.mod.util;

import java.util.ArrayList;
import java.util.List;

import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.event.ClientTickPostEvent;
import si.seraph.mod.event.PlaySoundEvent;
import si.seraph.mod.event.SoundCategoryVolumeEvent;
import si.seraph.mod.event.Subscribe;

public final class SoundPlayer {
   @NotNull
   public static final SoundPlayer INSTANCE = new SoundPlayer();
   @NotNull
   private static final List<Sound> pendingSounds = new ArrayList<>();
   private static boolean playingModSound;

   private SoundPlayer() {
   }

   @Subscribe
   public final void onClientTick(@NotNull ClientTickPostEvent event) {
      if (!pendingSounds.isEmpty()) {
         playingModSound = true;
         List listx = pendingSounds;
         Function1 advanceSound = it -> {
            if (((Sound)it).getPlays() <= 0) {
               return true;
            } else {
               ((Sound)it).setCounter(((Sound)it).getCounter() + 1);
               if (((Sound)it).getCounter() >= ((Sound)it).getBetween()) {
                  int plays = ((Sound)it).getPlays();
                  ((Sound)it).setPlays(plays + -1);
                  ((Sound)it).setCounter(0);
                  ChatUtil.getMinecraft().thePlayer.playSound(((Sound)it).getName(), ((Sound)it).getVolume(), ((Sound)it).getPitch());
               }

               return false;
            }
         };
         listx.removeIf(sound -> (Boolean)advanceSound.invoke(sound));
         playingModSound = false;
      }
   }

   public final void play(@NotNull String sound, float volume, float pitch) {
      pendingSounds.add(new Sound(sound, volume, pitch, 1, 1, 0, 32, null));
   }

   public static void play$default(SoundPlayer self, String sound, float volume, float pitch, int mask, Object unused) {
      if ((mask & 2) != 0) {
         volume = 1.0F;
      }

      if ((mask & 4) != 0) {
         pitch = 1.0F;
      }

      self.play(sound, volume, pitch);
   }

   public final void playRepeated(@NotNull String sound, int plays, int between, float volume, float pitch) {
      pendingSounds.add(new Sound(sound, volume, pitch, between, plays, 0, 32, null));
   }

   @Subscribe(
      priority = 10000
   )
   public final void onSoundCategoryVolume(@NotNull SoundCategoryVolumeEvent event) {
      if (playingModSound) {
         event.setVolume(1.0F);
      }
   }

   @Subscribe(
      priority = 10000
   )
   public final void onPlaySound(@NotNull PlaySoundEvent event) {
      if (playingModSound) {
         event.setStopped(true);
      }
   }
}
