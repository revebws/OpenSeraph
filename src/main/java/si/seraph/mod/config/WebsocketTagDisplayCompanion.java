package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketTagDisplayCompanion {
   private WebsocketTagDisplayCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketTagDisplay> serializer() {
      return WebsocketTagDisplaySerializer.INSTANCE;
   }

   public WebsocketTagDisplayCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
