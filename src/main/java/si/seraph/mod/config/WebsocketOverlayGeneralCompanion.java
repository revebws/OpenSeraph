package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketOverlayGeneralCompanion {
   private WebsocketOverlayGeneralCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketOverlayGeneral> serializer() {
      return WebsocketOverlayGeneralSerializer.INSTANCE;
   }

   public WebsocketOverlayGeneralCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
