package si.seraph.mod.api;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class SeraphBulkBlacklistResponseCompanion {
   private SeraphBulkBlacklistResponseCompanion() {
   }

   @NotNull
   public final KSerializer<SeraphBulkBlacklistResponse> serializer() {
      return SeraphBulkBlacklistResponseSerializer.INSTANCE;
   }

   public SeraphBulkBlacklistResponseCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
