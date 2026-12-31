package si.seraph.mod.network;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class HypixelStatsCompanion {
   private HypixelStatsCompanion() {
   }

   @NotNull
   public final KSerializer<HypixelStats> serializer() {
      return HypixelStatsSerializer.INSTANCE;
   }

   public HypixelStatsCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
