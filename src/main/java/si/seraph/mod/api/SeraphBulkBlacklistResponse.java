package si.seraph.mod.api;

import java.util.List;
import java.util.Map;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Serializable
public final class SeraphBulkBlacklistResponse {
   @NotNull
   public static final SeraphBulkBlacklistResponseCompanion Companion = new SeraphBulkBlacklistResponseCompanion(null);
   private final boolean success;
   private final int code;
   @NotNull
   private final Map<String, SeraphBlacklistData> results;
   @NotNull
   private final List<String> invalid;
   private final long msTime;
   @JvmField
   @NotNull
   private static final Lazy<KSerializer<Object>>[] childSerializerCache;

   public SeraphBulkBlacklistResponse(boolean success, int code, @NotNull Map<String, SeraphBlacklistData> results, @NotNull List<String> invalid, long msTime) {
      this.success = success;
      this.code = code;
      this.results = results;
      this.invalid = invalid;
      this.msTime = msTime;
   }

   public SeraphBulkBlacklistResponse(boolean success, int code, Map results, List invalid, long msTime, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(
         (mask & 1) == 0 && success,
         ((mask & 2) != 0) ? 0 : code,
         ((mask & 4) != 0) ? MapsKt.emptyMap() : results,
         ((mask & 8) != 0) ? CollectionsKt.emptyList() : invalid,
         ((mask & 16) != 0) ? 0L : msTime
      );
   }

   public final boolean isSuccess() {
      return this.success;
   }

   public final int getCode() {
      return this.code;
   }

   @NotNull
   public final Map<String, SeraphBlacklistData> getResults() {
      return this.results;
   }

   @NotNull
   public final List<String> getInvalid() {
      return this.invalid;
   }

   public final long getMsTime() {
      return this.msTime;
   }

   public final boolean component1() {
      return this.success;
   }

   public final int component2() {
      return this.code;
   }

   @NotNull
   public final Map<String, SeraphBlacklistData> component3() {
      return this.results;
   }

   @NotNull
   public final List<String> component4() {
      return this.invalid;
   }

   public final long component5() {
      return this.msTime;
   }

   @NotNull
   public final SeraphBulkBlacklistResponse copy(boolean success, int code, @NotNull Map<String, SeraphBlacklistData> results, @NotNull List<String> invalid, long msTime) {
      return new SeraphBulkBlacklistResponse(success, code, results, invalid, msTime);
   }

   @NotNull
   @Override
   public String toString() {
      return "SeraphBulkBlacklistResponse(success="
         + this.success
         + ", code="
         + this.code
         + ", results="
         + this.results
         + ", invalid="
         + this.invalid
         + ", msTime="
         + this.msTime
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = Boolean.hashCode(this.success);
      hash = hash * 31 + Integer.hashCode(this.code);
      hash = hash * 31 + this.results.hashCode();
      hash = hash * 31 + this.invalid.hashCode();
      return hash * 31 + Long.hashCode(this.msTime);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof SeraphBulkBlacklistResponse)) {
         return false;
      } else {
         SeraphBulkBlacklistResponse seraphBulkBlacklistResponse = (SeraphBulkBlacklistResponse)other;
         if (this.success != seraphBulkBlacklistResponse.success) {
            return false;
         } else if (this.code != seraphBulkBlacklistResponse.code) {
            return false;
         } else if (!Intrinsics.areEqual(this.results, seraphBulkBlacklistResponse.results)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.invalid, seraphBulkBlacklistResponse.invalid) && this.msTime == seraphBulkBlacklistResponse.msTime;
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(
      SeraphBulkBlacklistResponse seraphBulkBlacklistResponse, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor
   ) {
      Lazy[] serializers = childSerializerCache;
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || seraphBulkBlacklistResponse.success) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 0, seraphBulkBlacklistResponse.success);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || seraphBulkBlacklistResponse.code != 0) {
         compositeEncoder.encodeIntElement(serialDescriptor, 1, seraphBulkBlacklistResponse.code);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || !Intrinsics.areEqual(seraphBulkBlacklistResponse.results, MapsKt.emptyMap())) {
         compositeEncoder.encodeSerializableElement(
            serialDescriptor, 2, (SerializationStrategy<? super Map<String, SeraphBlacklistData>>)serializers[2].getValue(), seraphBulkBlacklistResponse.results
         );
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || !Intrinsics.areEqual(seraphBulkBlacklistResponse.invalid, CollectionsKt.emptyList())) {
         compositeEncoder.encodeSerializableElement(
            serialDescriptor, 3, (SerializationStrategy<? super List<String>>)serializers[3].getValue(), seraphBulkBlacklistResponse.invalid
         );
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 4) || seraphBulkBlacklistResponse.msTime != 0L) {
         compositeEncoder.encodeLongElement(serialDescriptor, 4, seraphBulkBlacklistResponse.msTime);
      }
   }

   public SeraphBulkBlacklistResponse(
      int mask, boolean success, int code, Map results, List invalid, long msTime, SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, SeraphBulkBlacklistResponseSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.success = false;
      } else {
         this.success = success;
      }

      if ((mask & 2) == 0) {
         this.code = 0;
      } else {
         this.code = code;
      }

      if ((mask & 4) == 0) {
         this.results = MapsKt.emptyMap();
      } else {
         this.results = results;
      }

      if ((mask & 8) == 0) {
         this.invalid = CollectionsKt.emptyList();
      } else {
         this.invalid = invalid;
      }

      if ((mask & 16) == 0) {
         this.msTime = 0L;
      } else {
         this.msTime = msTime;
      }
   }

   public SeraphBulkBlacklistResponse() {
      this(false, 0, null, null, 0L, 31, null);
   }

   public static final Lazy[] getChildSerializerCache() {
      return childSerializerCache;
   }

   static {
      Lazy[] serializers = new Lazy[]{
         null,
         null,
         LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> new LinkedHashMapSerializer<>(StringSerializer.INSTANCE, SeraphBlacklistDataSerializer.INSTANCE)),
         LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> new ArrayListSerializer<>(StringSerializer.INSTANCE)),
         null
      };
      childSerializerCache = serializers;
   }
}
