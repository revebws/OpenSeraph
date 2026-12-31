package si.seraph.mod.command;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class NicknamedPlayerCompanion {
   private NicknamedPlayerCompanion() {
   }

   @NotNull
   public final KSerializer<NicknamedPlayer> serializer() {
      return NicknamedPlayerSerializer.INSTANCE;
   }

   public NicknamedPlayerCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
