package si.seraph.mod.config;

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
public final class WebsocketAnticheat {
   @NotNull
   public static final WebsocketAnticheatCompanion Companion = new WebsocketAnticheatCompanion(null);
   @NotNull
   private final WebsocketAnticheatChecks checks;
   @NotNull
   private final WebsocketAnticheatThresholds thresholds;
   @NotNull
   private final WebsocketAnticheatAlerts alerts;

   public WebsocketAnticheat(
      @NotNull WebsocketAnticheatChecks checks, @NotNull WebsocketAnticheatThresholds thresholds, @NotNull WebsocketAnticheatAlerts alerts
   ) {
      this.checks = checks;
      this.thresholds = thresholds;
      this.alerts = alerts;
   }

   public WebsocketAnticheat(
      WebsocketAnticheatChecks websocketAnticheatChecks,
      WebsocketAnticheatThresholds websocketAnticheatThresholds,
      WebsocketAnticheatAlerts websocketAnticheatAlerts,
      int mask,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(
         ((mask & 1) != 0) ? new WebsocketAnticheatChecks(false, false, false, false, 15, null) : websocketAnticheatChecks,
         ((mask & 2) != 0) ? new WebsocketAnticheatThresholds(0, 0, 0, 0, 0, 31, (DefaultConstructorMarker)null) : websocketAnticheatThresholds,
         ((mask & 4) != 0) ? new WebsocketAnticheatAlerts(false, null, null, 7, null) : websocketAnticheatAlerts
      );
   }

   @NotNull
   public final WebsocketAnticheatChecks getChecks() {
      return this.checks;
   }

   @NotNull
   public final WebsocketAnticheatThresholds getThresholds() {
      return this.thresholds;
   }

   @NotNull
   public final WebsocketAnticheatAlerts getAlerts() {
      return this.alerts;
   }

   @NotNull
   public final WebsocketAnticheatChecks component1() {
      return this.checks;
   }

   @NotNull
   public final WebsocketAnticheatThresholds component2() {
      return this.thresholds;
   }

   @NotNull
   public final WebsocketAnticheatAlerts component3() {
      return this.alerts;
   }

   @NotNull
   public final WebsocketAnticheat copy(
      @NotNull WebsocketAnticheatChecks checks, @NotNull WebsocketAnticheatThresholds thresholds, @NotNull WebsocketAnticheatAlerts alerts
   ) {
      return new WebsocketAnticheat(checks, thresholds, alerts);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketAnticheat(checks=" + this.checks + ", thresholds=" + this.thresholds + ", alerts=" + this.alerts + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.checks.hashCode();
      hash = hash * 31 + this.thresholds.hashCode();
      return hash * 31 + this.alerts.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketAnticheat)) {
         return false;
      } else {
         WebsocketAnticheat websocketAnticheat = (WebsocketAnticheat)other;
         if (!Intrinsics.areEqual(this.checks, websocketAnticheat.checks)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.thresholds, websocketAnticheat.thresholds) && Intrinsics.areEqual(this.alerts, websocketAnticheat.alerts);
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(WebsocketAnticheat websocketAnticheat, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || !Intrinsics.areEqual(websocketAnticheat.checks, new WebsocketAnticheatChecks(false, false, false, false, 15, null))) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 0, WebsocketAnticheatChecksSerializer.INSTANCE, websocketAnticheat.checks);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || !Intrinsics.areEqual(websocketAnticheat.thresholds, new WebsocketAnticheatThresholds(0, 0, 0, 0, 0, 31, (DefaultConstructorMarker)null))) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 1, WebsocketAnticheatThresholdsSerializer.INSTANCE, websocketAnticheat.thresholds);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || !Intrinsics.areEqual(websocketAnticheat.alerts, new WebsocketAnticheatAlerts(false, null, null, 7, null))) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 2, WebsocketAnticheatAlertsSerializer.INSTANCE, websocketAnticheat.alerts);
      }
   }

   public WebsocketAnticheat(
      int mask,
      WebsocketAnticheatChecks checks,
      WebsocketAnticheatThresholds thresholds,
      WebsocketAnticheatAlerts alerts,
      SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketAnticheatSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.checks = new WebsocketAnticheatChecks(false, false, false, false, 15, null);
      } else {
         this.checks = checks;
      }

      if ((mask & 2) == 0) {
         this.thresholds = new WebsocketAnticheatThresholds(0, 0, 0, 0, 0, 31, (DefaultConstructorMarker)null);
      } else {
         this.thresholds = thresholds;
      }

      if ((mask & 4) == 0) {
         this.alerts = new WebsocketAnticheatAlerts(false, null, null, 7, null);
      } else {
         this.alerts = alerts;
      }
   }

   public WebsocketAnticheat() {
      this(null, null, null, 7, null);
   }
}
