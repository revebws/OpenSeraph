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
@SerialName("FETCH_REPORTS")
public final class ReportsFetch implements OutgoingMessage {
   @NotNull
   public static final ReportsFetchCompanion Companion = new ReportsFetchCompanion(null);
   @NotNull
   private final List<UUID> ids;
   @NotNull
   private final List<String> options;
   private final int version;
   @JvmField
   @NotNull
   private static final Lazy<KSerializer<Object>>[] childSerializerCache;

   public ReportsFetch(@NotNull List<UUID> ids, @NotNull List<String> options, int version) {
      this.ids = ids;
      this.options = options;
      this.version = version;
   }

   public ReportsFetch(List ids, List options, int version, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(ids, ((mask & 2) != 0) ? CollectionsKt.emptyList() : options, ((mask & 4) != 0) ? 1 : version);
   }

   @NotNull
   public final List<UUID> getIds() {
      return this.ids;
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
   public final List<UUID> component1() {
      return this.ids;
   }

   @NotNull
   public final List<String> component2() {
      return this.options;
   }

   public final int component3() {
      return this.version;
   }

   @NotNull
   public final ReportsFetch copy(@NotNull List<UUID> ids, @NotNull List<String> options, int version) {
      return new ReportsFetch(ids, options, version);
   }

   public static ReportsFetch copyWithDefaults(ReportsFetch reportsFetch, List ids, List options, int version, int mask, Object unused) {
      if ((mask & 1) != 0) {
         ids = reportsFetch.ids;
      }

      if ((mask & 2) != 0) {
         options = reportsFetch.options;
      }

      if ((mask & 4) != 0) {
         version = reportsFetch.version;
      }

      return reportsFetch.copy(ids, options, version);
   }

   @NotNull
   @Override
   public String toString() {
      return "ReportsFetch(ids=" + this.ids + ", options=" + this.options + ", version=" + this.version + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.ids.hashCode();
      hash = hash * 31 + this.options.hashCode();
      return hash * 31 + Integer.hashCode(this.version);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ReportsFetch)) {
         return false;
      } else {
         ReportsFetch reportsFetch = (ReportsFetch)other;
         if (!Intrinsics.areEqual(this.ids, reportsFetch.ids)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.options, reportsFetch.options) && this.version == reportsFetch.version;
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(ReportsFetch reportsFetch, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      Lazy[] serializers = childSerializerCache;
      compositeEncoder.encodeSerializableElement(serialDescriptor, 0, (SerializationStrategy<? super List<UUID>>)serializers[0].getValue(), reportsFetch.ids);
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || !Intrinsics.areEqual(reportsFetch.options, CollectionsKt.emptyList())) {
         compositeEncoder.encodeSerializableElement(
            serialDescriptor, 1, (SerializationStrategy<? super List<String>>)serializers[1].getValue(), reportsFetch.options
         );
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || reportsFetch.getVersion() != 1) {
         compositeEncoder.encodeIntElement(serialDescriptor, 2, reportsFetch.getVersion());
      }
   }

   public ReportsFetch(int mask, List ids, List options, int version, SerializationConstructorMarker serializationConstructorMarker) {
      super();
      if (1 != (1 & mask)) {
         PluginExceptionsKt.throwMissingFieldException(mask, 1, ReportsFetchSerializer.INSTANCE.getDescriptor());
      }

      this.ids = ids;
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
         LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> new ArrayListSerializer<>(new UuidSerializer())),
         LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> new ArrayListSerializer<>(StringSerializer.INSTANCE)),
         null
      };
      childSerializerCache = serializers;
   }
}
