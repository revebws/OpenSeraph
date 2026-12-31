package si.seraph.mod.api;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class PingDataCompanion {
   private PingDataCompanion() {
   }

   @NotNull
   public final KSerializer<PingData> serializer() {
      return PingDataSerializer.INSTANCE;
   }

   public PingDataCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
