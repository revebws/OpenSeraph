package si.seraph.mod.api;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class ClientDataCompanion {
   private ClientDataCompanion() {
   }

   @NotNull
   public final KSerializer<ClientData> serializer() {
      return ClientDataSerializer.INSTANCE;
   }

   public ClientDataCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
