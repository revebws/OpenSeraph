package si.seraph.mod.api;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class CustomTagResponseCompanion {
   private CustomTagResponseCompanion() {
   }

   @NotNull
   public final KSerializer<CustomTagResponse> serializer() {
      return CustomTagResponseSerializer.INSTANCE;
   }

   public CustomTagResponseCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
