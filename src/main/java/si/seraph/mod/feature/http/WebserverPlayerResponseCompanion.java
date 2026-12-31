package si.seraph.mod.feature.http;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebserverPlayerResponseCompanion {
   private WebserverPlayerResponseCompanion() {
   }

   @NotNull
   public final KSerializer<WebserverPlayerResponse> serializer() {
      return WebserverPlayerResponseSerializer.INSTANCE;
   }

   public WebserverPlayerResponseCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
