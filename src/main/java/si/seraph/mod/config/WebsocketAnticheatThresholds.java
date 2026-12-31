package si.seraph.mod.config;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Serializable
public final class WebsocketAnticheatThresholds {
   @NotNull
   public static final WebsocketAnticheatThresholdsCompanion Companion = new WebsocketAnticheatThresholdsCompanion(null);
   private final int autoblockThreshold;
   private final int legitScaffoldThreshold;
   private final int noBreakDelayThreshold;
   private final int noBreakDelayStreak;
   private final int noBreakDelayCooldown;

   public WebsocketAnticheatThresholds(
      int autoblockThreshold, int legitScaffoldThreshold, int noBreakDelayThreshold, int noBreakDelayStreak, int noBreakDelayCooldown
   ) {
      this.autoblockThreshold = autoblockThreshold;
      this.legitScaffoldThreshold = legitScaffoldThreshold;
      this.noBreakDelayThreshold = noBreakDelayThreshold;
      this.noBreakDelayStreak = noBreakDelayStreak;
      this.noBreakDelayCooldown = noBreakDelayCooldown;
   }

   public WebsocketAnticheatThresholds(int autoblockThreshold, int legitScaffoldThreshold, int noBreakDelayThreshold, int noBreakDelayStreak, int noBreakDelayCooldown, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(((mask & 1) != 0) ? 10 : autoblockThreshold, ((mask & 2) != 0) ? 2 : legitScaffoldThreshold, ((mask & 4) != 0) ? 2 : noBreakDelayThreshold, ((mask & 8) != 0) ? 3 : noBreakDelayStreak, ((mask & 16) != 0) ? 60 : noBreakDelayCooldown);
   }

   public final int getAutoblockThreshold() {
      return this.autoblockThreshold;
   }

   public final int getLegitScaffoldThreshold() {
      return this.legitScaffoldThreshold;
   }

   public final int getNoBreakDelayThreshold() {
      return this.noBreakDelayThreshold;
   }

   public final int getNoBreakDelayStreak() {
      return this.noBreakDelayStreak;
   }

   public final int getNoBreakDelayCooldown() {
      return this.noBreakDelayCooldown;
   }

   public final int component1() {
      return this.autoblockThreshold;
   }

   public final int component2() {
      return this.legitScaffoldThreshold;
   }

   public final int component3() {
      return this.noBreakDelayThreshold;
   }

   public final int component4() {
      return this.noBreakDelayStreak;
   }

   public final int component5() {
      return this.noBreakDelayCooldown;
   }

   @NotNull
   public final WebsocketAnticheatThresholds copy(int autoblockThreshold, int legitScaffoldThreshold, int noBreakDelayThreshold, int noBreakDelayStreak, int noBreakDelayCooldown) {
      return new WebsocketAnticheatThresholds(autoblockThreshold, legitScaffoldThreshold, noBreakDelayThreshold, noBreakDelayStreak, noBreakDelayCooldown);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketAnticheatThresholds(autoblockThreshold="
         + this.autoblockThreshold
         + ", legitScaffoldThreshold="
         + this.legitScaffoldThreshold
         + ", noBreakDelayThreshold="
         + this.noBreakDelayThreshold
         + ", noBreakDelayStreak="
         + this.noBreakDelayStreak
         + ", noBreakDelayCooldown="
         + this.noBreakDelayCooldown
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = Integer.hashCode(this.autoblockThreshold);
      hash = hash * 31 + Integer.hashCode(this.legitScaffoldThreshold);
      hash = hash * 31 + Integer.hashCode(this.noBreakDelayThreshold);
      hash = hash * 31 + Integer.hashCode(this.noBreakDelayStreak);
      return hash * 31 + Integer.hashCode(this.noBreakDelayCooldown);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketAnticheatThresholds)) {
         return false;
      } else {
         WebsocketAnticheatThresholds websocketAnticheatThresholds = (WebsocketAnticheatThresholds)other;
         if (this.autoblockThreshold != websocketAnticheatThresholds.autoblockThreshold) {
            return false;
         } else if (this.legitScaffoldThreshold != websocketAnticheatThresholds.legitScaffoldThreshold) {
            return false;
         } else if (this.noBreakDelayThreshold != websocketAnticheatThresholds.noBreakDelayThreshold) {
            return false;
         } else {
            return this.noBreakDelayStreak == websocketAnticheatThresholds.noBreakDelayStreak && this.noBreakDelayCooldown == websocketAnticheatThresholds.noBreakDelayCooldown;
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(
      WebsocketAnticheatThresholds websocketAnticheatThresholds, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor
   ) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || websocketAnticheatThresholds.autoblockThreshold != 10) {
         compositeEncoder.encodeIntElement(serialDescriptor, 0, websocketAnticheatThresholds.autoblockThreshold);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || websocketAnticheatThresholds.legitScaffoldThreshold != 2) {
         compositeEncoder.encodeIntElement(serialDescriptor, 1, websocketAnticheatThresholds.legitScaffoldThreshold);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || websocketAnticheatThresholds.noBreakDelayThreshold != 2) {
         compositeEncoder.encodeIntElement(serialDescriptor, 2, websocketAnticheatThresholds.noBreakDelayThreshold);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || websocketAnticheatThresholds.noBreakDelayStreak != 3) {
         compositeEncoder.encodeIntElement(serialDescriptor, 3, websocketAnticheatThresholds.noBreakDelayStreak);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 4) || websocketAnticheatThresholds.noBreakDelayCooldown != 60) {
         compositeEncoder.encodeIntElement(serialDescriptor, 4, websocketAnticheatThresholds.noBreakDelayCooldown);
      }
   }

   public WebsocketAnticheatThresholds(
      int mask,
      int autoblockThreshold,
      int legitScaffoldThreshold,
      int noBreakDelayThreshold,
      int noBreakDelayStreak,
      int noBreakDelayCooldown,
      SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketAnticheatThresholdsSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.autoblockThreshold = 10;
      } else {
         this.autoblockThreshold = autoblockThreshold;
      }

      if ((mask & 2) == 0) {
         this.legitScaffoldThreshold = 2;
      } else {
         this.legitScaffoldThreshold = legitScaffoldThreshold;
      }

      if ((mask & 4) == 0) {
         this.noBreakDelayThreshold = 2;
      } else {
         this.noBreakDelayThreshold = noBreakDelayThreshold;
      }

      if ((mask & 8) == 0) {
         this.noBreakDelayStreak = 3;
      } else {
         this.noBreakDelayStreak = noBreakDelayStreak;
      }

      if ((mask & 16) == 0) {
         this.noBreakDelayCooldown = 60;
      } else {
         this.noBreakDelayCooldown = noBreakDelayCooldown;
      }
   }

   public WebsocketAnticheatThresholds() {
      this(0, 0, 0, 0, 0, 31, (DefaultConstructorMarker)null);
   }
}
