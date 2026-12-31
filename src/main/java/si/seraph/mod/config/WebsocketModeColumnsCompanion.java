package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketModeColumnsCompanion {
   private WebsocketModeColumnsCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketModeColumns> serializer() {
      return WebsocketModeColumnsSerializer.INSTANCE;
   }

   public WebsocketModeColumnsCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
