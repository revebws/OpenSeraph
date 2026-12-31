package si.seraph.mod.network;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class KeepAliveAckCompanion {
   private KeepAliveAckCompanion() {
   }

   @NotNull
   public final KSerializer<KeepAliveAck> serializer() {
      return KeepAliveAckSerializer.INSTANCE;
   }

   public KeepAliveAckCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
