package si.seraph.mod.feature.http;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebserverPlayerEntryCompanion {
   private WebserverPlayerEntryCompanion() {
   }

   @NotNull
   public final KSerializer<WebserverPlayerEntry> serializer() {
      return WebserverPlayerEntrySerializer.INSTANCE;
   }

   public WebserverPlayerEntryCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
