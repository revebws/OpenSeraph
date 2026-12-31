package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketMiscCompanion {
   private WebsocketMiscCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketMisc> serializer() {
      return WebsocketMiscSerializer.INSTANCE;
   }

   public WebsocketMiscCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
