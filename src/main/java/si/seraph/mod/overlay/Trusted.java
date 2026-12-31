package si.seraph.mod.overlay;

import java.util.UUID;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Trusted implements PlayerIdSource {
   @NotNull
   private final UUID id;

   public Trusted(@NotNull UUID id) {
      this.id = id;
   }

   @NotNull
   public final UUID getId() {
      return this.id;
   }

   @NotNull
   public final UUID component1() {
      return this.id;
   }

   @NotNull
   public final Trusted copy(@NotNull UUID id) {
      return new Trusted(id);
   }

   public static Trusted copyDefault(Trusted trusted, UUID uuid, int mask, Object unused) {
      if ((mask & 1) != 0) {
         uuid = trusted.id;
      }

      return trusted.copy(uuid);
   }

   @NotNull
   @Override
   public String toString() {
      return "Trusted(id=" + this.id + ')';
   }

   @Override
   public int hashCode() {
      return this.id.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Trusted)) {
         return false;
      } else {
         Trusted trusted = (Trusted)other;
         return Intrinsics.areEqual(this.id, trusted.id);
      }
   }
}
