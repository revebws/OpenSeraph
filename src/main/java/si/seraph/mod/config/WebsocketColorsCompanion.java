package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketColorsCompanion {
   private WebsocketColorsCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketColors> serializer() {
      return WebsocketColorsSerializer.INSTANCE;
   }

   public WebsocketColorsCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
