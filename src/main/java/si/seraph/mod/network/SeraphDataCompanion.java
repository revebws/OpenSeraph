package si.seraph.mod.network;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class SeraphDataCompanion {
   private SeraphDataCompanion() {
   }

   @NotNull
   public final KSerializer<SeraphData> serializer() {
      return SeraphDataSerializer.INSTANCE;
   }

   public SeraphDataCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
