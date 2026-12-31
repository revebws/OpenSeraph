package si.seraph.mod.util;

import java.util.UUID;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PartyMemberInfo {
   @NotNull
   private final UUID uuid;
   @NotNull
   private final String role;

   public PartyMemberInfo(@NotNull UUID uuid, @NotNull String role) {
      this.uuid = uuid;
      this.role = role;
   }

   @NotNull
   public final UUID getUuid() {
      return this.uuid;
   }

   @NotNull
   public final String getRole() {
      return this.role;
   }

   @NotNull
   public final UUID component1() {
      return this.uuid;
   }

   @NotNull
   public final String component2() {
      return this.role;
   }

   @NotNull
   public final PartyMemberInfo copy(@NotNull UUID uuid, @NotNull String role) {
      return new PartyMemberInfo(uuid, role);
   }

   @NotNull
   @Override
   public String toString() {
      return "PartyMemberInfo(uuid=" + this.uuid + ", role=" + this.role + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.uuid.hashCode();
      return hash * 31 + this.role.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof PartyMemberInfo)) {
         return false;
      } else {
         PartyMemberInfo partyMemberInfo = (PartyMemberInfo)other;
         return Intrinsics.areEqual(this.uuid, partyMemberInfo.uuid) && Intrinsics.areEqual(this.role, partyMemberInfo.role);
      }
   }
}
