package si.seraph.mod.network;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Serializable
public final class HypixelStats {
   @NotNull
   public static final HypixelStatsCompanion Companion = new HypixelStatsCompanion(null);
   @Nullable
   private final BedwarsStats bedwars;
   @Nullable
   private final DuelsStats duels;
   @Nullable
   private final SkywarsStats skywars;

   public HypixelStats(@Nullable BedwarsStats bedwars, @Nullable DuelsStats duels, @Nullable SkywarsStats skywars) {
      this.bedwars = bedwars;
      this.duels = duels;
      this.skywars = skywars;
   }

   public HypixelStats(BedwarsStats bedwarsStats, DuelsStats duelsStats, SkywarsStats skywarsStats, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(((mask & 1) != 0) ? null : bedwarsStats, ((mask & 2) != 0) ? null : duelsStats, ((mask & 4) != 0) ? null : skywarsStats);
   }

   @Nullable
   public final BedwarsStats getBedwars() {
      return this.bedwars;
   }

   @Nullable
   public final DuelsStats getDuels() {
      return this.duels;
   }

   @Nullable
   public final SkywarsStats getSkywars() {
      return this.skywars;
   }

   @Nullable
   public final BedwarsStats component1() {
      return this.bedwars;
   }

   @Nullable
   public final DuelsStats component2() {
      return this.duels;
   }

   @Nullable
   public final SkywarsStats component3() {
      return this.skywars;
   }

   @NotNull
   public final HypixelStats copy(@Nullable BedwarsStats bedwarsStats, @Nullable DuelsStats duelsStats, @Nullable SkywarsStats skywarsStats) {
      return new HypixelStats(bedwarsStats, duelsStats, skywarsStats);
   }

   @NotNull
   @Override
   public String toString() {
      return "HypixelStats(bedwars=" + this.bedwars + ", duels=" + this.duels + ", skywars=" + this.skywars + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.bedwars == null ? 0 : this.bedwars.hashCode();
      hash = hash * 31 + (this.duels == null ? 0 : this.duels.hashCode());
      return hash * 31 + (this.skywars == null ? 0 : this.skywars.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof HypixelStats)) {
         return false;
      } else {
         HypixelStats hypixelStats = (HypixelStats)other;
         if (!Intrinsics.areEqual(this.bedwars, hypixelStats.bedwars)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.duels, hypixelStats.duels) && Intrinsics.areEqual(this.skywars, hypixelStats.skywars);
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(HypixelStats hypixelStats, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || hypixelStats.bedwars != null) {
         compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 0, BedwarsStatsSerializer.INSTANCE, hypixelStats.bedwars);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || hypixelStats.duels != null) {
         compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 1, DuelsStatsSerializer.INSTANCE, hypixelStats.duels);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || hypixelStats.skywars != null) {
         compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 2, SkywarsStatsSerializer.INSTANCE, hypixelStats.skywars);
      }
   }

   public HypixelStats(int mask, BedwarsStats bedwars, DuelsStats duels, SkywarsStats skywars, SerializationConstructorMarker serializationConstructorMarker) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, HypixelStatsSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.bedwars = null;
      } else {
         this.bedwars = bedwars;
      }

      if ((mask & 2) == 0) {
         this.duels = null;
      } else {
         this.duels = duels;
      }

      if ((mask & 4) == 0) {
         this.skywars = null;
      } else {
         this.skywars = skywars;
      }
   }

   public HypixelStats() {
      this(null, null, null, 7, null);
   }
}
