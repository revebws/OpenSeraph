package si.seraph.mod.overlay;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class DenickCache {
   @NotNull
   private final String name;
   private final boolean isNick;
   @Nullable
   private final String realName;

   public DenickCache(@NotNull String name, boolean isNick, @Nullable String realName) {
      this.name = name;
      this.isNick = isNick;
      this.realName = realName;
   }

   @NotNull
   public final String getName() {
      return this.name;
   }

   public final boolean isNick() {
      return this.isNick;
   }

   @Nullable
   public final String getRealName() {
      return this.realName;
   }

   @NotNull
   public final String component1() {
      return this.name;
   }

   public final boolean component2() {
      return this.isNick;
   }

   @Nullable
   public final String component3() {
      return this.realName;
   }

   @NotNull
   public final DenickCache copy(@NotNull String name, boolean isNick, @Nullable String realName) {
      return new DenickCache(name, isNick, realName);
   }

   @NotNull
   @Override
   public String toString() {
      return "DenickCache(name=" + this.name + ", isNick=" + this.isNick + ", realName=" + this.realName + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.name.hashCode();
      hash = hash * 31 + Boolean.hashCode(this.isNick);
      return hash * 31 + (this.realName == null ? 0 : this.realName.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof DenickCache)) {
         return false;
      } else {
         DenickCache denickCache = (DenickCache)other;
         if (!Intrinsics.areEqual(this.name, denickCache.name)) {
            return false;
         } else {
            return this.isNick == denickCache.isNick && Intrinsics.areEqual(this.realName, denickCache.realName);
         }
      }
   }
}
