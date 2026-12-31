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
public final class TokenGrant {
   @NotNull
   public static final TokenGrantCompanion Companion = new TokenGrantCompanion(null);
   @NotNull
   private final String accessToken;
   @NotNull
   private final String refreshToken;
   private final long expiresIn;
   @NotNull
   private final String sessionId;
   @NotNull
   private final String scope;

   public TokenGrant(@NotNull String accessToken, @NotNull String refreshToken, long expiresIn, @NotNull String sessionId, @NotNull String scope) {
      this.accessToken = accessToken;
      this.refreshToken = refreshToken;
      this.expiresIn = expiresIn;
      this.sessionId = sessionId;
      this.scope = scope;
   }

   public TokenGrant(String accessToken, String refreshToken, long expiresIn, String sessionId, String scope, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(accessToken, refreshToken, expiresIn, ((mask & 8) != 0) ? "" : sessionId, ((mask & 16) != 0) ? "" : scope);
   }

   @NotNull
   public final String getAccessToken() {
      return this.accessToken;
   }

   @NotNull
   public final String getRefreshToken() {
      return this.refreshToken;
   }

   public final long getExpiresIn() {
      return this.expiresIn;
   }

   @NotNull
   public final String getSessionId() {
      return this.sessionId;
   }

   @NotNull
   public final String getScope() {
      return this.scope;
   }

   @NotNull
   public final String component1() {
      return this.accessToken;
   }

   @NotNull
   public final String component2() {
      return this.refreshToken;
   }

   public final long component3() {
      return this.expiresIn;
   }

   @NotNull
   public final String component4() {
      return this.sessionId;
   }

   @NotNull
   public final String component5() {
      return this.scope;
   }

   @NotNull
   public final TokenGrant copy(@NotNull String accessToken, @NotNull String refreshToken, long expiresIn, @NotNull String sessionId, @NotNull String scope) {
      return new TokenGrant(accessToken, refreshToken, expiresIn, sessionId, scope);
   }

   @NotNull
   @Override
   public String toString() {
      return "TokenGrant(accessToken="
         + this.accessToken
         + ", refreshToken="
         + this.refreshToken
         + ", expiresIn="
         + this.expiresIn
         + ", sessionId="
         + this.sessionId
         + ", scope="
         + this.scope
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.accessToken.hashCode();
      hash = hash * 31 + this.refreshToken.hashCode();
      hash = hash * 31 + Long.hashCode(this.expiresIn);
      hash = hash * 31 + this.sessionId.hashCode();
      return hash * 31 + this.scope.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof TokenGrant)) {
         return false;
      } else {
         TokenGrant tokenGrant = (TokenGrant)other;
         if (!Intrinsics.areEqual(this.accessToken, tokenGrant.accessToken)) {
            return false;
         } else if (!Intrinsics.areEqual(this.refreshToken, tokenGrant.refreshToken)) {
            return false;
         } else if (this.expiresIn != tokenGrant.expiresIn) {
            return false;
         } else {
            return Intrinsics.areEqual(this.sessionId, tokenGrant.sessionId) && Intrinsics.areEqual(this.scope, tokenGrant.scope);
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(TokenGrant tokenGrant, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      compositeEncoder.encodeStringElement(serialDescriptor, 0, tokenGrant.accessToken);
      compositeEncoder.encodeStringElement(serialDescriptor, 1, tokenGrant.refreshToken);
      compositeEncoder.encodeLongElement(serialDescriptor, 2, tokenGrant.expiresIn);
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || !Intrinsics.areEqual(tokenGrant.sessionId, "")) {
         compositeEncoder.encodeStringElement(serialDescriptor, 3, tokenGrant.sessionId);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 4) || !Intrinsics.areEqual(tokenGrant.scope, "")) {
         compositeEncoder.encodeStringElement(serialDescriptor, 4, tokenGrant.scope);
      }
   }

   public TokenGrant(
      int mask,
      String accessToken,
      String refreshToken,
      long expiresIn,
      String sessionId,
      String scope,
      SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if (7 != (7 & mask)) {
         PluginExceptionsKt.throwMissingFieldException(mask, 7, TokenGrantSerializer.INSTANCE.getDescriptor());
      }

      this.accessToken = accessToken;
      this.refreshToken = refreshToken;
      this.expiresIn = expiresIn;
      if ((mask & 8) == 0) {
         this.sessionId = "";
      } else {
         this.sessionId = sessionId;
      }

      if ((mask & 16) == 0) {
         this.scope = "";
      } else {
         this.scope = scope;
      }
   }
}
