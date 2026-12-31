package si.seraph.mod.network;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Serializable
public final class BedwarsStats {
   @NotNull
   public static final BedwarsStatsCompanion Companion = new BedwarsStatsCompanion(null);
   private final int bedsBroken;
   private final int bedsLost;
   private final int deaths;
   private final int finalDeaths;
   private final int finalKills;
   private final int kills;
   private final int losses;
   private final int wins;
   @Nullable
   private final Integer winstreak;

   public BedwarsStats(int bedsBroken, int bedsLost, int deaths, int finalDeaths, int finalKills, int kills, int losses, int wins, @Nullable Integer winstreak) {
      this.bedsBroken = bedsBroken;
      this.bedsLost = bedsLost;
      this.deaths = deaths;
      this.finalDeaths = finalDeaths;
      this.finalKills = finalKills;
      this.kills = kills;
      this.losses = losses;
      this.wins = wins;
      this.winstreak = winstreak;
   }

   public BedwarsStats(
      int bedsBroken, int bedsLost, int deaths, int finalDeaths, int finalKills, int kills, int losses, int wins, Integer winstreak, int mask, DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(
         ((mask & 1) != 0) ? 0 : bedsBroken,
         ((mask & 2) != 0) ? 0 : bedsLost,
         ((mask & 4) != 0) ? 0 : deaths,
         ((mask & 8) != 0) ? 0 : finalDeaths,
         ((mask & 16) != 0) ? 0 : finalKills,
         ((mask & 32) != 0) ? 0 : kills,
         ((mask & 64) != 0) ? 0 : losses,
         ((mask & 128) != 0) ? 0 : wins,
         ((mask & 256) != 0) ? null : winstreak
      );
   }

   public final int getBedsBroken() {
      return this.bedsBroken;
   }

   public final int getBedsLost() {
      return this.bedsLost;
   }

   public final int getDeaths() {
      return this.deaths;
   }

   public final int getFinalDeaths() {
      return this.finalDeaths;
   }

   public final int getFinalKills() {
      return this.finalKills;
   }

   public final int getKills() {
      return this.kills;
   }

   public final int getLosses() {
      return this.losses;
   }

   public final int getWins() {
      return this.wins;
   }

   @Nullable
   public final Integer getWinstreak() {
      return this.winstreak;
   }

   public final int component1() {
      return this.bedsBroken;
   }

   public final int component2() {
      return this.bedsLost;
   }

   public final int component3() {
      return this.deaths;
   }

   public final int component4() {
      return this.finalDeaths;
   }

   public final int component5() {
      return this.finalKills;
   }

   public final int component6() {
      return this.kills;
   }

   public final int component7() {
      return this.losses;
   }

   public final int component8() {
      return this.wins;
   }

   @Nullable
   public final Integer component9() {
      return this.winstreak;
   }

   @NotNull
   public final BedwarsStats copy(int bedsBroken, int bedsLost, int deaths, int finalDeaths, int finalKills, int kills, int losses, int wins, @Nullable Integer winstreak) {
      return new BedwarsStats(bedsBroken, bedsLost, deaths, finalDeaths, finalKills, kills, losses, wins, winstreak);
   }

