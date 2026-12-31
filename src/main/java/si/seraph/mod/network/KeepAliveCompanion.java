package si.seraph.mod.network;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class KeepAliveCompanion {
   private KeepAliveCompanion() {
   }

   @NotNull
   public final KSerializer<KeepAlive> serializer() {
      return KeepAliveSerializer.INSTANCE;
   }

   public KeepAliveCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
