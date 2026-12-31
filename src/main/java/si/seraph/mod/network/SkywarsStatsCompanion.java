package si.seraph.mod.network;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class SkywarsStatsCompanion {
   private SkywarsStatsCompanion() {
   }

   @NotNull
   public final KSerializer<SkywarsStats> serializer() {
      return SkywarsStatsSerializer.INSTANCE;
   }

   public SkywarsStatsCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
