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
public final class SeraphSessionSummary {
   @NotNull
   public static final SeraphSessionSummaryCompanion Companion = new SeraphSessionSummaryCompanion(null);
   @NotNull
   private final String id;
   @NotNull
   private final String clientName;
   @NotNull
   private final String deviceLabel;
   @NotNull
   private final String lastSeenAt;
   private final boolean current;

   public SeraphSessionSummary(@NotNull String id, @NotNull String clientName, @NotNull String deviceLabel, @NotNull String lastSeenAt, boolean current) {
      this.id = id;
      this.clientName = clientName;
      this.deviceLabel = deviceLabel;
      this.lastSeenAt = lastSeenAt;
      this.current = current;
   }

   public SeraphSessionSummary(String id, String clientName, String deviceLabel, String lastSeenAt, boolean current, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(
         ((mask & 1) != 0) ? "" : id,
         ((mask & 2) != 0) ? "" : clientName,
         ((mask & 4) != 0) ? "" : deviceLabel,
         ((mask & 8) != 0) ? "" : lastSeenAt,
         ((mask & 16) == 0 && current)
      );
   }

   @NotNull
   public final String getId() {
      return this.id;
   }

   @NotNull
   public final String getClientName() {
      return this.clientName;
   }

   @NotNull
   public final String getDeviceLabel() {
      return this.deviceLabel;
   }

   @NotNull
   public final String getLastSeenAt() {
      return this.lastSeenAt;
   }

   public final boolean isCurrent() {
      return this.current;
   }

   @NotNull
   public final String component1() {
      return this.id;
   }

   @NotNull
   public final String component2() {
      return this.clientName;
   }

   @NotNull
   public final String component3() {
      return this.deviceLabel;
   }

   @NotNull
   public final String component4() {
      return this.lastSeenAt;
   }

   public final boolean component5() {
      return this.current;
   }

   @NotNull
   public final SeraphSessionSummary copy(@NotNull String id, @NotNull String clientName, @NotNull String deviceLabel, @NotNull String lastSeenAt, boolean current) {
      return new SeraphSessionSummary(id, clientName, deviceLabel, lastSeenAt, current);
   }

   @NotNull
   @Override
   public String toString() {
      return "SeraphSessionSummary(id="
         + this.id
         + ", clientName="
         + this.clientName
         + ", deviceLabel="
         + this.deviceLabel
         + ", lastSeenAt="
         + this.lastSeenAt
         + ", current="
         + this.current
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.id.hashCode();
      hash = hash * 31 + this.clientName.hashCode();
      hash = hash * 31 + this.deviceLabel.hashCode();
      hash = hash * 31 + this.lastSeenAt.hashCode();
      return hash * 31 + Boolean.hashCode(this.current);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof SeraphSessionSummary)) {
         return false;
      } else {
         SeraphSessionSummary seraphSessionSummary = (SeraphSessionSummary)other;
         if (!Intrinsics.areEqual(this.id, seraphSessionSummary.id)) {
            return false;
         } else if (!Intrinsics.areEqual(this.clientName, seraphSessionSummary.clientName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.deviceLabel, seraphSessionSummary.deviceLabel)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.lastSeenAt, seraphSessionSummary.lastSeenAt) && this.current == seraphSessionSummary.current;
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(SeraphSessionSummary seraphSessionSummary, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || !Intrinsics.areEqual(seraphSessionSummary.id, "")) {
         compositeEncoder.encodeStringElement(serialDescriptor, 0, seraphSessionSummary.id);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || !Intrinsics.areEqual(seraphSessionSummary.clientName, "")) {
         compositeEncoder.encodeStringElement(serialDescriptor, 1, seraphSessionSummary.clientName);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || !Intrinsics.areEqual(seraphSessionSummary.deviceLabel, "")) {
         compositeEncoder.encodeStringElement(serialDescriptor, 2, seraphSessionSummary.deviceLabel);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || !Intrinsics.areEqual(seraphSessionSummary.lastSeenAt, "")) {
         compositeEncoder.encodeStringElement(serialDescriptor, 3, seraphSessionSummary.lastSeenAt);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 4) || seraphSessionSummary.current) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 4, seraphSessionSummary.current);
      }
   }

   public SeraphSessionSummary(
      int mask,
      String id,
      String clientName,
      String deviceLabel,
      String lastSeenAt,
      boolean current,
      SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, SeraphSessionSummarySerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.id = "";
      } else {
         this.id = id;
      }

      if ((mask & 2) == 0) {
         this.clientName = "";
      } else {
         this.clientName = clientName;
      }

      if ((mask & 4) == 0) {
         this.deviceLabel = "";
      } else {
         this.deviceLabel = deviceLabel;
      }

      if ((mask & 8) == 0) {
         this.lastSeenAt = "";
      } else {
         this.lastSeenAt = lastSeenAt;
      }

      if ((mask & 16) == 0) {
         this.current = false;
      } else {
         this.current = current;
      }
   }

   public SeraphSessionSummary() {
      this(null, null, null, null, false, 31, null);
   }
}
