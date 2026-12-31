package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class AlertDisplayTypeCompanion {
   private AlertDisplayTypeCompanion() {
   }

   @NotNull
   public final KSerializer<AlertDisplayType> serializer() {
      return this.getCachedSerializer();
   }

   private final KSerializer getCachedSerializer() {
      return (KSerializer)AlertDisplayType.getChildSerializerCache().getValue();
   }

   public AlertDisplayTypeCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
