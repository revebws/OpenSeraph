package si.seraph.mod.network;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class ServerErrorCompanion {
   private ServerErrorCompanion() {
   }

   @NotNull
   public final KSerializer<ServerError> serializer() {
      return ServerErrorSerializer.INSTANCE;
   }

   public ServerErrorCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
