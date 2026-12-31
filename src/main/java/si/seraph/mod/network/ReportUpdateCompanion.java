package si.seraph.mod.network;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class ReportUpdateCompanion {
   private ReportUpdateCompanion() {
   }

   @NotNull
   public final KSerializer<ReportUpdate> serializer() {
      return ReportUpdateSerializer.INSTANCE;
   }

   public ReportUpdateCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
