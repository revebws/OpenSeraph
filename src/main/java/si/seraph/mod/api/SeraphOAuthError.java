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
public final class SeraphOAuthError {
   @NotNull
   public static final SeraphOAuthErrorCompanion Companion = new SeraphOAuthErrorCompanion(null);
   @NotNull
   private final String error;
   @NotNull
   private final String errorDescription;

   public SeraphOAuthError(@NotNull String error, @NotNull String errorDescription) {
      this.error = error;
      this.errorDescription = errorDescription;
   }

   public SeraphOAuthError(String error, String errorDescription, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(((mask & 1) != 0) ? "" : error, ((mask & 2) != 0) ? "" : errorDescription);
   }

   @NotNull
   public final String getError() {
      return this.error;
   }

   @NotNull
   public final String getErrorDescription() {
      return this.errorDescription;
   }

   @NotNull
   public final String component1() {
      return this.error;
   }

   @NotNull
   public final String component2() {
      return this.errorDescription;
   }

   @NotNull
   public final SeraphOAuthError copy(@NotNull String error, @NotNull String errorDescription) {
      return new SeraphOAuthError(error, errorDescription);
   }

   @NotNull
   @Override
   public String toString() {
      return "SeraphOAuthError(error=" + this.error + ", errorDescription=" + this.errorDescription + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.error.hashCode();
      return hash * 31 + this.errorDescription.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof SeraphOAuthError)) {
         return false;
      } else {
         SeraphOAuthError seraphOAuthError = (SeraphOAuthError)other;
         return Intrinsics.areEqual(this.error, seraphOAuthError.error) && Intrinsics.areEqual(this.errorDescription, seraphOAuthError.errorDescription);
      }
   }

   @JvmStatic
   public static final void writeSelf(SeraphOAuthError seraphOAuthError, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || !Intrinsics.areEqual(seraphOAuthError.error, "")) {
         compositeEncoder.encodeStringElement(serialDescriptor, 0, seraphOAuthError.error);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || !Intrinsics.areEqual(seraphOAuthError.errorDescription, "")) {
         compositeEncoder.encodeStringElement(serialDescriptor, 1, seraphOAuthError.errorDescription);
      }
   }

   public SeraphOAuthError(int mask, String error, String errorDescription, SerializationConstructorMarker serializationConstructorMarker) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, SeraphOAuthErrorSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.error = "";
      } else {
         this.error = error;
      }

      if ((mask & 2) == 0) {
         this.errorDescription = "";
      } else {
         this.errorDescription = errorDescription;
      }
   }

   public SeraphOAuthError() {
      this(null, null, 3, null);
   }
}
