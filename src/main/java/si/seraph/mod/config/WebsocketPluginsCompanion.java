package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketPluginsCompanion {
   private WebsocketPluginsCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketPlugins> serializer() {
      return WebsocketPluginsSerializer.INSTANCE;
   }

   public WebsocketPluginsCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
