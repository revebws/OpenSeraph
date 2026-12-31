package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketColorRuleCompanion {
   private WebsocketColorRuleCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketColorRule> serializer() {
      return WebsocketColorRuleSerializer.INSTANCE;
   }

   public WebsocketColorRuleCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
