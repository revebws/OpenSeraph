package si.seraph.mod.api;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class SeraphSessionCompanion {
   private SeraphSessionCompanion() {
   }

   @NotNull
   public final KSerializer<SeraphSession> serializer() {
      return SeraphSessionSerializer.INSTANCE;
   }

   public SeraphSessionCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
