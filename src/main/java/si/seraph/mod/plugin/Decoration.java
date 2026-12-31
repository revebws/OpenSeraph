package si.seraph.mod.plugin;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class Decoration {
   @NotNull
   private final String prefix;
   @NotNull
   private final String suffix;

   public Decoration(@NotNull String prefix, @NotNull String suffix) {
      this.prefix = prefix;
      this.suffix = suffix;
   }

   @NotNull
   public final String getPrefix() {
      return this.prefix;
   }

   @NotNull
   public final String getSuffix() {
      return this.suffix;
   }

   @NotNull
   public final String component1() {
      return this.prefix;
   }

   @NotNull
   public final String component2() {
      return this.suffix;
   }

   @NotNull
   public final Decoration copy(@NotNull String prefix, @NotNull String suffix) {
      return new Decoration(prefix, suffix);
   }

   public static Decoration copyWithDefaults(Decoration decoration, String prefix, String suffix, int mask, Object unused) {
      if ((mask & 1) != 0) {
         prefix = decoration.prefix;
      }

      if ((mask & 2) != 0) {
         suffix = decoration.suffix;
      }

      return decoration.copy(prefix, suffix);
   }

   @NotNull
   @Override
   public String toString() {
      return "Decoration(prefix=" + this.prefix + ", suffix=" + this.suffix + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.prefix.hashCode();
      return hash * 31 + this.suffix.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Decoration)) {
         return false;
      } else {
         Decoration decoration = (Decoration)other;
         return Intrinsics.areEqual(this.prefix, decoration.prefix) && Intrinsics.areEqual(this.suffix, decoration.suffix);
      }
   }
}
