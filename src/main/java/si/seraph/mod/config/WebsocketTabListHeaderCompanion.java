package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketTabListHeaderCompanion {
   private WebsocketTabListHeaderCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketTabListHeader> serializer() {
      return WebsocketTabListHeaderSerializer.INSTANCE;
   }

   public WebsocketTabListHeaderCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