   @NotNull
   @Override
   public String toString() {
      return "BedwarsStats(bedsBroken="
         + this.bedsBroken
         + ", bedsLost="
         + this.bedsLost
         + ", deaths="
         + this.deaths
         + ", finalDeaths="
         + this.finalDeaths
         + ", finalKills="
         + this.finalKills
         + ", kills="
         + this.kills
         + ", losses="
         + this.losses
         + ", wins="
         + this.wins
         + ", winstreak="
         + this.winstreak
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = Integer.hashCode(this.bedsBroken);
      hash = hash * 31 + Integer.hashCode(this.bedsLost);
      hash = hash * 31 + Integer.hashCode(this.deaths);
      hash = hash * 31 + Integer.hashCode(this.finalDeaths);
      hash = hash * 31 + Integer.hashCode(this.finalKills);
      hash = hash * 31 + Integer.hashCode(this.kills);
      hash = hash * 31 + Integer.hashCode(this.losses);
      hash = hash * 31 + Integer.hashCode(this.wins);
      return hash * 31 + (this.winstreak == null ? 0 : this.winstreak.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof BedwarsStats)) {
         return false;
      } else {
         BedwarsStats bedwarsStats = (BedwarsStats)other;
         if (this.bedsBroken != bedwarsStats.bedsBroken) {
            return false;
         } else if (this.bedsLost != bedwarsStats.bedsLost) {
            return false;
         } else if (this.deaths != bedwarsStats.deaths) {
            return false;
         } else if (this.finalDeaths != bedwarsStats.finalDeaths) {
            return false;
         } else if (this.finalKills != bedwarsStats.finalKills) {
            return false;
         } else if (this.kills != bedwarsStats.kills) {
            return false;
         } else if (this.losses != bedwarsStats.losses) {
            return false;
         } else {
            return this.wins == bedwarsStats.wins && Intrinsics.areEqual(this.winstreak, bedwarsStats.winstreak);
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(BedwarsStats bedwarsStats, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || bedwarsStats.bedsBroken != 0) {
         compositeEncoder.encodeIntElement(serialDescriptor, 0, bedwarsStats.bedsBroken);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || bedwarsStats.bedsLost != 0) {
         compositeEncoder.encodeIntElement(serialDescriptor, 1, bedwarsStats.bedsLost);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || bedwarsStats.deaths != 0) {
         compositeEncoder.encodeIntElement(serialDescriptor, 2, bedwarsStats.deaths);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || bedwarsStats.finalDeaths != 0) {
         compositeEncoder.encodeIntElement(serialDescriptor, 3, bedwarsStats.finalDeaths);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 4) || bedwarsStats.finalKills != 0) {
         compositeEncoder.encodeIntElement(serialDescriptor, 4, bedwarsStats.finalKills);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 5) || bedwarsStats.kills != 0) {
         compositeEncoder.encodeIntElement(serialDescriptor, 5, bedwarsStats.kills);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 6) || bedwarsStats.losses != 0) {
         compositeEncoder.encodeIntElement(serialDescriptor, 6, bedwarsStats.losses);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 7) || bedwarsStats.wins != 0) {
         compositeEncoder.encodeIntElement(serialDescriptor, 7, bedwarsStats.wins);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 8) || bedwarsStats.winstreak != null) {
         compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 8, IntSerializer.INSTANCE, bedwarsStats.winstreak);
      }
   }

   public BedwarsStats(
      int mask,
      int bedsBroken,
      int bedsLost,
      int deaths,
      int finalDeaths,
      int finalKills,
      int kills,
      int losses,
      int wins,
      Integer winstreak,
      SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, BedwarsStatsSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.bedsBroken = 0;
      } else {
         this.bedsBroken = bedsBroken;
      }

      if ((mask & 2) == 0) {
         this.bedsLost = 0;
      } else {
         this.bedsLost = bedsLost;
      }

      if ((mask & 4) == 0) {
         this.deaths = 0;
      } else {
         this.deaths = deaths;
      }

      if ((mask & 8) == 0) {
         this.finalDeaths = 0;
      } else {
         this.finalDeaths = finalDeaths;
      }

      if ((mask & 16) == 0) {
         this.finalKills = 0;
      } else {
         this.finalKills = finalKills;
      }

      if ((mask & 32) == 0) {
         this.kills = 0;
      } else {
         this.kills = kills;
      }

      if ((mask & 64) == 0) {
         this.losses = 0;
      } else {
         this.losses = losses;
      }

      if ((mask & 128) == 0) {
         this.wins = 0;
      } else {
         this.wins = wins;
      }

      if ((mask & 256) == 0) {
         this.winstreak = null;
      } else {
         this.winstreak = winstreak;
      }
   }

   public BedwarsStats() {
      this(0, 0, 0, 0, 0, 0, 0, 0, null, 511, null);
   }
}
