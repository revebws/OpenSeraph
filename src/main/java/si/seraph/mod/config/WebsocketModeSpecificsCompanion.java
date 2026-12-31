package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketModeSpecificsCompanion {
   private WebsocketModeSpecificsCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketModeSpecifics> serializer() {
      return WebsocketModeSpecificsSerializer.INSTANCE;
   }

   public WebsocketModeSpecificsCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
