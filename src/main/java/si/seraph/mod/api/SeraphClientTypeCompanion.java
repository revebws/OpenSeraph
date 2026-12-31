package si.seraph.mod.api;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class SeraphClientTypeCompanion {
   private SeraphClientTypeCompanion() {
   }

   @NotNull
   public final KSerializer<SeraphClientType> serializer() {
      return this.cachedSerializer();
   }

   private final KSerializer cachedSerializer() {
      return (KSerializer)SeraphClientType.getChildSerializerCache().getValue();
   }

   public SeraphClientTypeCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
