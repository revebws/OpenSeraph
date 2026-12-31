package si.seraph.mod.network;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class ReportsFetchCompanion {
   private ReportsFetchCompanion() {
   }

   @NotNull
   public final KSerializer<ReportsFetch> serializer() {
      return ReportsFetchSerializer.INSTANCE;
   }

   public ReportsFetchCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
