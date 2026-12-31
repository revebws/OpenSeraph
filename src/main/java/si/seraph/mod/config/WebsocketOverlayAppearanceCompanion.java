package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketOverlayAppearanceCompanion {
   private WebsocketOverlayAppearanceCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketOverlayAppearance> serializer() {
      return WebsocketOverlayAppearanceSerializer.INSTANCE;
   }

   public WebsocketOverlayAppearanceCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
