package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketTagsCompanion {
   private WebsocketTagsCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketTags> serializer() {
      return WebsocketTagsSerializer.INSTANCE;
   }

   public WebsocketTagsCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
