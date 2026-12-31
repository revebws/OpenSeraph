package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketSkywarsColumnsCompanion {
   private WebsocketSkywarsColumnsCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketSkywarsColumns> serializer() {
      return WebsocketSkywarsColumnsSerializer.INSTANCE;
   }

   public WebsocketSkywarsColumnsCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
