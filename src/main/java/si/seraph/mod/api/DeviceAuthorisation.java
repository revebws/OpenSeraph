package si.seraph.mod.api;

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
public final class DeviceAuthorisation {
   @NotNull
   public static final DeviceAuthorisationCompanion Companion = new DeviceAuthorisationCompanion(null);
   @NotNull
   private final String deviceCode;
   @NotNull
   private final String userCode;
   @NotNull
   private final String verificationUri;
   @NotNull
   private final String verificationUriComplete;
   private final long expiresIn;
   private final long interval;

   public DeviceAuthorisation(
      @NotNull String deviceCode,
      @NotNull String userCode,
      @NotNull String verificationUri,
      @NotNull String verificationUriComplete,
      long expiresIn,
      long interval
   ) {
      this.deviceCode = deviceCode;
      this.userCode = userCode;
      this.verificationUri = verificationUri;
      this.verificationUriComplete = verificationUriComplete;
      this.expiresIn = expiresIn;
      this.interval = interval;
   }

   public DeviceAuthorisation(String deviceCode, String userCode, String verificationUri, String verificationUriComplete, long expiresIn, long interval, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(deviceCode, userCode, verificationUri, ((mask & 8) != 0) ? "" : verificationUriComplete, expiresIn, interval);
   }

   @NotNull
   public final String getDeviceCode() {
      return this.deviceCode;
   }

   @NotNull
   public final String getUserCode() {
      return this.userCode;
   }

   @NotNull
   public final String getVerificationUri() {
      return this.verificationUri;
   }

   @NotNull
   public final String getVerificationUriComplete() {
      return this.verificationUriComplete;
   }

   public final long getExpiresIn() {
      return this.expiresIn;
   }

   public final long getInterval() {
      return this.interval;
   }

   @NotNull
   public final String component1() {
      return this.deviceCode;
   }

   @NotNull
   public final String component2() {
      return this.userCode;
   }

   @NotNull
   public final String component3() {
      return this.verificationUri;
   }

   @NotNull
   public final String component4() {
      return this.verificationUriComplete;
   }

   public final long component5() {
      return this.expiresIn;
   }

   public final long component6() {
      return this.interval;
   }

   @NotNull
   public final DeviceAuthorisation copy(
      @NotNull String deviceCode, @NotNull String userCode, @NotNull String verificationUri, @NotNull String verificationUriComplete, long expiresIn, long interval
   ) {
      return new DeviceAuthorisation(deviceCode, userCode, verificationUri, verificationUriComplete, expiresIn, interval);
   }

   @NotNull
   @Override
   public String toString() {
      return "DeviceAuthorisation(deviceCode="
         + this.deviceCode
         + ", userCode="
         + this.userCode
         + ", verificationUri="
         + this.verificationUri
         + ", verificationUriComplete="
         + this.verificationUriComplete
         + ", expiresIn="
         + this.expiresIn
         + ", interval="
         + this.interval
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.deviceCode.hashCode();
      hash = hash * 31 + this.userCode.hashCode();
      hash = hash * 31 + this.verificationUri.hashCode();
      hash = hash * 31 + this.verificationUriComplete.hashCode();
      hash = hash * 31 + Long.hashCode(this.expiresIn);
      return hash * 31 + Long.hashCode(this.interval);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof DeviceAuthorisation)) {
         return false;
      } else {
         DeviceAuthorisation deviceAuthorisation = (DeviceAuthorisation)other;
         if (!Intrinsics.areEqual(this.deviceCode, deviceAuthorisation.deviceCode)) {
            return false;
         } else if (!Intrinsics.areEqual(this.userCode, deviceAuthorisation.userCode)) {
            return false;
         } else if (!Intrinsics.areEqual(this.verificationUri, deviceAuthorisation.verificationUri)) {
            return false;
         } else if (!Intrinsics.areEqual(this.verificationUriComplete, deviceAuthorisation.verificationUriComplete)) {
            return false;
         } else {
            return this.expiresIn == deviceAuthorisation.expiresIn && this.interval == deviceAuthorisation.interval;
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(DeviceAuthorisation deviceAuthorisation, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      compositeEncoder.encodeStringElement(serialDescriptor, 0, deviceAuthorisation.deviceCode);
      compositeEncoder.encodeStringElement(serialDescriptor, 1, deviceAuthorisation.userCode);
      compositeEncoder.encodeStringElement(serialDescriptor, 2, deviceAuthorisation.verificationUri);
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || !Intrinsics.areEqual(deviceAuthorisation.verificationUriComplete, "")) {
         compositeEncoder.encodeStringElement(serialDescriptor, 3, deviceAuthorisation.verificationUriComplete);
      }

      compositeEncoder.encodeLongElement(serialDescriptor, 4, deviceAuthorisation.expiresIn);
      compositeEncoder.encodeLongElement(serialDescriptor, 5, deviceAuthorisation.interval);
   }

   public DeviceAuthorisation(
      int mask,
      String deviceCode,
      String userCode,
      String verificationUri,
      String verificationUriComplete,
      long expiresIn,
      long interval,
      SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if (55 != (55 & mask)) {
         PluginExceptionsKt.throwMissingFieldException(mask, 55, DeviceAuthorisationSerializer.INSTANCE.getDescriptor());
      }

      this.deviceCode = deviceCode;
      this.userCode = userCode;
      this.verificationUri = verificationUri;
      if ((mask & 8) == 0) {
         this.verificationUriComplete = "";
      } else {
         this.verificationUriComplete = verificationUriComplete;
      }

      this.expiresIn = expiresIn;
      this.interval = interval;
   }
}
