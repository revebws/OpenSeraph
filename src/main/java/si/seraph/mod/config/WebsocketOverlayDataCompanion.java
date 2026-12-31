package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketOverlayDataCompanion {
   private WebsocketOverlayDataCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketOverlayData> serializer() {
      return WebsocketOverlayDataSerializer.INSTANCE;
   }

   public WebsocketOverlayDataCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
