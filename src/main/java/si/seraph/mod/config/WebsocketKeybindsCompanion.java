package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketKeybindsCompanion {
   private WebsocketKeybindsCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketKeybinds> serializer() {
      return WebsocketKeybindsSerializer.INSTANCE;
   }

   public WebsocketKeybindsCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
