package si.seraph.mod.api;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class SeraphSessionSummaryCompanion {
   private SeraphSessionSummaryCompanion() {
   }

   @NotNull
   public final KSerializer<SeraphSessionSummary> serializer() {
      return SeraphSessionSummarySerializer.INSTANCE;
   }

   public SeraphSessionSummaryCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
