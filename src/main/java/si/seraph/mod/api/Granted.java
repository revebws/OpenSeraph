package si.seraph.mod.api;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Granted implements DevicePollResult {
   @NotNull
   private final TokenGrant grant;

   public Granted(@NotNull TokenGrant grant) {
      this.grant = grant;
   }

   @NotNull
   public final TokenGrant getGrant() {
      return this.grant;
   }

   @NotNull
   public final TokenGrant component1() {
      return this.grant;
   }

   @NotNull
   public final Granted copy(@NotNull TokenGrant grant) {
      return new Granted(grant);
   }

   public static Granted copyWithDefaults(Granted granted, TokenGrant tokenGrant, int mask, Object unused) {
      if ((mask & 1) != 0) {
         tokenGrant = granted.grant;
      }

      return granted.copy(tokenGrant);
   }

   @NotNull
   @Override
   public String toString() {
      return "Granted(grant=" + this.grant + ')';
   }

   @Override
   public int hashCode() {
      return this.grant.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Granted)) {
         return false;
      } else {
         Granted granted = (Granted)other;
         return Intrinsics.areEqual(this.grant, granted.grant);
      }
   }
}
