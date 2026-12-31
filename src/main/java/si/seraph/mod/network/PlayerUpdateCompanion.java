package si.seraph.mod.network;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class PlayerUpdateCompanion {
   private PlayerUpdateCompanion() {
   }

   @NotNull
   public final KSerializer<PlayerUpdate> serializer() {
      return PlayerUpdateSerializer.INSTANCE;
   }

   public PlayerUpdateCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
