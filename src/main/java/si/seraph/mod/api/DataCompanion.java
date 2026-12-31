package si.seraph.mod.api;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class DataCompanion {
   private DataCompanion() {
   }

   @NotNull
   public final KSerializer<Data> serializer() {
      return DataSerializer.INSTANCE;
   }

   public DataCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
