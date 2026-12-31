package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketAnticheatAlertsCompanion {
   private WebsocketAnticheatAlertsCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketAnticheatAlerts> serializer() {
      return WebsocketAnticheatAlertsSerializer.INSTANCE;
   }

   public WebsocketAnticheatAlertsCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
