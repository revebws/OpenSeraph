package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketTabListRowsCompanion {
   private WebsocketTabListRowsCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketTabListRows> serializer() {
      return WebsocketTabListRowsSerializer.INSTANCE;
   }

   public WebsocketTabListRowsCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
