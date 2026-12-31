package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketAnticheatThresholdsCompanion {
   private WebsocketAnticheatThresholdsCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketAnticheatThresholds> serializer() {
      return WebsocketAnticheatThresholdsSerializer.INSTANCE;
   }

   public WebsocketAnticheatThresholdsCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
