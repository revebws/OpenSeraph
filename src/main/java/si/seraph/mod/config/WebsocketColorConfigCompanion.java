package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketColorConfigCompanion {
   private WebsocketColorConfigCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketColorConfig> serializer() {
      return WebsocketColorConfigSerializer.INSTANCE;
   }

   public WebsocketColorConfigCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
