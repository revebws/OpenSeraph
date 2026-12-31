package si.seraph.mod.api;

import java.util.UUID;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.util.EpochMillisSerializer;
import si.seraph.mod.util.UuidSerializer;

@Serializable
public final class SeraphBlacklistData {
   @NotNull
   public static final SeraphBlacklistDataCompanion Companion = new SeraphBlacklistDataCompanion(null);
   @NotNull
   private final UUID id;
   private final long timeadded;
   @Nullable
   private final Long lastUpdate;
   @Nullable
   private final String reportBy;
   @NotNull
   private final String reason;
   @NotNull
   private final String reportType;
   @Nullable
   private final String clip;
   @Nullable
   private final String updatedReportBy;
   @Nullable
   private final Long updatedAt;
   @Nullable
   private final String updatedReportReason;
   private final boolean verified;
   @JvmField
   @NotNull
   private static final Lazy<KSerializer<Object>>[] childSerializerCache;

   public SeraphBlacklistData(
      @NotNull UUID id,
      long timeadded,
      @Nullable Long lastUpdate,
      @Nullable String reportBy,
      @NotNull String reason,
      @NotNull String reportType,
      @Nullable String clip,
      @Nullable String updatedReportBy,
      @Nullable Long updatedAt,
      @Nullable String updatedReportReason,
      boolean verified
   ) {
      this.id = id;
      this.timeadded = timeadded;
      this.lastUpdate = lastUpdate;
      this.reportBy = reportBy;
      this.reason = reason;
      this.reportType = reportType;
      this.clip = clip;
      this.updatedReportBy = updatedReportBy;
      this.updatedAt = updatedAt;
      this.updatedReportReason = updatedReportReason;
      this.verified = verified;
   }

   public SeraphBlacklistData(
      UUID uuid,
      long timeadded,
      Long lastUpdate,
      String reportBy,
      String reason,
      String reportType,
      String clip,
      String updatedReportBy,
      Long updatedAt,
      String updatedReportReason,
      boolean verified,
      int mask,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(
         uuid,
         timeadded,
         ((mask & 4) != 0) ? null : lastUpdate,
         ((mask & 8) != 0) ? null : reportBy,
         reason,
         reportType,
         ((mask & 64) != 0) ? null : clip,
         ((mask & 128) != 0) ? null : updatedReportBy,
         ((mask & 256) != 0) ? null : updatedAt,
         ((mask & 512) != 0) ? null : updatedReportReason,
         ((mask & 1024) == 0 && verified)
      );
   }

   @NotNull
   public final UUID getId() {
      return this.id;
   }

   public final long getTimeadded() {
      return this.timeadded;
   }

   @Nullable
   public final Long getLastUpdate() {
      return this.lastUpdate;
   }

   @Nullable
   public final String getReportBy() {
      return this.reportBy;
   }

   @NotNull
   public final String getReason() {
      return this.reason;
   }

   @NotNull
   public final String getReportType() {
      return this.reportType;
   }

   @Nullable
   public final String getClip() {
      return this.clip;
   }

   @Nullable
   public final String getUpdatedReportBy() {
      return this.updatedReportBy;
   }

   @Nullable
   public final Long getUpdatedAt() {
      return this.updatedAt;
   }

   @Nullable
   public final String getUpdatedReportReason() {
      return this.updatedReportReason;
   }

   public final boolean isVerified() {
      return this.verified;
   }

   @NotNull
   public final UUID component1() {
      return this.id;
   }

   public final long component2() {
      return this.timeadded;
   }

   @Nullable
   public final Long component3() {
      return this.lastUpdate;
   }

   @Nullable
   public final String component4() {
      return this.reportBy;
   }

   @NotNull
   public final String component5() {
      return this.reason;
   }

   @NotNull
   public final String component6() {
      return this.reportType;
   }

   @Nullable
   public final String component7() {
      return this.clip;
   }

