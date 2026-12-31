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
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Serializable
@SerialName("REPORTS_UPDATE")
public final class ReportsUpdate implements IncomingMessage {
   @NotNull
   public static final ReportsUpdateCompanion Companion = new ReportsUpdateCompanion(null);
   @NotNull
   private final Map<String, SeraphData> payloads;
   @Nullable
   private final String error;
   private final boolean retryable;
   private final int version;
   @JvmField
   @NotNull
   private static final Lazy<KSerializer<Object>>[] childSerializerCache;

   public ReportsUpdate(@NotNull Map<String, SeraphData> payloads, @Nullable String error, boolean retryable, int version) {
      this.payloads = payloads;
      this.error = error;
      this.retryable = retryable;
      this.version = version;
   }

   public ReportsUpdate(Map payloads, String error, boolean retryable, int version, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(((mask & 1) != 0) ? MapsKt.emptyMap() : payloads, ((mask & 2) != 0) ? null : error, (mask & 4) == 0 && retryable, ((mask & 8) != 0) ? 1 : version);
   }

   @NotNull
   public final Map<String, SeraphData> getPayloads() {
      return this.payloads;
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
   public final Map<String, SeraphData> component1() {
      return this.payloads;
   }

   @Nullable
   public final String component2() {
      return this.error;
   }

   public final boolean component3() {
      return this.retryable;
   }

   public final int component4() {
      return this.version;
   }

   @NotNull
   public final ReportsUpdate copy(@NotNull Map<String, SeraphData> payloads, @Nullable String error, boolean retryable, int version) {
      return new ReportsUpdate(payloads, error, retryable, version);
   }

   public static ReportsUpdate copyWithDefaults(ReportsUpdate reportsUpdate, Map payloads, String error, boolean retryable, int version, int mask, Object unused) {
      if ((mask & 1) != 0) {
         payloads = reportsUpdate.payloads;
      }

      if ((mask & 2) != 0) {
         error = reportsUpdate.error;
      }

      if ((mask & 4) != 0) {
         retryable = reportsUpdate.retryable;
      }

      if ((mask & 8) != 0) {
         version = reportsUpdate.version;
      }

      return reportsUpdate.copy(payloads, error, retryable, version);
   }

   @NotNull
   @Override
   public String toString() {
      return "ReportsUpdate(payloads=" + this.payloads + ", error=" + this.error + ", retryable=" + this.retryable + ", version=" + this.version + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.payloads.hashCode();
      hash = hash * 31 + (this.error == null ? 0 : this.error.hashCode());
      hash = hash * 31 + Boolean.hashCode(this.retryable);
      return hash * 31 + Integer.hashCode(this.version);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ReportsUpdate)) {
         return false;
      } else {
         ReportsUpdate reportsUpdate = (ReportsUpdate)other;
         if (!Intrinsics.areEqual(this.payloads, reportsUpdate.payloads)) {
            return false;
         } else if (!Intrinsics.areEqual(this.error, reportsUpdate.error)) {
            return false;
         } else {
            return this.retryable == reportsUpdate.retryable && this.version == reportsUpdate.version;
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(ReportsUpdate reportsUpdate, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      Lazy[] serializers = childSerializerCache;
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || !Intrinsics.areEqual(reportsUpdate.payloads, MapsKt.emptyMap())) {
         compositeEncoder.encodeSerializableElement(
            serialDescriptor, 0, (SerializationStrategy<? super Map<String, SeraphData>>)serializers[0].getValue(), reportsUpdate.payloads
         );
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || reportsUpdate.error != null) {
         compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, reportsUpdate.error);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || reportsUpdate.retryable) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 2, reportsUpdate.retryable);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || reportsUpdate.getVersion() != 1) {
         compositeEncoder.encodeIntElement(serialDescriptor, 3, reportsUpdate.getVersion());
      }
   }

   public ReportsUpdate(int mask, Map payloads, String error, boolean retryable, int version, SerializationConstructorMarker serializationConstructorMarker) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, ReportsUpdateSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.payloads = MapsKt.emptyMap();
      } else {
         this.payloads = payloads;
      }

      if ((mask & 2) == 0) {
         this.error = null;
      } else {
         this.error = error;
      }

      if ((mask & 4) == 0) {
         this.retryable = false;
      } else {
         this.retryable = retryable;
      }

      if ((mask & 8) == 0) {
         this.version = 1;
      } else {
         this.version = version;
      }
   }

   public ReportsUpdate() {
      this(null, null, false, 0, 15, null);
   }

   public static final Lazy[] getChildSerializerCache() {
      return childSerializerCache;
   }

   static {
      Lazy[] serializers = new Lazy[]{
         LazyKt.lazy(
            LazyThreadSafetyMode.PUBLICATION,
            () -> new LinkedHashMapSerializer<>(StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(SeraphDataSerializer.INSTANCE))
         ),
         null,
         null,
         null
      };
      childSerializerCache = serializers;
   }
}
