package si.seraph.mod.api;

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
public final class SeraphTokenPayload {
   @NotNull
   public static final SeraphTokenPayloadCompanion Companion = new SeraphTokenPayloadCompanion(null);
   @NotNull
   private final String seraphApiKey;
   @NotNull
   private final String ownerId;
   @NotNull
   private final String grants;
   private final long exp;

   public SeraphTokenPayload(@NotNull String seraphApiKey, @NotNull String ownerId, @NotNull String grants, long exp) {
      this.seraphApiKey = seraphApiKey;
      this.ownerId = ownerId;
      this.grants = grants;
      this.exp = exp;
   }

   @NotNull
   public final String getSeraphApiKey() {
      return this.seraphApiKey;
   }

   @NotNull
   public final String getOwnerId() {
      return this.ownerId;
   }

   @NotNull
   public final String getGrants() {
      return this.grants;
   }

   public final long getExp() {
      return this.exp;
   }

   @NotNull
   public final String component1() {
      return this.seraphApiKey;
   }

   @NotNull
   public final String component2() {
      return this.ownerId;
   }

   @NotNull
   public final String component3() {
      return this.grants;
   }

   public final long component4() {
      return this.exp;
   }

   @NotNull
   public final SeraphTokenPayload copy(@NotNull String seraphApiKey, @NotNull String ownerId, @NotNull String grants, long exp) {
      return new SeraphTokenPayload(seraphApiKey, ownerId, grants, exp);
   }

   @NotNull
   @Override
   public String toString() {
      return "SeraphTokenPayload(seraphApiKey=" + this.seraphApiKey + ", ownerId=" + this.ownerId + ", grants=" + this.grants + ", exp=" + this.exp + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.seraphApiKey.hashCode();
      hash = hash * 31 + this.ownerId.hashCode();
      hash = hash * 31 + this.grants.hashCode();
      return hash * 31 + Long.hashCode(this.exp);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof SeraphTokenPayload)) {
         return false;
      } else {
         SeraphTokenPayload seraphTokenPayload = (SeraphTokenPayload)other;
         if (!Intrinsics.areEqual(this.seraphApiKey, seraphTokenPayload.seraphApiKey)) {
            return false;
         } else if (!Intrinsics.areEqual(this.ownerId, seraphTokenPayload.ownerId)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.grants, seraphTokenPayload.grants) && this.exp == seraphTokenPayload.exp;
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(SeraphTokenPayload seraphTokenPayload, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      compositeEncoder.encodeStringElement(serialDescriptor, 0, seraphTokenPayload.seraphApiKey);
      compositeEncoder.encodeStringElement(serialDescriptor, 1, seraphTokenPayload.ownerId);
      compositeEncoder.encodeStringElement(serialDescriptor, 2, seraphTokenPayload.grants);
      compositeEncoder.encodeLongElement(serialDescriptor, 3, seraphTokenPayload.exp);
   }

   public SeraphTokenPayload(int mask, String seraphApiKey, String ownerId, String grants, long exp, SerializationConstructorMarker serializationConstructorMarker) {
      super();
      if (15 != (15 & mask)) {
         PluginExceptionsKt.throwMissingFieldException(mask, 15, SeraphTokenPayloadSerializer.INSTANCE.getDescriptor());
      }

      this.seraphApiKey = seraphApiKey;
      this.ownerId = ownerId;
      this.grants = grants;
      this.exp = exp;
   }
}
