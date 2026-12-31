package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketTabListLayoutCompanion {
   private WebsocketTabListLayoutCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketTabListLayout> serializer() {
      return WebsocketTabListLayoutSerializer.INSTANCE;
   }

   public WebsocketTabListLayoutCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
