package si.seraph.mod.network;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class UpdateAvailableCompanion {
   private UpdateAvailableCompanion() {
   }

   @NotNull
   public final KSerializer<UpdateAvailable> serializer() {
      return UpdateAvailableSerializer.INSTANCE;
   }

   public UpdateAvailableCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
