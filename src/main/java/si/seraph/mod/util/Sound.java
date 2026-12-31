package si.seraph.mod.util;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class Sound {
   @NotNull
   private final String name;
   private final float volume;
   private final float pitch;
   private final int between;
   private int plays;
   private int counter;

   public Sound(@NotNull String name, float volume, float pitch, int between, int plays, int counter) {
      this.name = name;
      this.volume = volume;
      this.pitch = pitch;
      this.between = between;
      this.plays = plays;
      this.counter = counter;
   }

   public Sound(String name, float volume, float pitch, int between, int plays, int counter, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(name, volume, pitch, between, plays, ((mask & 32) != 0) ? between : counter);
   }

   @NotNull
   public final String getName() {
      return this.name;
   }

   public final float getVolume() {
      return this.volume;
   }

   public final float getPitch() {
      return this.pitch;
   }

   public final int getBetween() {
      return this.between;
   }

   public final int getPlays() {
      return this.plays;
   }

   public final void setPlays(int plays) {
      this.plays = plays;
   }

   public final int getCounter() {
      return this.counter;
   }

   public final void setCounter(int counter) {
      this.counter = counter;
   }

   @NotNull
   public final String component1() {
      return this.name;
   }

   public final float component2() {
      return this.volume;
   }

   public final float component3() {
      return this.pitch;
   }

   public final int component4() {
      return this.between;
   }

   public final int component5() {
      return this.plays;
   }

   public final int component6() {
      return this.counter;
   }

   @NotNull
   public final Sound copy(@NotNull String name, float volume, float pitch, int between, int plays, int counter) {
      return new Sound(name, volume, pitch, between, plays, counter);
   }

   @NotNull
   @Override
   public String toString() {
      return "Sound(name="
         + this.name
         + ", volume="
         + this.volume
         + ", pitch="
         + this.pitch
         + ", between="
         + this.between
         + ", plays="
         + this.plays
         + ", counter="
         + this.counter
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.name.hashCode();
      hash = hash * 31 + Float.hashCode(this.volume);
      hash = hash * 31 + Float.hashCode(this.pitch);
      hash = hash * 31 + Integer.hashCode(this.between);
      hash = hash * 31 + Integer.hashCode(this.plays);
      return hash * 31 + Integer.hashCode(this.counter);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Sound)) {
         return false;
      } else {
         Sound sound = (Sound)other;
         if (!Intrinsics.areEqual(this.name, sound.name)) {
            return false;
         } else if (Float.compare(this.volume, sound.volume) != 0) {
            return false;
         } else if (Float.compare(this.pitch, sound.pitch) != 0) {
            return false;
         } else if (this.between != sound.between) {
            return false;
         } else {
            return this.plays == sound.plays && this.counter == sound.counter;
         }
      }
   }
}
