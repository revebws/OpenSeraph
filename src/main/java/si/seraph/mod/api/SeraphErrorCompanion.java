package si.seraph.mod.api;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class SeraphErrorCompanion {
   private SeraphErrorCompanion() {
   }

   @NotNull
   public final KSerializer<SeraphError> serializer() {
      return SeraphErrorSerializer.INSTANCE;
   }

   public SeraphErrorCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
