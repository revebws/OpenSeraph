package si.seraph.mod.network;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class UpdateMetadataCompanion {
   private UpdateMetadataCompanion() {
   }

   @NotNull
   public final KSerializer<UpdateMetadata> serializer() {
      return UpdateMetadataSerializer.INSTANCE;
   }

   public UpdateMetadataCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
