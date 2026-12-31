package si.seraph.mod.network;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class BedwarsStatsCompanion {
   private BedwarsStatsCompanion() {
   }

   @NotNull
   public final KSerializer<BedwarsStats> serializer() {
      return BedwarsStatsSerializer.INSTANCE;
   }

   public BedwarsStatsCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
