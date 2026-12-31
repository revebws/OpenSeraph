package si.seraph.mod.api;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class GuildResponseCompanion {
   private GuildResponseCompanion() {
   }

   @NotNull
   public final KSerializer<GuildResponse> serializer() {
      return GuildResponseSerializer.INSTANCE;
   }

   public GuildResponseCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
