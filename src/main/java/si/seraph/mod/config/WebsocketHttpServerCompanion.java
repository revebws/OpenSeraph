package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketHttpServerCompanion {
   private WebsocketHttpServerCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketHttpServer> serializer() {
      return WebsocketHttpServerSerializer.INSTANCE;
   }

   public WebsocketHttpServerCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
