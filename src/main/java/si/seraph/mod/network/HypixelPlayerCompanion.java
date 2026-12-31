package si.seraph.mod.network;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class HypixelPlayerCompanion {
   private HypixelPlayerCompanion() {
   }

   @NotNull
   public final KSerializer<HypixelPlayer> serializer() {
      return HypixelPlayerSerializer.INSTANCE;
   }

   public HypixelPlayerCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
