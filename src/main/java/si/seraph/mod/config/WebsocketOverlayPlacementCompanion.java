package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketOverlayPlacementCompanion {
   private WebsocketOverlayPlacementCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketOverlayPlacement> serializer() {
      return WebsocketOverlayPlacementSerializer.INSTANCE;
   }

   public WebsocketOverlayPlacementCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
