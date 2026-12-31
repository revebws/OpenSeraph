package si.seraph.mod.api;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class CustomTagSchemaCompanion {
   private CustomTagSchemaCompanion() {
   }

   @NotNull
   public final KSerializer<CustomTagSchema> serializer() {
      return CustomTagSchemaSerializer.INSTANCE;
   }

   public CustomTagSchemaCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
