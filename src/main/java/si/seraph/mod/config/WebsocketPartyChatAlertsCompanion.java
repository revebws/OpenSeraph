package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketPartyChatAlertsCompanion {
   private WebsocketPartyChatAlertsCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketPartyChatAlerts> serializer() {
      return WebsocketPartyChatAlertsSerializer.INSTANCE;
   }

   public WebsocketPartyChatAlertsCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
