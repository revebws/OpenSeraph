package si.seraph.mod.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class ThresholdOperatorCompanion {
   private ThresholdOperatorCompanion() {
   }

   @NotNull
   public final KSerializer<ThresholdOperator> serializer() {
      return this.getCachedSerializer();
   }

   private final KSerializer getCachedSerializer() {
      return (KSerializer)ThresholdOperator.getChildSerializerCache().getValue();
   }

   public ThresholdOperatorCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
