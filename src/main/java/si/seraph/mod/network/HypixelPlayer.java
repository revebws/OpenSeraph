package si.seraph.mod.network;

import java.util.Map;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Serializable
public final class HypixelPlayer {
   @NotNull
   public static final HypixelPlayerCompanion Companion = new HypixelPlayerCompanion(null);
   @NotNull
   private final Map<String, Integer> achievements;
   @Nullable
   private final String monthlyPackageRank;
   @Nullable
   private final String monthlyRankColor;
   private final long networkExp;
   @Nullable
   private final String newPackageRank;
   @Nullable
   private final String rankPlusColor;
   @Nullable
   private final HypixelStats stats;
   @JvmField
   @NotNull
   private static final Lazy<KSerializer<Object>>[] childSerializerCache;

   public HypixelPlayer(
      @NotNull Map<String, Integer> achievements,
      @Nullable String monthlyPackageRank,
      @Nullable String monthlyRankColor,
      long networkExp,
      @Nullable String newPackageRank,
      @Nullable String rankPlusColor,
      @Nullable HypixelStats stats
   ) {
      this.achievements = achievements;
      this.monthlyPackageRank = monthlyPackageRank;
      this.monthlyRankColor = monthlyRankColor;
      this.networkExp = networkExp;
      this.newPackageRank = newPackageRank;
      this.rankPlusColor = rankPlusColor;
      this.stats = stats;
   }

   public HypixelPlayer(
      Map achievements,
      String monthlyPackageRank,
      String monthlyRankColor,
      long networkExp,
      String newPackageRank,
      String rankPlusColor,
      HypixelStats hypixelStats,
      int mask,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(
         ((mask & 1) != 0) ? MapsKt.emptyMap() : achievements,
         ((mask & 2) != 0) ? null : monthlyPackageRank,
         ((mask & 4) != 0) ? null : monthlyRankColor,
         ((mask & 8) != 0) ? 0L : networkExp,
         ((mask & 16) != 0) ? null : newPackageRank,
         ((mask & 32) != 0) ? null : rankPlusColor,
         ((mask & 64) != 0) ? null : hypixelStats
      );
   }

   @NotNull
   public final Map<String, Integer> getAchievements() {
      return this.achievements;
   }

   @Nullable
   public final String getMonthlyPackageRank() {
      return this.monthlyPackageRank;
   }

   @Nullable
   public final String getMonthlyRankColor() {
      return this.monthlyRankColor;
   }

   public final long getNetworkExp() {
      return this.networkExp;
   }

   @Nullable
   public final String getNewPackageRank() {
      return this.newPackageRank;
   }

   @Nullable
   public final String getRankPlusColor() {
      return this.rankPlusColor;
   }

   @Nullable
   public final HypixelStats getStats() {
      return this.stats;
   }

   @NotNull
   public final Map<String, Integer> component1() {
      return this.achievements;
   }

   @Nullable
   public final String component2() {
      return this.monthlyPackageRank;
   }

   @Nullable
   public final String component3() {
      return this.monthlyRankColor;
   }

   public final long component4() {
      return this.networkExp;
   }

   @Nullable
   public final String component5() {
      return this.newPackageRank;
   }

   @Nullable
   public final String component6() {
      return this.rankPlusColor;
   }

   @Nullable
   public final HypixelStats component7() {
      return this.stats;
   }

   @NotNull
   public final HypixelPlayer copy(
      @NotNull Map<String, Integer> achievements,
      @Nullable String monthlyPackageRank,
      @Nullable String monthlyRankColor,
      long networkExp,
      @Nullable String newPackageRank,
      @Nullable String rankPlusColor,
      @Nullable HypixelStats hypixelStats
   ) {
      return new HypixelPlayer(achievements, monthlyPackageRank, monthlyRankColor, networkExp, newPackageRank, rankPlusColor, hypixelStats);
   }

