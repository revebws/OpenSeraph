package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketBedwarsExtrasCompanion {
   private WebsocketBedwarsExtrasCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketBedwarsExtras> serializer() {
      return WebsocketBedwarsExtrasSerializer.INSTANCE;
   }

   public WebsocketBedwarsExtrasCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
