package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketTabListCompanion {
   private WebsocketTabListCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketTabList> serializer() {
      return WebsocketTabListSerializer.INSTANCE;
   }

   public WebsocketTabListCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
