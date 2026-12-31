package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketWalter7AddonsCompanion {
   private WebsocketWalter7AddonsCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketWalter7Addons> serializer() {
      return WebsocketWalter7AddonsSerializer.INSTANCE;
   }

   public WebsocketWalter7AddonsCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
