package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketNicknameAlertsCompanion {
   private WebsocketNicknameAlertsCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketNicknameAlerts> serializer() {
      return WebsocketNicknameAlertsSerializer.INSTANCE;
   }

   public WebsocketNicknameAlertsCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
