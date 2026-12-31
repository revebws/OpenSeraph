package si.seraph.mod.api;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class SeraphPingDataCompanion {
   private SeraphPingDataCompanion() {
   }

   @NotNull
   public final KSerializer<SeraphPingData> serializer() {
      return SeraphPingDataSerializer.INSTANCE;
   }

   public SeraphPingDataCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
