package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketBlacklistAlertsCompanion {
   private WebsocketBlacklistAlertsCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketBlacklistAlerts> serializer() {
      return WebsocketBlacklistAlertsSerializer.INSTANCE;
   }

   public WebsocketBlacklistAlertsCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
