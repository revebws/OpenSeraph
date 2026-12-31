package si.seraph.mod.plugin;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Waypoint {
   @NotNull
   private final String owner;
   @NotNull
   private final String name;
   private final double x;
   private final double y;
   private final double z;
   private final int colour;

   public Waypoint(@NotNull String owner, @NotNull String name, double x, double y, double z, int colour) {
      this.owner = owner;
      this.name = name;
      this.x = x;
      this.y = y;
      this.z = z;
      this.colour = colour;
   }

   @NotNull
   public final String getOwner() {
      return this.owner;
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

   public final int getColour() {
      return this.colour;
   }

   @NotNull
   public final String component1() {
      return this.owner;
   }

   @NotNull
   public final String component2() {
      return this.name;
   }

   public final double component3() {
      return this.x;
   }

   public final double component4() {
      return this.y;
   }

   public final double component5() {
      return this.z;
   }

   public final int component6() {
      return this.colour;
   }

   @NotNull
   public final Waypoint copy(@NotNull String owner, @NotNull String name, double x, double y, double z, int colour) {
      return new Waypoint(owner, name, x, y, z, colour);
   }

   @NotNull
   @Override
   public String toString() {
      return "Waypoint(owner=" + this.owner + ", name=" + this.name + ", x=" + this.x + ", y=" + this.y + ", z=" + this.z + ", colour=" + this.colour + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.owner.hashCode();
      hash = hash * 31 + this.name.hashCode();
      hash = hash * 31 + Double.hashCode(this.x);
      hash = hash * 31 + Double.hashCode(this.y);
      hash = hash * 31 + Double.hashCode(this.z);
      return hash * 31 + Integer.hashCode(this.colour);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Waypoint)) {
         return false;
      } else {
         Waypoint waypoint = (Waypoint)other;
         if (!Intrinsics.areEqual(this.owner, waypoint.owner)) {
            return false;
         } else if (!Intrinsics.areEqual(this.name, waypoint.name)) {
            return false;
         } else if (Double.compare(this.x, waypoint.x) != 0) {
            return false;
         } else if (Double.compare(this.y, waypoint.y) != 0) {
            return false;
         } else {
            return Double.compare(this.z, waypoint.z) == 0 && this.colour == waypoint.colour;
         }
      }
   }
}
