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
public final class SeraphSession {
   @NotNull
   public static final SeraphSessionCompanion Companion = new SeraphSessionCompanion(null);
   private final int version;
   @NotNull
   private final String clientId;
   @NotNull
   private final String refreshToken;
   @NotNull
   private final String sessionId;

   public SeraphSession(int version, @NotNull String clientId, @NotNull String refreshToken, @NotNull String sessionId) {
      this.version = version;
      this.clientId = clientId;
      this.refreshToken = refreshToken;
      this.sessionId = sessionId;
   }

   public SeraphSession(int version, String clientId, String refreshToken, String sessionId, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(((mask & 1) != 0) ? 0 : version, ((mask & 2) != 0) ? "" : clientId, ((mask & 4) != 0) ? "" : refreshToken, ((mask & 8) != 0) ? "" : sessionId);
   }

   public final int getVersion() {
      return this.version;
   }

   @NotNull
   public final String getClientId() {
      return this.clientId;
   }

   @NotNull
   public final String getRefreshToken() {
      return this.refreshToken;
   }

   @NotNull
   public final String getSessionId() {
      return this.sessionId;
   }

   public final int component1() {
      return this.version;
   }

   @NotNull
   public final String component2() {
      return this.clientId;
   }

   @NotNull
   public final String component3() {
      return this.refreshToken;
   }

   @NotNull
   public final String component4() {
      return this.sessionId;
   }

   @NotNull
   public final SeraphSession copy(int version, @NotNull String clientId, @NotNull String refreshToken, @NotNull String sessionId) {
      return new SeraphSession(version, clientId, refreshToken, sessionId);
   }

   @NotNull
   @Override
   public String toString() {
      return "SeraphSession(version="
         + this.version
         + ", clientId="
         + this.clientId
         + ", refreshToken="
         + this.refreshToken
         + ", sessionId="
         + this.sessionId
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = Integer.hashCode(this.version);
      hash = hash * 31 + this.clientId.hashCode();
      hash = hash * 31 + this.refreshToken.hashCode();
      return hash * 31 + this.sessionId.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof SeraphSession)) {
         return false;
      } else {
         SeraphSession seraphSession = (SeraphSession)other;
         if (this.version != seraphSession.version) {
            return false;
         } else if (!Intrinsics.areEqual(this.clientId, seraphSession.clientId)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.refreshToken, seraphSession.refreshToken) && Intrinsics.areEqual(this.sessionId, seraphSession.sessionId);
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(SeraphSession seraphSession, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || seraphSession.version != 0) {
         compositeEncoder.encodeIntElement(serialDescriptor, 0, seraphSession.version);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || !Intrinsics.areEqual(seraphSession.clientId, "")) {
         compositeEncoder.encodeStringElement(serialDescriptor, 1, seraphSession.clientId);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || !Intrinsics.areEqual(seraphSession.refreshToken, "")) {
         compositeEncoder.encodeStringElement(serialDescriptor, 2, seraphSession.refreshToken);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || !Intrinsics.areEqual(seraphSession.sessionId, "")) {
         compositeEncoder.encodeStringElement(serialDescriptor, 3, seraphSession.sessionId);
      }
   }

   public SeraphSession(
      int mask, int version, String clientId, String refreshToken, String sessionId, SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, SeraphSessionSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.version = 0;
      } else {
         this.version = version;
      }

      if ((mask & 2) == 0) {
         this.clientId = "";
      } else {
         this.clientId = clientId;
      }

      if ((mask & 4) == 0) {
         this.refreshToken = "";
      } else {
         this.refreshToken = refreshToken;
      }

      if ((mask & 8) == 0) {
         this.sessionId = "";
      } else {
         this.sessionId = sessionId;
      }
   }

   public SeraphSession() {
      this(0, null, null, null, 15, null);
   }
}
