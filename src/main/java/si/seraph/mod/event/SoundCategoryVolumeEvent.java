package si.seraph.mod.event;

public final class SoundCategoryVolumeEvent extends Event {
   private float volume;

   public SoundCategoryVolumeEvent(float volume) {
      super(false, 1, null);
      this.volume = volume;
   }

   public final float getVolume() {
      return this.volume;
   }

   public final void setVolume(float volume) {
      this.volume = volume;
   }
}
