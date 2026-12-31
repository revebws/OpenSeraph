package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketAutotextCompanion {
   private WebsocketAutotextCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketAutotext> serializer() {
      return WebsocketAutotextSerializer.INSTANCE;
   }

   public WebsocketAutotextCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
