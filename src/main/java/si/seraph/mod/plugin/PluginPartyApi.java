package si.seraph.mod.plugin;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.util.PartyInfo;
import si.seraph.mod.util.PartyMemberInfo;

public final class PluginPartyApi {
   private final PartyInfo getPartyInfo() {
      return Seraph.INSTANCE.getGameModeInfo().getPartyInfo();
   }

   public final boolean isInParty() {
      return this.getPartyInfo().isInParty();
   }

   @Nullable
   public final String getLeader() {
      UUID uUID = this.getPartyInfo().getLeader();
      return uUID != null ? uUID.toString() : null;
   }

   @NotNull
   public final List<PartyMemberData> getMembers() {
      boolean unused = false;
      Iterable members = this.getPartyInfo().getMembers();
      ArrayList memberData = new ArrayList(CollectionsKt.collectionSizeOrDefault(members, 10));

      for (Object member : members) {
         PartyMemberInfo partyMemberInfo = (PartyMemberInfo)member;
         memberData.add(new PartyMemberData(partyMemberInfo.getUuid().toString(), partyMemberInfo.getRole()));
      }

      return memberData;
   }

   public final int getSize() {
      return this.getPartyInfo().getMembers().size();
   }

   @Nullable
   public final String getRole(@NotNull String nameOrId) {
      UUID playerId = PlayerIdResolver.resolvePlayerId(nameOrId);
      if (playerId == null) {
         return null;
      } else {
         UUID uUID = playerId;
         Iterable members = this.getPartyInfo().getMembers();
         Iterator iterator = members.iterator();
         PartyMemberInfo member;

         while (true) {
            if (iterator.hasNext()) {
               PartyMemberInfo partyMemberInfo = (PartyMemberInfo)iterator.next();
               if (!Intrinsics.areEqual(partyMemberInfo.getUuid(), uUID)) {
                  continue;
               }

               member = partyMemberInfo;
               break;
            }

            member = null;
            break;
         }

         return member != null ? member.getRole() : null;
      }
   }

   public final boolean isLeader(@NotNull String nameOrId) {
      return Intrinsics.areEqual(this.getRole(nameOrId), "LEADER");
   }

   public final boolean refresh() {
      return Seraph.INSTANCE.getGameModeInfo().requestPartyInfo();
   }
}
