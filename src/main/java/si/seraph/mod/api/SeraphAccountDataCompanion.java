package si.seraph.mod.api;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class SeraphAccountDataCompanion {
   private SeraphAccountDataCompanion() {
   }

   @NotNull
   public final KSerializer<SeraphAccountData> serializer() {
      return SeraphAccountDataSerializer.INSTANCE;
   }

   public SeraphAccountDataCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
