package si.seraph.mod.util;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Done<T> implements AsyncState<T> {
   private final T value;
   private static final String TO_STRING_PREFIX = "Done(value=";

   public Done(T value) {
      this.value = value;
   }

   public final T getValue() {
      return this.value;
   }

   public final T component1() {
      return this.value;
   }

   @NotNull
   public final Done<T> copy(T value) {
      return new Done<>(value);
   }

   public static Done copyDefault(Done done, Object value, int mask, Object unused) {
      if ((mask & 1) != 0) {
         value = done.value;
      }

      return done.copy(value);
   }

   @NotNull
   @Override
   public String toString() {
      return TO_STRING_PREFIX + this.value + ')';
   }

   @Override
   public int hashCode() {
      return this.value == null ? 0 : this.value.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Done)) {
         return false;
      } else {
         Done done = (Done)other;
         return Intrinsics.areEqual(this.value, done.value);
      }
   }
}