   @NotNull
   @Override
   public String toString() {
      return "HypixelPlayer(achievements="
         + this.achievements
         + ", monthlyPackageRank="
         + this.monthlyPackageRank
         + ", monthlyRankColor="
         + this.monthlyRankColor
         + ", networkExp="
         + this.networkExp
         + ", newPackageRank="
         + this.newPackageRank
         + ", rankPlusColor="
         + this.rankPlusColor
         + ", stats="
         + this.stats
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.achievements.hashCode();
      hash = hash * 31 + (this.monthlyPackageRank == null ? 0 : this.monthlyPackageRank.hashCode());
      hash = hash * 31 + (this.monthlyRankColor == null ? 0 : this.monthlyRankColor.hashCode());
      hash = hash * 31 + Long.hashCode(this.networkExp);
      hash = hash * 31 + (this.newPackageRank == null ? 0 : this.newPackageRank.hashCode());
      hash = hash * 31 + (this.rankPlusColor == null ? 0 : this.rankPlusColor.hashCode());
      return hash * 31 + (this.stats == null ? 0 : this.stats.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof HypixelPlayer)) {
         return false;
      } else {
         HypixelPlayer hypixelPlayer = (HypixelPlayer)other;
         if (!Intrinsics.areEqual(this.achievements, hypixelPlayer.achievements)) {
            return false;
         } else if (!Intrinsics.areEqual(this.monthlyPackageRank, hypixelPlayer.monthlyPackageRank)) {
            return false;
         } else if (!Intrinsics.areEqual(this.monthlyRankColor, hypixelPlayer.monthlyRankColor)) {
            return false;
         } else if (this.networkExp != hypixelPlayer.networkExp) {
            return false;
         } else if (!Intrinsics.areEqual(this.newPackageRank, hypixelPlayer.newPackageRank)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.rankPlusColor, hypixelPlayer.rankPlusColor) && Intrinsics.areEqual(this.stats, hypixelPlayer.stats);
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(HypixelPlayer hypixelPlayer, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      Lazy[] serializers = childSerializerCache;
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || !Intrinsics.areEqual(hypixelPlayer.achievements, MapsKt.emptyMap())) {
         compositeEncoder.encodeSerializableElement(
            serialDescriptor, 0, (SerializationStrategy<? super Map<String, Integer>>)serializers[0].getValue(), hypixelPlayer.achievements
         );
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || hypixelPlayer.monthlyPackageRank != null) {
         compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, hypixelPlayer.monthlyPackageRank);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || hypixelPlayer.monthlyRankColor != null) {
         compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, hypixelPlayer.monthlyRankColor);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || hypixelPlayer.networkExp != 0L) {
         compositeEncoder.encodeLongElement(serialDescriptor, 3, hypixelPlayer.networkExp);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 4) || hypixelPlayer.newPackageRank != null) {
         compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 4, StringSerializer.INSTANCE, hypixelPlayer.newPackageRank);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 5) || hypixelPlayer.rankPlusColor != null) {
         compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 5, StringSerializer.INSTANCE, hypixelPlayer.rankPlusColor);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 6) || hypixelPlayer.stats != null) {
         compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 6, HypixelStatsSerializer.INSTANCE, hypixelPlayer.stats);
      }
   }

   public HypixelPlayer(
      int mask,
      Map achievements,
      String monthlyPackageRank,
      String monthlyRankColor,
      long networkExp,
      String newPackageRank,
      String rankPlusColor,
      HypixelStats stats,
      SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, HypixelPlayerSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.achievements = MapsKt.emptyMap();
      } else {
         this.achievements = achievements;
      }

      if ((mask & 2) == 0) {
         this.monthlyPackageRank = null;
      } else {
         this.monthlyPackageRank = monthlyPackageRank;
      }

      if ((mask & 4) == 0) {
         this.monthlyRankColor = null;
      } else {
         this.monthlyRankColor = monthlyRankColor;
      }

      if ((mask & 8) == 0) {
         this.networkExp = 0L;
      } else {
         this.networkExp = networkExp;
      }

      if ((mask & 16) == 0) {
         this.newPackageRank = null;
      } else {
         this.newPackageRank = newPackageRank;
      }

      if ((mask & 32) == 0) {
         this.rankPlusColor = null;
      } else {
         this.rankPlusColor = rankPlusColor;
      }

      if ((mask & 64) == 0) {
         this.stats = null;
      } else {
         this.stats = stats;
      }
   }

   public HypixelPlayer() {
      this(null, null, null, 0L, null, null, null, 127, null);
   }

   public static final Lazy[] getChildSerializerCache() {
      return childSerializerCache;
   }

   static {
      Lazy[] serializers = new Lazy[]{
         LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> new LinkedHashMapSerializer<>(StringSerializer.INSTANCE, IntSerializer.INSTANCE)),
         null,
         null,
         null,
         null,
         null,
         null
      };
      childSerializerCache = serializers;
   }
}
