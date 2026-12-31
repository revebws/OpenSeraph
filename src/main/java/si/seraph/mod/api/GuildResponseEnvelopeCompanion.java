package si.seraph.mod.api;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class GuildResponseEnvelopeCompanion {
   private GuildResponseEnvelopeCompanion() {
   }

   @NotNull
   public final KSerializer<GuildResponseEnvelope> serializer() {
      return GuildResponseEnvelopeSerializer.INSTANCE;
   }

   public GuildResponseEnvelopeCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
