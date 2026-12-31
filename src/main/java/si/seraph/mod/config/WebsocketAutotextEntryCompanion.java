package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketAutotextEntryCompanion {
   private WebsocketAutotextEntryCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketAutotextEntry> serializer() {
      return WebsocketAutotextEntrySerializer.INSTANCE;
   }

   public WebsocketAutotextEntryCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
