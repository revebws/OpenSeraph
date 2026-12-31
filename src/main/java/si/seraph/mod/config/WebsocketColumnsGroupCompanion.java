package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class WebsocketColumnsGroupCompanion {

   private WebsocketColumnsGroupCompanion() {
   }

   @NotNull
   public final <T> KSerializer<WebsocketColumnsGroup<T>> serializer(@NotNull KSerializer<T> kSerializer) {
      return new WebsocketColumnsGroupSerializer<>(kSerializer);
   }

   public WebsocketColumnsGroupCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
