package si.seraph.mod.plugin;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@PluginNamedType(
   name = "particle",
   type = ParticleData.class
)
public final class ParticleData {
   @NotNull
   private final String name;
   private final double x;
   private final double y;
   private final double z;
   private final int count;

   public ParticleData(@NotNull String name, double x, double y, double z, int count) {
      this.name = name;
      this.x = x;
      this.y = y;
      this.z = z;
      this.count = count;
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

   public final int getCount() {
      return this.count;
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

   public final int component5() {
      return this.count;
   }

   @NotNull
   public final ParticleData copy(@NotNull String name, double x, double y, double z, int count) {
      return new ParticleData(name, x, y, z, count);
   }

   @NotNull
   @Override
   public String toString() {
      return "ParticleData(name=" + this.name + ", x=" + this.x + ", y=" + this.y + ", z=" + this.z + ", count=" + this.count + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.name.hashCode();
      hash = hash * 31 + Double.hashCode(this.x);
      hash = hash * 31 + Double.hashCode(this.y);
      hash = hash * 31 + Double.hashCode(this.z);
      return hash * 31 + Integer.hashCode(this.count);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ParticleData)) {
         return false;
      } else {
         ParticleData particleData = (ParticleData)other;
         if (!Intrinsics.areEqual(this.name, particleData.name)) {
            return false;
         } else if (Double.compare(this.x, particleData.x) != 0) {
            return false;
         } else if (Double.compare(this.y, particleData.y) != 0) {
            return false;
         } else {
            return Double.compare(this.z, particleData.z) == 0 && this.count == particleData.count;
         }
      }
   }
}
