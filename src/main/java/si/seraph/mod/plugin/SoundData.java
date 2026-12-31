package si.seraph.mod.plugin;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@PluginNamedType(
   name = "sound",
   type = SoundData.class
)
public final class SoundData {
   @NotNull
   private final String name;
   private final double x;
   private final double y;
   private final double z;
   private final float volume;
   private final float pitch;

   public SoundData(@NotNull String name, double x, double y, double z, float volume, float pitch) {
      this.name = name;
      this.x = x;
      this.y = y;
      this.z = z;
      this.volume = volume;
      this.pitch = pitch;
   }

   @NotNull
   public final String getName() {
      return this.name;
   }

   public final double getX() {
      return this.x;
   }

   public final double getY() {
      return this.y;
   }

   public final double getZ() {
      return this.z;
   }

   public final float getVolume() {
      return this.volume;
   }

   public final float getPitch() {
      return this.pitch;
   }

   @NotNull
   public final String component1() {
      return this.name;
   }

   public final double component2() {
      return this.x;
   }

   public final double component3() {
      return this.y;
   }

   public final double component4() {
      return this.z;
   }

   public final float component5() {
      return this.volume;
   }

   public final float component6() {
      return this.pitch;
   }

   @NotNull
   public final SoundData copy(@NotNull String name, double x, double y, double z, float volume, float pitch) {
      return new SoundData(name, x, y, z, volume, pitch);
   }

   @NotNull
   @Override
   public String toString() {
      return "SoundData(name=" + this.name + ", x=" + this.x + ", y=" + this.y + ", z=" + this.z + ", volume=" + this.volume + ", pitch=" + this.pitch + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.name.hashCode();
      hash = hash * 31 + Double.hashCode(this.x);
      hash = hash * 31 + Double.hashCode(this.y);
      hash = hash * 31 + Double.hashCode(this.z);
      hash = hash * 31 + Float.hashCode(this.volume);
      return hash * 31 + Float.hashCode(this.pitch);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof SoundData)) {
         return false;
      } else {
         SoundData soundData = (SoundData)other;
         if (!Intrinsics.areEqual(this.name, soundData.name)) {
            return false;
         } else if (Double.compare(this.x, soundData.x) != 0) {
            return false;
         } else if (Double.compare(this.y, soundData.y) != 0) {
            return false;
         } else if (Double.compare(this.z, soundData.z) != 0) {
            return false;
         } else {
            return Float.compare(this.volume, soundData.volume) == 0 && Float.compare(this.pitch, soundData.pitch) == 0;
         }
      }
   }
}