   @Nullable
   public final String component8() {
      return this.updatedReportBy;
   }

   @Nullable
   public final Long component9() {
      return this.updatedAt;
   }

   @Nullable
   public final String component10() {
      return this.updatedReportReason;
   }

   public final boolean component11() {
      return this.verified;
   }

   @NotNull
   public final SeraphBlacklistData copy(
      @NotNull UUID id,
      long timeadded,
      @Nullable Long lastUpdate,
      @Nullable String reportBy,
      @NotNull String reason,
      @NotNull String reportType,
      @Nullable String clip,
      @Nullable String updatedReportBy,
      @Nullable Long updatedAt,
      @Nullable String updatedReportReason,
      boolean verified
   ) {
      return new SeraphBlacklistData(id, timeadded, lastUpdate, reportBy, reason, reportType, clip, updatedReportBy, updatedAt, updatedReportReason, verified);
   }

   @NotNull
   @Override
   public String toString() {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("SeraphBlacklistData(id=")
         .append(this.id)
         .append(", timeadded=")
         .append(this.timeadded)
         .append(", lastUpdate=")
         .append(this.lastUpdate)
         .append(", reportBy=")
         .append(this.reportBy)
         .append(", reason=")
         .append(this.reason)
         .append(", reportType=")
         .append(this.reportType)
         .append(", clip=")
         .append(this.clip)
         .append(", updatedReportBy=")
         .append(this.updatedReportBy)
         .append(", updatedAt=")
         .append(this.updatedAt)
         .append(", updatedReportReason=")
         .append(this.updatedReportReason)
         .append(", verified=")
         .append(this.verified)
         .append(')');
      return stringBuilder.toString();
   }

