package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketAnticheatChecksCompanion {
   private WebsocketAnticheatChecksCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketAnticheatChecks> serializer() {
      return WebsocketAnticheatChecksSerializer.INSTANCE;
   }

   public WebsocketAnticheatChecksCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
