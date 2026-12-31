package si.seraph.mod.plugin;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PartyMemberData {
   @NotNull
   private final String uuid;
   @NotNull
   private final String role;

   public PartyMemberData(@NotNull String uuid, @NotNull String role) {
      this.uuid = uuid;
      this.role = role;
   }

   @NotNull
   public final String getUuid() {
      return this.uuid;
   }

   @NotNull
   public final String getRole() {
      return this.role;
   }

   @NotNull
   public final String component1() {
      return this.uuid;
   }

   @NotNull
   public final String component2() {
      return this.role;
   }

   @NotNull
   public final PartyMemberData copy(@NotNull String uuid, @NotNull String role) {
      return new PartyMemberData(uuid, role);
   }

   @NotNull
   @Override
   public String toString() {
      return "PartyMemberData(uuid=" + this.uuid + ", role=" + this.role + ')';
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
      } else if (!(other instanceof PartyMemberData)) {
         return false;
      } else {
         PartyMemberData partyMemberData = (PartyMemberData)other;
         return Intrinsics.areEqual(this.uuid, partyMemberData.uuid) && Intrinsics.areEqual(this.role, partyMemberData.role);
      }
   }
}
