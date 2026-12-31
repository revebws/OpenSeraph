package si.seraph.mod.network;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class PlayersFetchCompanion {
   private PlayersFetchCompanion() {
   }

   @NotNull
   public final KSerializer<PlayersFetch> serializer() {
      return PlayersFetchSerializer.INSTANCE;
   }

   public PlayersFetchCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
