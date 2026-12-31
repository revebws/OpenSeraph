package si.seraph.mod.api;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Adopt implements KeySyncAction {
   @NotNull
   private final String key;

   public Adopt(@NotNull String key) {
      this.key = key;
   }

   @NotNull
   public final String getKey() {
      return this.key;
   }

   @NotNull
   public final String component1() {
      return this.key;
   }

   @NotNull
   public final Adopt copy(@NotNull String key) {
      return new Adopt(key);
   }

   public static Adopt copyWithDefaults(Adopt adopt, String key, int mask, Object unused) {
      if ((mask & 1) != 0) {
         key = adopt.key;
      }

      return adopt.copy(key);
   }

   @NotNull
   @Override
   public String toString() {
      return "Adopt(key=" + this.key + ')';
   }

   @Override
   public int hashCode() {
      return this.key.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Adopt)) {
         return false;
      } else {
         Adopt adopt = (Adopt)other;
         return Intrinsics.areEqual(this.key, adopt.key);
      }
   }
}
