package si.seraph.mod.api;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class DeviceAuthorisationCompanion {
   private DeviceAuthorisationCompanion() {
   }

   @NotNull
   public final KSerializer<DeviceAuthorisation> serializer() {
      return DeviceAuthorisationSerializer.INSTANCE;
   }

   public DeviceAuthorisationCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
