package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketModeSpecificOverlayCompanion {
   private WebsocketModeSpecificOverlayCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketModeSpecificOverlay> serializer() {
      return WebsocketModeSpecificOverlaySerializer.INSTANCE;
   }

   public WebsocketModeSpecificOverlayCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
