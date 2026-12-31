package si.seraph.mod.api;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class SessionListingCompanion {
   private SessionListingCompanion() {
   }

   @NotNull
   public final KSerializer<SessionListing> serializer() {
      return SessionListingSerializer.INSTANCE;
   }

   public SessionListingCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
