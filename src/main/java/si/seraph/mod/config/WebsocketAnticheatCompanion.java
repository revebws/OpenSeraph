package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketAnticheatCompanion {
   private WebsocketAnticheatCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketAnticheat> serializer() {
      return WebsocketAnticheatSerializer.INSTANCE;
   }

   public WebsocketAnticheatCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
