package si.seraph.mod.network;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class PlayerFetchCompanion {
   private PlayerFetchCompanion() {
   }

   @NotNull
   public final KSerializer<PlayerFetch> serializer() {
      return PlayerFetchSerializer.INSTANCE;
   }

   public PlayerFetchCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
