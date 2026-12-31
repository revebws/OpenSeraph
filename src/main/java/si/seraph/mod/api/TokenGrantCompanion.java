package si.seraph.mod.api;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class TokenGrantCompanion {
   private TokenGrantCompanion() {
   }

   @NotNull
   public final KSerializer<TokenGrant> serializer() {
      return TokenGrantSerializer.INSTANCE;
   }

   public TokenGrantCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
