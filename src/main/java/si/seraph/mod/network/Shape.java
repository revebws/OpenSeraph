package si.seraph.mod.network;

import java.util.List;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class Shape {
   private final boolean dontReply;
   @NotNull
   private final List<String> options;

   public Shape(boolean dontReply, @NotNull List<String> options) {
      this.dontReply = dontReply;
      this.options = options;
   }

   public final boolean isDontReply() {
      return this.dontReply;
   }

   @NotNull
   public final List<String> getOptions() {
      return this.options;
   }

   public final boolean component1() {
      return this.dontReply;
   }

   @NotNull
   public final List<String> component2() {
      return this.options;
   }

   @NotNull
   public final Shape copy(boolean dontReply, @NotNull List<String> options) {
      return new Shape(dontReply, options);
   }

   public static Shape copyWithDefaults(Shape shape, boolean dontReply, List options, int mask, Object unused) {
      if ((mask & 1) != 0) {
         dontReply = shape.dontReply;
      }

      if ((mask & 2) != 0) {
         options = shape.options;
      }

      return shape.copy(dontReply, options);
   }

   @NotNull
   @Override
   public String toString() {
      return "Shape(dontReply=" + this.dontReply + ", options=" + this.options + ')';
   }

   @Override
   public int hashCode() {
      int hash = Boolean.hashCode(this.dontReply);
      return hash * 31 + this.options.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Shape)) {
         return false;
      } else {
         Shape shape = (Shape)other;
         return this.dontReply == shape.dontReply && Intrinsics.areEqual(this.options, shape.options);
      }
   }
}
