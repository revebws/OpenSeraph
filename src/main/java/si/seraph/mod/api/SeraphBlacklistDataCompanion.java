package si.seraph.mod.api;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class SeraphBlacklistDataCompanion {
   private SeraphBlacklistDataCompanion() {
   }

   @NotNull
   public final KSerializer<SeraphBlacklistData> serializer() {
      return SeraphBlacklistDataSerializer.INSTANCE;
   }

   public SeraphBlacklistDataCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
