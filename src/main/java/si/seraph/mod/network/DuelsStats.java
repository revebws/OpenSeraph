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
public final class DuelsStats {
   @NotNull
   public static final DuelsStatsCompanion Companion = new DuelsStatsCompanion(null);
   @Nullable
   private final Integer currentWinstreak;
   private final int deaths;
   private final int kills;
   private final int losses;
   private final int wins;

   public DuelsStats(@Nullable Integer currentWinstreak, int deaths, int kills, int losses, int wins) {
      this.currentWinstreak = currentWinstreak;
      this.deaths = deaths;
      this.kills = kills;
      this.losses = losses;
      this.wins = wins;
   }

   public DuelsStats(Integer currentWinstreak, int deaths, int kills, int losses, int wins, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(((mask & 1) != 0) ? null : currentWinstreak, ((mask & 2) != 0) ? 0 : deaths, ((mask & 4) != 0) ? 0 : kills, ((mask & 8) != 0) ? 0 : losses, ((mask & 16) != 0) ? 0 : wins);
   }

   @Nullable
   public final Integer getCurrentWinstreak() {
      return this.currentWinstreak;
   }

   public final int getDeaths() {
      return this.deaths;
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
   public final Integer component1() {
      return this.currentWinstreak;
   }

   public final int component2() {
      return this.deaths;
   }

   public final int component3() {
      return this.kills;
   }

   public final int component4() {
      return this.losses;
   }

   public final int component5() {
      return this.wins;
   }

   @NotNull
   public final DuelsStats copy(@Nullable Integer currentWinstreak, int deaths, int kills, int losses, int wins) {
      return new DuelsStats(currentWinstreak, deaths, kills, losses, wins);
   }

   @NotNull
   @Override
   public String toString() {
      return "DuelsStats(currentWinstreak="
         + this.currentWinstreak
         + ", deaths="
         + this.deaths
         + ", kills="
         + this.kills
         + ", losses="
         + this.losses
         + ", wins="
         + this.wins
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.currentWinstreak == null ? 0 : this.currentWinstreak.hashCode();
      hash = hash * 31 + Integer.hashCode(this.deaths);
      hash = hash * 31 + Integer.hashCode(this.kills);
      hash = hash * 31 + Integer.hashCode(this.losses);
      return hash * 31 + Integer.hashCode(this.wins);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof DuelsStats)) {
         return false;
      } else {
         DuelsStats duelsStats = (DuelsStats)other;
         if (!Intrinsics.areEqual(this.currentWinstreak, duelsStats.currentWinstreak)) {
            return false;
         } else if (this.deaths != duelsStats.deaths) {
            return false;
         } else if (this.kills != duelsStats.kills) {
            return false;
         } else {
            return this.losses == duelsStats.losses && this.wins == duelsStats.wins;
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(DuelsStats duelsStats, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || duelsStats.currentWinstreak != null) {
         compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 0, IntSerializer.INSTANCE, duelsStats.currentWinstreak);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || duelsStats.deaths != 0) {
         compositeEncoder.encodeIntElement(serialDescriptor, 1, duelsStats.deaths);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || duelsStats.kills != 0) {
         compositeEncoder.encodeIntElement(serialDescriptor, 2, duelsStats.kills);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || duelsStats.losses != 0) {
         compositeEncoder.encodeIntElement(serialDescriptor, 3, duelsStats.losses);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 4) || duelsStats.wins != 0) {
         compositeEncoder.encodeIntElement(serialDescriptor, 4, duelsStats.wins);
      }
   }

   public DuelsStats(
      int mask, Integer currentWinstreak, int deaths, int kills, int losses, int wins, SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, DuelsStatsSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.currentWinstreak = null;
      } else {
         this.currentWinstreak = currentWinstreak;
      }

      if ((mask & 2) == 0) {
         this.deaths = 0;
      } else {
         this.deaths = deaths;
      }

      if ((mask & 4) == 0) {
         this.kills = 0;
      } else {
         this.kills = kills;
      }

      if ((mask & 8) == 0) {
         this.losses = 0;
      } else {
         this.losses = losses;
      }

      if ((mask & 16) == 0) {
         this.wins = 0;
      } else {
         this.wins = wins;
      }
   }

   public DuelsStats() {
      this(null, 0, 0, 0, 0, 31, null);
   }
}
