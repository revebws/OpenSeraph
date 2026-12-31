package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketBedwarsColumnsCompanion {
   private WebsocketBedwarsColumnsCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketBedwarsColumns> serializer() {
      return WebsocketBedwarsColumnsSerializer.INSTANCE;
   }

   public WebsocketBedwarsColumnsCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
