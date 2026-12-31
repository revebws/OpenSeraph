package si.seraph.mod.util;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class TexturesPayloadCompanion {
   private TexturesPayloadCompanion() {
   }

   @NotNull
   public final KSerializer<TexturesPayload> serializer() {
      return TexturesPayloadSerializer.INSTANCE;
   }

   public TexturesPayloadCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
