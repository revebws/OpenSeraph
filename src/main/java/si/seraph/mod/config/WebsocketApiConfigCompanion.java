package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketApiConfigCompanion {
   private WebsocketApiConfigCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketApiConfig> serializer() {
      return WebsocketApiConfigSerializer.INSTANCE;
   }

   public WebsocketApiConfigCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
