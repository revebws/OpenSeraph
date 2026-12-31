package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketDuelsColumnsCompanion {
   private WebsocketDuelsColumnsCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketDuelsColumns> serializer() {
      return WebsocketDuelsColumnsSerializer.INSTANCE;
   }

   public WebsocketDuelsColumnsCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
