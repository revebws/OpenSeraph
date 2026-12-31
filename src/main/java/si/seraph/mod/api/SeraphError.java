package si.seraph.mod.api;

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
final class SeraphError {
   @NotNull
   public static final SeraphErrorCompanion Companion = new SeraphErrorCompanion(null);
   @Nullable
   private final String cause;
   private static final String TO_STRING_PREFIX = "SeraphError(cause=";

   public SeraphError(@Nullable String cause) {
      this.cause = cause;
   }

   public SeraphError(String cause, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(((mask & 1) != 0) ? null : cause);
   }

   @Nullable
   public final String getCause() {
      return this.cause;
   }

   @Nullable
   public final String component1() {
      return this.cause;
   }

   @NotNull
   public final SeraphError copy(@Nullable String cause) {
      return new SeraphError(cause);
   }

   @NotNull
   @Override
   public String toString() {
      return TO_STRING_PREFIX + this.cause + ')';
   }

   @Override
   public int hashCode() {
      return this.cause == null ? 0 : this.cause.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof SeraphError)) {
         return false;
      } else {
         SeraphError seraphError = (SeraphError)other;
         return Intrinsics.areEqual(this.cause, seraphError.cause);
      }
   }

   @JvmStatic
   public static final void writeSelf(SeraphError seraphError, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || seraphError.cause != null) {
         compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 0, StringSerializer.INSTANCE, seraphError.cause);
      }
   }

   public SeraphError(int mask, String cause, SerializationConstructorMarker serializationConstructorMarker) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, SeraphErrorSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.cause = null;
      } else {
         this.cause = cause;
      }
   }

   public SeraphError() {
      this(null, 1, null);
   }
}
