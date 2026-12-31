package si.seraph.mod.api;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class SeraphOAuthErrorCompanion {
   private SeraphOAuthErrorCompanion() {
   }

   @NotNull
   public final KSerializer<SeraphOAuthError> serializer() {
      return SeraphOAuthErrorSerializer.INSTANCE;
   }

   public SeraphOAuthErrorCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
