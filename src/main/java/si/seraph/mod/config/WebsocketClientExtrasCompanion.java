package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketClientExtrasCompanion {
   private WebsocketClientExtrasCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketClientExtras> serializer() {
      return WebsocketClientExtrasSerializer.INSTANCE;
   }

   public WebsocketClientExtrasCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
