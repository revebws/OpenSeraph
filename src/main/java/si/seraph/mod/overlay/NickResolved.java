package si.seraph.mod.overlay;

import java.util.UUID;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class NickResolved implements PlayerIdSource {
   @NotNull
   private final UUID id;

   public NickResolved(@NotNull UUID id) {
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
   public final NickResolved copy(@NotNull UUID id) {
      return new NickResolved(id);
   }

   public static NickResolved copyDefault(NickResolved nickResolved, UUID uuid, int mask, Object unused) {
      if ((mask & 1) != 0) {
         uuid = nickResolved.id;
      }

      return nickResolved.copy(uuid);
   }

   @NotNull
   @Override
   public String toString() {
      return "NickResolved(id=" + this.id + ')';
   }

   @Override
   public int hashCode() {
      return this.id.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof NickResolved)) {
         return false;
      } else {
         NickResolved nickResolved = (NickResolved)other;
         return Intrinsics.areEqual(this.id, nickResolved.id);
      }
   }
}
