package si.seraph.mod.network;

import java.util.List;
import java.util.UUID;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt;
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
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.util.UuidSerializer;

@Serializable
@SerialName("FETCH_REPORT")
public final class ReportFetch implements OutgoingMessage {
   @NotNull
   public static final ReportFetchCompanion Companion = new ReportFetchCompanion(null);
   @NotNull
   private final UUID id;
   @NotNull
   private final List<String> options;
   private final int version;
   @JvmField
   @NotNull
   private static final Lazy<KSerializer<Object>>[] childSerializerCache;

   public ReportFetch(@NotNull UUID id, @NotNull List<String> options, int version) {
      this.id = id;
      this.options = options;
      this.version = version;
   }

   public ReportFetch(UUID uuid, List options, int version, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(uuid, ((mask & 2) != 0) ? CollectionsKt.emptyList() : options, ((mask & 4) != 0) ? 1 : version);
   }

   @NotNull
   public final UUID getId() {
      return this.id;
   }

   public static void idAnnotations() {
   }

   @NotNull
   public final List<String> getOptions() {
      return this.options;
   }

   public static void optionsAnnotations() {
   }

   @Override
   public int getVersion() {
      return this.version;
   }

   public static void versionAnnotations() {
   }

   @NotNull
   public final UUID component1() {
      return this.id;
   }

   @NotNull
   public final List<String> component2() {
      return this.options;
   }

   public final int component3() {
      return this.version;
   }

   @NotNull
   public final ReportFetch copy(@NotNull UUID id, @NotNull List<String> options, int version) {
      return new ReportFetch(id, options, version);
   }

   public static ReportFetch copyWithDefaults(ReportFetch reportFetch, UUID uuid, List options, int version, int mask, Object unused) {
      if ((mask & 1) != 0) {
         uuid = reportFetch.id;
      }

      if ((mask & 2) != 0) {
         options = reportFetch.options;
      }

      if ((mask & 4) != 0) {
         version = reportFetch.version;
      }

      return reportFetch.copy(uuid, options, version);
   }

   @NotNull
   @Override
   public String toString() {
      return "ReportFetch(id=" + this.id + ", options=" + this.options + ", version=" + this.version + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.id.hashCode();
      hash = hash * 31 + this.options.hashCode();
      return hash * 31 + Integer.hashCode(this.version);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ReportFetch)) {
         return false;
      } else {
         ReportFetch reportFetch = (ReportFetch)other;
         if (!Intrinsics.areEqual(this.id, reportFetch.id)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.options, reportFetch.options) && this.version == reportFetch.version;
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(ReportFetch reportFetch, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      Lazy[] serializers = childSerializerCache;
      compositeEncoder.encodeSerializableElement(serialDescriptor, 0, (SerializationStrategy<? super UUID>)serializers[0].getValue(), reportFetch.id);
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || !Intrinsics.areEqual(reportFetch.options, CollectionsKt.emptyList())) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 1, (SerializationStrategy<? super List<String>>)serializers[1].getValue(), reportFetch.options);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || reportFetch.getVersion() != 1) {
         compositeEncoder.encodeIntElement(serialDescriptor, 2, reportFetch.getVersion());
      }
   }

   public ReportFetch(int mask, UUID id, List options, int version, SerializationConstructorMarker serializationConstructorMarker) {
      super();
      if (1 != (1 & mask)) {
         PluginExceptionsKt.throwMissingFieldException(mask, 1, ReportFetchSerializer.INSTANCE.getDescriptor());
      }

      this.id = id;
      if ((mask & 2) == 0) {
         this.options = CollectionsKt.emptyList();
      } else {
         this.options = options;
      }

      if ((mask & 4) == 0) {
         this.version = 1;
      } else {
         this.version = version;
      }
   }

   public static final Lazy[] getChildSerializerCache() {
      return childSerializerCache;
   }

   static {
      Lazy[] serializers = new Lazy[]{
         LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> new UuidSerializer()),
         LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> new ArrayListSerializer<>(StringSerializer.INSTANCE)),
         null
      };
      childSerializerCache = serializers;
   }
}
