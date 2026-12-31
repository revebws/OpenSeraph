package si.seraph.mod.api;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Publish implements KeySyncAction {
   @NotNull
   private final String key;

   public Publish(@NotNull String key) {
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
   public final Publish copy(@NotNull String key) {
      return new Publish(key);
   }

   public static Publish copyWithDefaults(Publish publish, String key, int mask, Object unused) {
      if ((mask & 1) != 0) {
         key = publish.key;
      }

      return publish.copy(key);
   }

   @NotNull
   @Override
   public String toString() {
      return "Publish(key=" + this.key + ')';
   }

   @Override
   public int hashCode() {
      return this.key.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Publish)) {
         return false;
      } else {
         Publish publish = (Publish)other;
         return Intrinsics.areEqual(this.key, publish.key);
      }
   }
}
