package si.seraph.mod.network;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Serializable
public final class UpdateMetadata {
   @NotNull
   public static final UpdateMetadataCompanion Companion = new UpdateMetadataCompanion(null);
   @NotNull
   private final String version;
   @Nullable
   private final String url;
   @Nullable
   private final String changelog;
   private final boolean mandatory;

   public UpdateMetadata(@NotNull String version, @Nullable String url, @Nullable String changelog, boolean mandatory) {
      this.version = version;
      this.url = url;
      this.changelog = changelog;
      this.mandatory = mandatory;
   }

   public UpdateMetadata(String version, String url, String changelog, boolean mandatory, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(((mask & 1) != 0) ? "" : version, ((mask & 2) != 0) ? null : url, ((mask & 4) != 0) ? null : changelog, (mask & 8) == 0 && mandatory);
   }

   @NotNull
   public final String getVersion() {
      return this.version;
   }

   @Nullable
   public final String getUrl() {
      return this.url;
   }

   @Nullable
   public final String getChangelog() {
      return this.changelog;
   }

   public final boolean isMandatory() {
      return this.mandatory;
   }

   @NotNull
   public final String component1() {
      return this.version;
   }

   @Nullable
   public final String component2() {
      return this.url;
   }

   @Nullable
   public final String component3() {
      return this.changelog;
   }

   public final boolean component4() {
      return this.mandatory;
   }

   @NotNull
   public final UpdateMetadata copy(@NotNull String version, @Nullable String url, @Nullable String changelog, boolean mandatory) {
      return new UpdateMetadata(version, url, changelog, mandatory);
   }

   @NotNull
   @Override
   public String toString() {
      return "UpdateMetadata(version=" + this.version + ", url=" + this.url + ", changelog=" + this.changelog + ", mandatory=" + this.mandatory + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.version.hashCode();
      hash = hash * 31 + (this.url == null ? 0 : this.url.hashCode());
      hash = hash * 31 + (this.changelog == null ? 0 : this.changelog.hashCode());
      return hash * 31 + Boolean.hashCode(this.mandatory);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof UpdateMetadata)) {
         return false;
      } else {
         UpdateMetadata updateMetadata = (UpdateMetadata)other;
         if (!Intrinsics.areEqual(this.version, updateMetadata.version)) {
            return false;
         } else if (!Intrinsics.areEqual(this.url, updateMetadata.url)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.changelog, updateMetadata.changelog) && this.mandatory == updateMetadata.mandatory;
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(UpdateMetadata updateMetadata, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || !Intrinsics.areEqual(updateMetadata.version, "")) {
         compositeEncoder.encodeStringElement(serialDescriptor, 0, updateMetadata.version);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || updateMetadata.url != null) {
         compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, updateMetadata.url);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || updateMetadata.changelog != null) {
         compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, updateMetadata.changelog);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || updateMetadata.mandatory) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 3, updateMetadata.mandatory);
      }
   }

   public UpdateMetadata(int mask, String version, String url, String changelog, boolean mandatory, SerializationConstructorMarker serializationConstructorMarker) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, UpdateMetadataSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.version = "";
      } else {
         this.version = version;
      }

      if ((mask & 2) == 0) {
         this.url = null;
      } else {
         this.url = url;
      }

      if ((mask & 4) == 0) {
         this.changelog = null;
      } else {
         this.changelog = changelog;
      }

      if ((mask & 8) == 0) {
         this.mandatory = false;
      } else {
         this.mandatory = mandatory;
      }
   }

   public UpdateMetadata() {
      this(null, null, null, false, 15, null);
   }
}
