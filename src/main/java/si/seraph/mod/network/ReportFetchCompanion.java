package si.seraph.mod.network;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class ReportFetchCompanion {
   private ReportFetchCompanion() {
   }

   @NotNull
   public final KSerializer<ReportFetch> serializer() {
      return ReportFetchSerializer.INSTANCE;
   }

   public ReportFetchCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
