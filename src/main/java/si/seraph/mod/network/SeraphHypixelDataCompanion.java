package si.seraph.mod.network;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class SeraphHypixelDataCompanion {
   private SeraphHypixelDataCompanion() {
   }

   @NotNull
   public final KSerializer<SeraphHypixelData> serializer() {
      return SeraphHypixelDataSerializer.INSTANCE;
   }

   public SeraphHypixelDataCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
