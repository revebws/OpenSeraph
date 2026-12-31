package si.seraph.mod.network;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class DuelsStatsCompanion {
   private DuelsStatsCompanion() {
   }

   @NotNull
   public final KSerializer<DuelsStats> serializer() {
      return DuelsStatsSerializer.INSTANCE;
   }

   public DuelsStatsCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
