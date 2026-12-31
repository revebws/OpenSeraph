package si.seraph.mod.overlay;

import java.util.Comparator;
import java.util.UUID;

import kotlin.NoWhenBranchMatchedException;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.Session;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.api.HypixelData;
import si.seraph.mod.util.AsyncState;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.Done;
import si.seraph.mod.util.Error;
import si.seraph.mod.util.Loading;

public final class PlayerDataExtensions {
   @NotNull
   public static final String getNametagIcons(@NotNull PlayerData receiver) {
      Object unused = null;
      StringBuilder stringBuilder = new StringBuilder();
      if (receiver.isNicked()) {
         stringBuilder.append("" + EnumChatFormatting.YELLOW + 'Ⓝ');
      }

      if (receiver.isBlacklisted()) {
         stringBuilder.append("" + EnumChatFormatting.DARK_RED + '⚠');
      }

      if (receiver.isAutoblockFlagged()) {
         stringBuilder.append("" + EnumChatFormatting.RED + '⚑');
      }

      if (stringBuilder.length() != 0) {
         stringBuilder.insert(0, " ");
      }

      return stringBuilder.toString();
   }

   public static final boolean isSelf(@NotNull PlayerData receiver) {
      UUID selfUuid = ChatUtil.getSessionUuid();
      if (selfUuid != null) {
         UUID uUID = selfUuid;
         selfUuid = receiver.getResolvedUuid();
         if (selfUuid != null) {
            UUID playerUuid = selfUuid;
            return Intrinsics.areEqual(playerUuid, uUID);
         }
      }

      String receiverName = receiver.getName();
      Session session = ChatUtil.getMinecraft().getSession();
      return StringsKt.equals(receiverName, session != null ? session.getUsername() : null, true);
   }

   public static final boolean isInTabList(@NotNull PlayerData receiver) {
      UUID tabUuid = receiver.getTabUuid();
      if (tabUuid == null) {
         return false;
      } else {
         UUID uUID = tabUuid;
         NetHandlerPlayClient netHandlerPlayClient = ChatUtil.getMinecraft().getNetHandler();
         return (netHandlerPlayClient != null ? netHandlerPlayClient.getPlayerInfo(uUID) : null) != null;
      }
   }

   @NotNull
   public static final Comparator<PlayerData> createStatsComparator(@NotNull Comparator<HypixelData> comparator) {
      Function1 callback = player -> {
         int loadRank;
         if (((PlayerData)player).isNicked()) {
            loadRank = 0;
         } else {
            AsyncState asyncState = ((PlayerData)player).getHypixelData();
            if (asyncState instanceof Done) {
               HypixelData hypixelData = (HypixelData)((Done)asyncState).getValue();
               loadRank = 1;
            } else if (asyncState instanceof Error) {
               ((Error)asyncState).getError();
               loadRank = 3;
            } else {
               if (!(asyncState instanceof Loading)) {
                  throw new NoWhenBranchMatchedException();
               }

               loadRank = 2;
            }
         }

         return loadRank;
      };
      Comparator byLoadState = new BySelectorComparator(callback);
      Comparator byStats = ComparisonsKt.nullsLast(comparator);
      return new ThenByHypixelDataComparator(byLoadState, byStats);
   }
}
