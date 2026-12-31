package si.seraph.mod.util;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Serializable
final class TexturesPayload {
   @NotNull
   public static final TexturesPayloadCompanion Companion = new TexturesPayloadCompanion(null);
   @NotNull
   private final String profileName;

   public TexturesPayload(@NotNull String profileName) {
      this.profileName = profileName;
   }

   @NotNull
   public final String getProfileName() {
      return this.profileName;
   }

   @NotNull
   public final String component1() {
      return this.profileName;
   }

   @NotNull
   public final TexturesPayload copy(@NotNull String profileName) {
      return new TexturesPayload(profileName);
   }

   @NotNull
   @Override
   public String toString() {
      return "TexturesPayload(profileName=" + this.profileName + ')';
   }

   @Override
   public int hashCode() {
      return this.profileName.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof TexturesPayload)) {
         return false;
      } else {
         TexturesPayload texturesPayload = (TexturesPayload)other;
         return Intrinsics.areEqual(this.profileName, texturesPayload.profileName);
      }
   }

   @JvmStatic
   public static final void writeSelf(TexturesPayload texturesPayload, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      compositeEncoder.encodeStringElement(serialDescriptor, 0, texturesPayload.profileName);
   }

   public TexturesPayload(int mask, String profileName, SerializationConstructorMarker serializationConstructorMarker) {
      super();
      if (1 != (1 & mask)) {
         PluginExceptionsKt.throwMissingFieldException(mask, 1, TexturesPayloadSerializer.INSTANCE.getDescriptor());
      }

      this.profileName = profileName;
   }
}
