package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketOverlayCompanion {
   private WebsocketOverlayCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketOverlay> serializer() {
      return WebsocketOverlaySerializer.INSTANCE;
   }

   public WebsocketOverlayCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
