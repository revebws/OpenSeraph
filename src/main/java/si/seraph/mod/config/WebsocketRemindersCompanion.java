package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketRemindersCompanion {
   private WebsocketRemindersCompanion() {
   }

   @NotNull
   public final KSerializer<WebsocketReminders> serializer() {
      return WebsocketRemindersSerializer.INSTANCE;
   }

   public WebsocketRemindersCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
