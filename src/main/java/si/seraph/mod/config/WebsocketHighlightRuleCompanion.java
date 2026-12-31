package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketHighlightRuleCompanion {
   private WebsocketHighlightRuleCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketHighlightRule> serializer() {
      return WebsocketHighlightRuleSerializer.INSTANCE;
   }

   public WebsocketHighlightRuleCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
