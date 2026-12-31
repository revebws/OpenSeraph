package si.seraph.mod.feature.http;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebserverHypixelLocationCompanion {
   private WebserverHypixelLocationCompanion() {
   }

   @NotNull
   public final KSerializer<WebserverHypixelLocation> serializer() {
      return WebserverHypixelLocationSerializer.INSTANCE;
   }

   public WebserverHypixelLocationCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
