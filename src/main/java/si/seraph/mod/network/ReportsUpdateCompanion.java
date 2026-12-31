package si.seraph.mod.network;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class ReportsUpdateCompanion {
   private ReportsUpdateCompanion() {
   }

   @NotNull
   public final KSerializer<ReportsUpdate> serializer() {
      return ReportsUpdateSerializer.INSTANCE;
   }

   public ReportsUpdateCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
