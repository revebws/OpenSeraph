package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketReplayExtrasCompanion {
   private WebsocketReplayExtrasCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketReplayExtras> serializer() {
      return WebsocketReplayExtrasSerializer.INSTANCE;
   }

   public WebsocketReplayExtrasCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
