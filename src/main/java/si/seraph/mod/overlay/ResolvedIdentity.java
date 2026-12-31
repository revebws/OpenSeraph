package si.seraph.mod.overlay;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.command.NicknamedPlayer;

public final class ResolvedIdentity {
   @NotNull
   private final String name;
   @NotNull
   private final PlayerIdSource id;
   @Nullable
   private final NicknamedPlayer nicknamedPlayer;

   public ResolvedIdentity(@NotNull String name, @NotNull PlayerIdSource id, @Nullable NicknamedPlayer nicknamedPlayer) {
      this.name = name;
      this.id = id;
      this.nicknamedPlayer = nicknamedPlayer;
   }

   @NotNull
   public final String getName() {
      return this.name;
   }

   @NotNull
   public final PlayerIdSource getId() {
      return this.id;
   }

   @Nullable
   public final NicknamedPlayer getNicknamedPlayer() {
      return this.nicknamedPlayer;
   }

   @NotNull
   public final String component1() {
      return this.name;
   }

   @NotNull
   public final PlayerIdSource component2() {
      return this.id;
   }

   @Nullable
   public final NicknamedPlayer component3() {
      return this.nicknamedPlayer;
   }

   @NotNull
   public final ResolvedIdentity copy(@NotNull String name, @NotNull PlayerIdSource id, @Nullable NicknamedPlayer nicknamedPlayer) {
      return new ResolvedIdentity(name, id, nicknamedPlayer);
   }

   @NotNull
   @Override
   public String toString() {
      return "ResolvedIdentity(name=" + this.name + ", id=" + this.id + ", nicknamedPlayer=" + this.nicknamedPlayer + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.name.hashCode();
      hash = hash * 31 + this.id.hashCode();
      return hash * 31 + (this.nicknamedPlayer == null ? 0 : this.nicknamedPlayer.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ResolvedIdentity)) {
         return false;
      } else {
         ResolvedIdentity resolvedIdentity = (ResolvedIdentity)other;
         if (!Intrinsics.areEqual(this.name, resolvedIdentity.name)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.id, resolvedIdentity.id) && Intrinsics.areEqual(this.nicknamedPlayer, resolvedIdentity.nicknamedPlayer);
         }
      }
   }
}
