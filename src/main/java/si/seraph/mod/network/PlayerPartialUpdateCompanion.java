package si.seraph.mod.network;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class PlayerPartialUpdateCompanion {
   private PlayerPartialUpdateCompanion() {
   }

   @NotNull
   public final KSerializer<PlayerPartialUpdate> serializer() {
      return PlayerPartialUpdateSerializer.INSTANCE;
   }

   public PlayerPartialUpdateCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
