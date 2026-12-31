package si.seraph.mod.util;

import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.PrimitiveKind.STRING;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

public final class EpochMillisSerializer implements KSerializer<Long> {
   @NotNull
   private final SerialDescriptor serialDescriptor = SerialDescriptorsKt.PrimitiveSerialDescriptor(
      "si.seraph.serializers.EpochMillisAsOffsetTimeStamp", STRING.INSTANCE
   );

   @NotNull
   @Override
   public SerialDescriptor getDescriptor() {
      return this.serialDescriptor;
   }

   @Override
   public void serialize(@NotNull Encoder encoder, Long epochMillis) {
      encoder.encodeString(Instant.ofEpochMilli(epochMillis).atOffset(ZoneOffset.UTC).toString());
   }

   @NotNull
   public Long deserialize(@NotNull Decoder decoder) {
      return OffsetDateTime.parse(decoder.decodeString()).toInstant().toEpochMilli();
   }
}
