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
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Serializable
@SerialName("ERROR")
public final class ServerError implements IncomingMessage {
   @NotNull
   public static final ServerErrorCompanion Companion = new ServerErrorCompanion(null);
   @Nullable
   private final String error;
   @Nullable
   private final String action;
   private final int version;

   public ServerError(@Nullable String error, @Nullable String action, int version) {
      this.error = error;
      this.action = action;
      this.version = version;
   }

   public ServerError(String error, String action, int version, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(((mask & 1) != 0) ? null : error, ((mask & 2) != 0) ? null : action, ((mask & 4) != 0) ? 1 : version);
   }

   @Nullable
   public final String getError() {
      return this.error;
   }

   @Nullable
   public final String getAction() {
      return this.action;
   }

   @Override
   public int getVersion() {
      return this.version;
   }

   @Nullable
   public final String component1() {
      return this.error;
   }

   @Nullable
   public final String component2() {
      return this.action;
   }

   public final int component3() {
      return this.version;
   }

   @NotNull
   public final ServerError copy(@Nullable String error, @Nullable String action, int version) {
      return new ServerError(error, action, version);
   }

   public static ServerError copyWithDefaults(ServerError serverError, String error, String action, int version, int mask, Object unused) {
      if ((mask & 1) != 0) {
         error = serverError.error;
      }

      if ((mask & 2) != 0) {
         action = serverError.action;
      }

      if ((mask & 4) != 0) {
         version = serverError.version;
      }

      return serverError.copy(error, action, version);
   }

   @NotNull
   @Override
   public String toString() {
      return "ServerError(error=" + this.error + ", action=" + this.action + ", version=" + this.version + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.error == null ? 0 : this.error.hashCode();
      hash = hash * 31 + (this.action == null ? 0 : this.action.hashCode());
      return hash * 31 + Integer.hashCode(this.version);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ServerError)) {
         return false;
      } else {
         ServerError serverError = (ServerError)other;
         if (!Intrinsics.areEqual(this.error, serverError.error)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.action, serverError.action) && this.version == serverError.version;
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(ServerError serverError, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || serverError.error != null) {
         compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 0, StringSerializer.INSTANCE, serverError.error);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || serverError.action != null) {
         compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, serverError.action);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || serverError.getVersion() != 1) {
         compositeEncoder.encodeIntElement(serialDescriptor, 2, serverError.getVersion());
      }
   }

   public ServerError(int mask, String error, String action, int version, SerializationConstructorMarker serializationConstructorMarker) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, ServerErrorSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.error = null;
      } else {
         this.error = error;
      }

      if ((mask & 2) == 0) {
         this.action = null;
      } else {
         this.action = action;
      }

      if ((mask & 4) == 0) {
         this.version = 1;
      } else {
         this.version = version;
      }
   }

   public ServerError() {
      this(null, null, 0, 7, null);
   }
}
