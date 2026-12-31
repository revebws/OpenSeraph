package si.seraph.mod.api;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class SeraphTokenPayloadCompanion {
   private SeraphTokenPayloadCompanion() {
   }

   @NotNull
   public final KSerializer<SeraphTokenPayload> serializer() {
      return SeraphTokenPayloadSerializer.INSTANCE;
   }

   public SeraphTokenPayloadCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
