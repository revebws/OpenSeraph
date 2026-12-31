package si.seraph.mod.util;

import java.util.UUID;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.PrimitiveKind.STRING;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

public final class UuidSerializer implements KSerializer<UUID> {
   @NotNull
   private final SerialDescriptor serialDescriptor = SerialDescriptorsKt.PrimitiveSerialDescriptor("si.seraph.serializers.UUIDAsDashedString", STRING.INSTANCE);

   @NotNull
   @Override
   public SerialDescriptor getDescriptor() {
      return this.serialDescriptor;
   }

   public void serialize(@NotNull Encoder encoder, @NotNull UUID value) {
      encoder.encodeString(value.toString());
   }

   @NotNull
   public UUID deserialize(@NotNull Decoder decoder) {
      return UUID.fromString(decoder.decodeString());
   }
}
