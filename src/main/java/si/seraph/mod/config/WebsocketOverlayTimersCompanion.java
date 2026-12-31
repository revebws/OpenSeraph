package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketOverlayTimersCompanion {
   private WebsocketOverlayTimersCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketOverlayTimers> serializer() {
      return WebsocketOverlayTimersSerializer.INSTANCE;
   }

   public WebsocketOverlayTimersCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
