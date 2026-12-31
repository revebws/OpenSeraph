package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketConfigCompanion {
   private WebsocketConfigCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketConfig> serializer() {
      return WebsocketConfigSerializer.INSTANCE;
   }

   public WebsocketConfigCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
