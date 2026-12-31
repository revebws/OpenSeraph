package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketEnumColourRuleCompanion {
   private WebsocketEnumColourRuleCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketEnumColourRule> serializer() {
      return WebsocketEnumColourRuleSerializer.INSTANCE;
   }

   public WebsocketEnumColourRuleCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
