package si.seraph.mod.network;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class UpdateSubscribeCompanion {
   private UpdateSubscribeCompanion() {
   }

   @NotNull
   public final KSerializer<UpdateSubscribe> serializer() {
      return UpdateSubscribeSerializer.INSTANCE;
   }

   public UpdateSubscribeCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
