package si.seraph.mod.network;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Serializable
@SerialName("UPDATE_AVAILABLE")
public final class UpdateAvailable implements IncomingMessage {
   @NotNull
   public static final UpdateAvailableCompanion Companion = new UpdateAvailableCompanion(null);
   @Nullable
   private final UpdateMetadata update;
   private final int version;

   public UpdateAvailable(@Nullable UpdateMetadata update, int version) {
      this.update = update;
      this.version = version;
   }

   public UpdateAvailable(UpdateMetadata updateMetadata, int version, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(((mask & 1) != 0) ? null : updateMetadata, ((mask & 2) != 0) ? 1 : version);
   }

   @Nullable
   public final UpdateMetadata getUpdate() {
      return this.update;
   }

   @Override
   public int getVersion() {
      return this.version;
   }

   @Nullable
   public final UpdateMetadata component1() {
      return this.update;
   }

   public final int component2() {
      return this.version;
   }

   @NotNull
   public final UpdateAvailable copy(@Nullable UpdateMetadata updateMetadata, int version) {
      return new UpdateAvailable(updateMetadata, version);
   }

   public static UpdateAvailable copyWithDefaults(UpdateAvailable updateAvailable, UpdateMetadata updateMetadata, int version, int mask, Object unused) {
      if ((mask & 1) != 0) {
         updateMetadata = updateAvailable.update;
      }

      if ((mask & 2) != 0) {
         version = updateAvailable.version;
      }

      return updateAvailable.copy(updateMetadata, version);
   }

   @NotNull
   @Override
   public String toString() {
      return "UpdateAvailable(update=" + this.update + ", version=" + this.version + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.update == null ? 0 : this.update.hashCode();
      return hash * 31 + Integer.hashCode(this.version);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof UpdateAvailable)) {
         return false;
      } else {
         UpdateAvailable updateAvailable = (UpdateAvailable)other;
         return Intrinsics.areEqual(this.update, updateAvailable.update) && this.version == updateAvailable.version;
      }
   }

   @JvmStatic
   public static final void writeSelf(UpdateAvailable updateAvailable, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || updateAvailable.update != null) {
         compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 0, UpdateMetadataSerializer.INSTANCE, updateAvailable.update);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || updateAvailable.getVersion() != 1) {
         compositeEncoder.encodeIntElement(serialDescriptor, 1, updateAvailable.getVersion());
      }
   }

   public UpdateAvailable(int mask, UpdateMetadata update, int version, SerializationConstructorMarker serializationConstructorMarker) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, UpdateAvailableSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.update = null;
      } else {
         this.update = update;
      }

      if ((mask & 2) == 0) {
         this.version = 1;
      } else {
         this.version = version;
      }
   }

   public UpdateAvailable() {
      this(null, 0, 3, null);
   }
}
