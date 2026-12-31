package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketChatExtrasCompanion {
   private WebsocketChatExtrasCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketChatExtras> serializer() {
      return WebsocketChatExtrasSerializer.INSTANCE;
   }

   public WebsocketChatExtrasCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
