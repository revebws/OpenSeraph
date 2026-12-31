package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketExperimentsCompanion {
   private WebsocketExperimentsCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketExperiments> serializer() {
      return WebsocketExperimentsSerializer.INSTANCE;
   }

   public WebsocketExperimentsCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
