package si.seraph.mod.util;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Error implements AsyncState {
   @NotNull
   private final Throwable error;

   public Error(@NotNull Throwable error) {
      this.error = error;
   }

   @NotNull
   public final Throwable getError() {
      return this.error;
   }

   @NotNull
   public final Throwable component1() {
      return this.error;
   }

   @NotNull
   public final Error copy(@NotNull Throwable error) {
      return new Error(error);
   }

   public static Error copyDefault(Error error, Throwable throwable, int mask, Object unused) {
      if ((mask & 1) != 0) {
         throwable = error.error;
      }

      return error.copy(throwable);
   }

   @NotNull
   @Override
   public String toString() {
      return "Error(error=" + this.error + ')';
   }

   @Override
   public int hashCode() {
      return this.error.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Error)) {
         return false;
      } else {
         Error errorx = (Error)other;
         return Intrinsics.areEqual(this.error, errorx.error);
      }
   }
}
