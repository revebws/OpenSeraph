package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketOverlayHighlightingCompanion {
   private WebsocketOverlayHighlightingCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketOverlayHighlighting> serializer() {
      return WebsocketOverlayHighlightingSerializer.INSTANCE;
   }

   public WebsocketOverlayHighlightingCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
