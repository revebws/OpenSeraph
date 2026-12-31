package si.seraph.mod.util;

import java.util.List;
import java.util.UUID;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PartyInfo {
   private final boolean inParty;
   @Nullable
   private final UUID leader;
   @NotNull
   private final List<PartyMemberInfo> members;

   public PartyInfo(boolean inParty, @Nullable UUID leader, @NotNull List<PartyMemberInfo> members) {
      this.inParty = inParty;
      this.leader = leader;
      this.members = members;
   }

   public final boolean isInParty() {
      return this.inParty;
   }

   @Nullable
   public final UUID getLeader() {
      return this.leader;
   }

   @NotNull
   public final List<PartyMemberInfo> getMembers() {
      return this.members;
   }

   public final boolean component1() {
      return this.inParty;
   }

   @Nullable
   public final UUID component2() {
      return this.leader;
   }

   @NotNull
   public final List<PartyMemberInfo> component3() {
      return this.members;
   }

   @NotNull
   public final PartyInfo copy(boolean inParty, @Nullable UUID uuid, @NotNull List<PartyMemberInfo> members) {
      return new PartyInfo(inParty, uuid, members);
   }

   @NotNull
   @Override
   public String toString() {
      return "PartyInfo(inParty=" + this.inParty + ", leader=" + this.leader + ", members=" + this.members + ')';
   }

   @Override
   public int hashCode() {
      int hash = Boolean.hashCode(this.inParty);
      hash = hash * 31 + (this.leader == null ? 0 : this.leader.hashCode());
      return hash * 31 + this.members.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof PartyInfo)) {
         return false;
      } else {
         PartyInfo partyInfo = (PartyInfo)other;
         if (this.inParty != partyInfo.inParty) {
            return false;
         } else {
            return Intrinsics.areEqual(this.leader, partyInfo.leader) && Intrinsics.areEqual(this.members, partyInfo.members);
         }
      }
   }
}
