package si.seraph.mod.api;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Failed implements DevicePollResult {
   @NotNull
   private final String reason;

   public Failed(@NotNull String reason) {
      this.reason = reason;
   }

   @NotNull
   public final String getReason() {
      return this.reason;
   }

   @NotNull
   public final String component1() {
      return this.reason;
   }

   @NotNull
   public final Failed copy(@NotNull String reason) {
      return new Failed(reason);
   }

   public static Failed copyWithDefaults(Failed failed, String reason, int mask, Object unused) {
      if ((mask & 1) != 0) {
         reason = failed.reason;
      }

      return failed.copy(reason);
   }

   @NotNull
   @Override
   public String toString() {
      return "Failed(reason=" + this.reason + ')';
   }

   @Override
   public int hashCode() {
      return this.reason.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Failed)) {
         return false;
      } else {
         Failed failed = (Failed)other;
         return Intrinsics.areEqual(this.reason, failed.reason);
      }
   }
}
