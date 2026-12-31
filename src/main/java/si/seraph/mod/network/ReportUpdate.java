package si.seraph.mod.network;

import java.util.UUID;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.util.UuidSerializer;

@Serializable
@SerialName("REPORT_UPDATE")
public final class ReportUpdate implements IncomingMessage {
   @NotNull
   public static final ReportUpdateCompanion Companion = new ReportUpdateCompanion(null);
   @NotNull
   private final UUID id;
   @Nullable
   private final SeraphData payload;
   @Nullable
   private final String error;
   private final boolean retryable;
   private final int version;
   @JvmField
   @NotNull
   private static final Lazy<KSerializer<Object>>[] childSerializerCache;

   public ReportUpdate(@NotNull UUID id, @Nullable SeraphData payload, @Nullable String error, boolean retryable, int version) {
      this.id = id;
      this.payload = payload;
      this.error = error;
      this.retryable = retryable;
      this.version = version;
   }

   public ReportUpdate(UUID uuid, SeraphData seraphData, String error, boolean retryable, int version, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(uuid, ((mask & 2) != 0) ? null : seraphData, ((mask & 4) != 0) ? null : error, (mask & 8) == 0 && retryable, ((mask & 16) != 0) ? 1 : version);
   }

   @NotNull
   public final UUID getId() {
      return this.id;
   }

   public static void idAnnotations() {
   }

   @Nullable
   public final SeraphData getPayload() {
      return this.payload;
   }

   @Nullable
   public final String getError() {
      return this.error;
   }

   public final boolean isRetryable() {
      return this.retryable;
   }

   @Override
   public int getVersion() {
      return this.version;
   }

   @NotNull
   public final UUID component1() {
      return this.id;
   }

   @Nullable
   public final SeraphData component2() {
      return this.payload;
   }

   @Nullable
   public final String component3() {
      return this.error;
   }

   public final boolean component4() {
      return this.retryable;
   }

   public final int component5() {
      return this.version;
   }

   @NotNull
   public final ReportUpdate copy(@NotNull UUID id, @Nullable SeraphData seraphData, @Nullable String error, boolean retryable, int version) {
      return new ReportUpdate(id, seraphData, error, retryable, version);
   }

   public static ReportUpdate copyWithDefaults(ReportUpdate reportUpdate, UUID uuid, SeraphData seraphData, String error, boolean retryable, int version, int mask, Object unused) {
      if ((mask & 1) != 0) {
         uuid = reportUpdate.id;
      }

      if ((mask & 2) != 0) {
         seraphData = reportUpdate.payload;
      }

      if ((mask & 4) != 0) {
         error = reportUpdate.error;
      }

      if ((mask & 8) != 0) {
         retryable = reportUpdate.retryable;
      }

      if ((mask & 16) != 0) {
         version = reportUpdate.version;
      }

      return reportUpdate.copy(uuid, seraphData, error, retryable, version);
   }

   @NotNull
   @Override
   public String toString() {
      return "ReportUpdate(id="
         + this.id
         + ", payload="
         + this.payload
         + ", error="
         + this.error
         + ", retryable="
         + this.retryable
         + ", version="
         + this.version
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.id.hashCode();
      hash = hash * 31 + (this.payload == null ? 0 : this.payload.hashCode());
      hash = hash * 31 + (this.error == null ? 0 : this.error.hashCode());
      hash = hash * 31 + Boolean.hashCode(this.retryable);
      return hash * 31 + Integer.hashCode(this.version);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ReportUpdate)) {
         return false;
      } else {
         ReportUpdate reportUpdate = (ReportUpdate)other;
         if (!Intrinsics.areEqual(this.id, reportUpdate.id)) {
            return false;
         } else if (!Intrinsics.areEqual(this.payload, reportUpdate.payload)) {
            return false;
         } else if (!Intrinsics.areEqual(this.error, reportUpdate.error)) {
            return false;
         } else {
            return this.retryable == reportUpdate.retryable && this.version == reportUpdate.version;
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(ReportUpdate reportUpdate, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      Lazy[] serializers = childSerializerCache;
      compositeEncoder.encodeSerializableElement(serialDescriptor, 0, (SerializationStrategy<? super UUID>)serializers[0].getValue(), reportUpdate.id);
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || reportUpdate.payload != null) {
         compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 1, SeraphDataSerializer.INSTANCE, reportUpdate.payload);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || reportUpdate.error != null) {
         compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, reportUpdate.error);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || reportUpdate.retryable) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 3, reportUpdate.retryable);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 4) || reportUpdate.getVersion() != 1) {
         compositeEncoder.encodeIntElement(serialDescriptor, 4, reportUpdate.getVersion());
      }
   }

   public ReportUpdate(
      int mask, UUID id, SeraphData payload, String error, boolean retryable, int version, SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if (1 != (1 & mask)) {
         PluginExceptionsKt.throwMissingFieldException(mask, 1, ReportUpdateSerializer.INSTANCE.getDescriptor());
      }

      this.id = id;
      if ((mask & 2) == 0) {
         this.payload = null;
      } else {
         this.payload = payload;
      }

      if ((mask & 4) == 0) {
         this.error = null;
      } else {
         this.error = error;
      }

      if ((mask & 8) == 0) {
         this.retryable = false;
      } else {
         this.retryable = retryable;
      }

      if ((mask & 16) == 0) {
         this.version = 1;
      } else {
         this.version = version;
      }
   }

   public static final Lazy[] getChildSerializerCache() {
      return childSerializerCache;
   }

   static {
      Lazy[] serializers = new Lazy[]{LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> new UuidSerializer()), null, null, null, null};
      childSerializerCache = serializers;
   }
}
