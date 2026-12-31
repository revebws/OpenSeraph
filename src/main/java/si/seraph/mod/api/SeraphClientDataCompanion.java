package si.seraph.mod.api;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class SeraphClientDataCompanion {
   private SeraphClientDataCompanion() {
   }

   @NotNull
   public final KSerializer<SeraphClientData> serializer() {
      return SeraphClientDataSerializer.INSTANCE;
   }

   public SeraphClientDataCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
