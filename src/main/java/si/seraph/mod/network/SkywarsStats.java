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
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Serializable
public final class SkywarsStats {
   @NotNull
   public static final SkywarsStatsCompanion Companion = new SkywarsStatsCompanion(null);
   private final int deaths;
   private final int kills;
   @Nullable
   private final String levelFormattedWithBrackets;
   private final int losses;
   private final float skywarsExperience;
   private final int wins;
   @Nullable
   private final Integer winstreak;

   public SkywarsStats(
      int deaths, int kills, @Nullable String levelFormattedWithBrackets, int losses, float skywarsExperience, int wins, @Nullable Integer winstreak
   ) {
      this.deaths = deaths;
      this.kills = kills;
      this.levelFormattedWithBrackets = levelFormattedWithBrackets;
      this.losses = losses;
      this.skywarsExperience = skywarsExperience;
      this.wins = wins;
      this.winstreak = winstreak;
   }

   public SkywarsStats(int deaths, int kills, String levelFormattedWithBrackets, int losses, float skywarsExperience, int wins, Integer winstreak, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(
         ((mask & 1) != 0) ? 0 : deaths,
         ((mask & 2) != 0) ? 0 : kills,
         ((mask & 4) != 0) ? null : levelFormattedWithBrackets,
         ((mask & 8) != 0) ? 0 : losses,
         ((mask & 16) != 0) ? 0.0F : skywarsExperience,
         ((mask & 32) != 0) ? 0 : wins,
         ((mask & 64) != 0) ? null : winstreak
      );
   }

   public final int getDeaths() {
      return this.deaths;
   }

   public final int getKills() {
      return this.kills;
   }

   @Nullable
   public final String getLevelFormattedWithBrackets() {
      return this.levelFormattedWithBrackets;
   }

   public final int getLosses() {
      return this.losses;
   }

   public final float getSkywarsExperience() {
      return this.skywarsExperience;
   }

   public final int getWins() {
      return this.wins;
   }

   @Nullable
   public final Integer getWinstreak() {
      return this.winstreak;
   }

   public final int component1() {
      return this.deaths;
   }

   public final int component2() {
      return this.kills;
   }

   @Nullable
   public final String component3() {
      return this.levelFormattedWithBrackets;
   }

   public final int component4() {
      return this.losses;
   }

   public final float component5() {
      return this.skywarsExperience;
   }

   public final int component6() {
      return this.wins;
   }

   @Nullable
   public final Integer component7() {
      return this.winstreak;
   }

   @NotNull
   public final SkywarsStats copy(int deaths, int kills, @Nullable String levelFormattedWithBrackets, int losses, float skywarsExperience, int wins, @Nullable Integer winstreak) {
      return new SkywarsStats(deaths, kills, levelFormattedWithBrackets, losses, skywarsExperience, wins, winstreak);
   }

   @NotNull
   @Override
   public String toString() {
      return "SkywarsStats(deaths="
         + this.deaths
         + ", kills="
         + this.kills
         + ", levelFormattedWithBrackets="
         + this.levelFormattedWithBrackets
         + ", losses="
         + this.losses
         + ", skywarsExperience="
         + this.skywarsExperience
         + ", wins="
         + this.wins
         + ", winstreak="
         + this.winstreak
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = Integer.hashCode(this.deaths);
      hash = hash * 31 + Integer.hashCode(this.kills);
      hash = hash * 31 + (this.levelFormattedWithBrackets == null ? 0 : this.levelFormattedWithBrackets.hashCode());
      hash = hash * 31 + Integer.hashCode(this.losses);
      hash = hash * 31 + Float.hashCode(this.skywarsExperience);
      hash = hash * 31 + Integer.hashCode(this.wins);
      return hash * 31 + (this.winstreak == null ? 0 : this.winstreak.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof SkywarsStats)) {
         return false;
      } else {
         SkywarsStats skywarsStats = (SkywarsStats)other;
         if (this.deaths != skywarsStats.deaths) {
            return false;
         } else if (this.kills != skywarsStats.kills) {
            return false;
         } else if (!Intrinsics.areEqual(this.levelFormattedWithBrackets, skywarsStats.levelFormattedWithBrackets)) {
            return false;
         } else if (this.losses != skywarsStats.losses) {
            return false;
         } else if (Float.compare(this.skywarsExperience, skywarsStats.skywarsExperience) != 0) {
            return false;
         } else {
            return this.wins == skywarsStats.wins && Intrinsics.areEqual(this.winstreak, skywarsStats.winstreak);
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(SkywarsStats skywarsStats, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || skywarsStats.deaths != 0) {
         compositeEncoder.encodeIntElement(serialDescriptor, 0, skywarsStats.deaths);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || skywarsStats.kills != 0) {
         compositeEncoder.encodeIntElement(serialDescriptor, 1, skywarsStats.kills);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || skywarsStats.levelFormattedWithBrackets != null) {
         compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, skywarsStats.levelFormattedWithBrackets);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || skywarsStats.losses != 0) {
         compositeEncoder.encodeIntElement(serialDescriptor, 3, skywarsStats.losses);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 4) || Float.compare(skywarsStats.skywarsExperience, 0.0F) != 0) {
         compositeEncoder.encodeFloatElement(serialDescriptor, 4, skywarsStats.skywarsExperience);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 5) || skywarsStats.wins != 0) {
         compositeEncoder.encodeIntElement(serialDescriptor, 5, skywarsStats.wins);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 6) || skywarsStats.winstreak != null) {
         compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 6, IntSerializer.INSTANCE, skywarsStats.winstreak);
      }
   }

   public SkywarsStats(
      int mask,
      int deaths,
      int kills,
      String levelFormattedWithBrackets,
      int losses,
      float skywarsExperience,
      int wins,
      Integer winstreak,
      SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, SkywarsStatsSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.deaths = 0;
      } else {
         this.deaths = deaths;
      }

      if ((mask & 2) == 0) {
         this.kills = 0;
      } else {
         this.kills = kills;
      }

      if ((mask & 4) == 0) {
         this.levelFormattedWithBrackets = null;
      } else {
         this.levelFormattedWithBrackets = levelFormattedWithBrackets;
      }

      if ((mask & 8) == 0) {
         this.losses = 0;
      } else {
         this.losses = losses;
      }

      if ((mask & 16) == 0) {
         this.skywarsExperience = 0.0F;
      } else {
         this.skywarsExperience = skywarsExperience;
      }

      if ((mask & 32) == 0) {
         this.wins = 0;
      } else {
         this.wins = wins;
      }

      if ((mask & 64) == 0) {
         this.winstreak = null;
      } else {
         this.winstreak = winstreak;
      }
   }

   public SkywarsStats() {
      this(0, 0, null, 0, 0.0F, 0, null, 127, null);
   }
}