   @Override
   public int hashCode() {
      int hash = this.id.hashCode();
      hash = hash * 31 + Long.hashCode(this.timeadded);
      hash = hash * 31 + (this.lastUpdate == null ? 0 : this.lastUpdate.hashCode());
      hash = hash * 31 + (this.reportBy == null ? 0 : this.reportBy.hashCode());
      hash = hash * 31 + this.reason.hashCode();
      hash = hash * 31 + this.reportType.hashCode();
      hash = hash * 31 + (this.clip == null ? 0 : this.clip.hashCode());
      hash = hash * 31 + (this.updatedReportBy == null ? 0 : this.updatedReportBy.hashCode());
      hash = hash * 31 + (this.updatedAt == null ? 0 : this.updatedAt.hashCode());
      hash = hash * 31 + (this.updatedReportReason == null ? 0 : this.updatedReportReason.hashCode());
      return hash * 31 + Boolean.hashCode(this.verified);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof SeraphBlacklistData)) {
         return false;
      } else {
         SeraphBlacklistData seraphBlacklistData = (SeraphBlacklistData)other;
         if (!Intrinsics.areEqual(this.id, seraphBlacklistData.id)) {
            return false;
         } else if (this.timeadded != seraphBlacklistData.timeadded) {
            return false;
         } else if (!Intrinsics.areEqual(this.lastUpdate, seraphBlacklistData.lastUpdate)) {
            return false;
         } else if (!Intrinsics.areEqual(this.reportBy, seraphBlacklistData.reportBy)) {
            return false;
         } else if (!Intrinsics.areEqual(this.reason, seraphBlacklistData.reason)) {
            return false;
         } else if (!Intrinsics.areEqual(this.reportType, seraphBlacklistData.reportType)) {
            return false;
         } else if (!Intrinsics.areEqual(this.clip, seraphBlacklistData.clip)) {
            return false;
         } else if (!Intrinsics.areEqual(this.updatedReportBy, seraphBlacklistData.updatedReportBy)) {
            return false;
         } else if (!Intrinsics.areEqual(this.updatedAt, seraphBlacklistData.updatedAt)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.updatedReportReason, seraphBlacklistData.updatedReportReason) && this.verified == seraphBlacklistData.verified;
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(SeraphBlacklistData seraphBlacklistData, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      Lazy[] serializers = childSerializerCache;
      compositeEncoder.encodeSerializableElement(serialDescriptor, 0, (SerializationStrategy<? super UUID>)serializers[0].getValue(), seraphBlacklistData.id);
      compositeEncoder.encodeSerializableElement(serialDescriptor, 1, (SerializationStrategy<? super Long>)serializers[1].getValue(), seraphBlacklistData.timeadded);
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || seraphBlacklistData.lastUpdate != null) {
         compositeEncoder.encodeNullableSerializableElement(
            serialDescriptor, 2, (SerializationStrategy<? super Long>)serializers[2].getValue(), seraphBlacklistData.lastUpdate
         );
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || seraphBlacklistData.reportBy != null) {
         compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 3, StringSerializer.INSTANCE, seraphBlacklistData.reportBy);
      }

      compositeEncoder.encodeStringElement(serialDescriptor, 4, seraphBlacklistData.reason);
      compositeEncoder.encodeStringElement(serialDescriptor, 5, seraphBlacklistData.reportType);
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 6) || seraphBlacklistData.clip != null) {
         compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, seraphBlacklistData.clip);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 7) || seraphBlacklistData.updatedReportBy != null) {
         compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 7, StringSerializer.INSTANCE, seraphBlacklistData.updatedReportBy);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 8) || seraphBlacklistData.updatedAt != null) {
         compositeEncoder.encodeNullableSerializableElement(
            serialDescriptor, 8, (SerializationStrategy<? super Long>)serializers[8].getValue(), seraphBlacklistData.updatedAt
         );
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 9) || seraphBlacklistData.updatedReportReason != null) {
         compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 9, StringSerializer.INSTANCE, seraphBlacklistData.updatedReportReason);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 10) || seraphBlacklistData.verified) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 10, seraphBlacklistData.verified);
      }
   }

   public SeraphBlacklistData(
      int mask,
      UUID id,
      long timeadded,
      Long lastUpdate,
      String reportBy,
      String reason,
      String reportType,
      String clip,
      String updatedReportBy,
      Long updatedAt,
      String updatedReportReason,
      boolean verified,
      SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if (51 != (51 & mask)) {
         PluginExceptionsKt.throwMissingFieldException(mask, 51, SeraphBlacklistDataSerializer.INSTANCE.getDescriptor());
      }

      this.id = id;
      this.timeadded = timeadded;
      if ((mask & 4) == 0) {
         this.lastUpdate = null;
      } else {
         this.lastUpdate = lastUpdate;
      }

      if ((mask & 8) == 0) {
         this.reportBy = null;
      } else {
         this.reportBy = reportBy;
      }

      this.reason = reason;
      this.reportType = reportType;
      if ((mask & 64) == 0) {
         this.clip = null;
      } else {
         this.clip = clip;
      }

      if ((mask & 128) == 0) {
         this.updatedReportBy = null;
      } else {
         this.updatedReportBy = updatedReportBy;
      }

      if ((mask & 256) == 0) {
         this.updatedAt = null;
      } else {
         this.updatedAt = updatedAt;
      }

      if ((mask & 512) == 0) {
         this.updatedReportReason = null;
      } else {
         this.updatedReportReason = updatedReportReason;
      }

      if ((mask & 1024) == 0) {
         this.verified = false;
      } else {
         this.verified = verified;
      }
   }

   public static final Lazy[] getChildSerializerCache() {
      return childSerializerCache;
   }

   static {
      Lazy[] serializers = new Lazy[]{
         LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> new UuidSerializer()),
         LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> new EpochMillisSerializer()),
         LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> new EpochMillisSerializer()),
         null,
         null,
         null,
         null,
         null,
         LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> new EpochMillisSerializer()),
         null,
         null
      };
      childSerializerCache = serializers;
   }
}
