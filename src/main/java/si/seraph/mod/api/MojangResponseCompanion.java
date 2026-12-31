package si.seraph.mod.api;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class MojangResponseCompanion {
   private MojangResponseCompanion() {
   }

   @NotNull
   public final KSerializer<MojangResponse> serializer() {
      return MojangResponseSerializer.INSTANCE;
   }

   public MojangResponseCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
