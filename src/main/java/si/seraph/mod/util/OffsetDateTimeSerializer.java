package si.seraph.mod.util;

import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.PrimitiveKind.STRING;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

public final class OffsetDateTimeSerializer implements KSerializer<OffsetDateTime> {
   @NotNull
   private final SerialDescriptor serialDescriptor = SerialDescriptorsKt.PrimitiveSerialDescriptor("OffsetDateTime", STRING.INSTANCE);

   @NotNull
   @Override
   public SerialDescriptor getDescriptor() {
      return this.serialDescriptor;
   }

   @NotNull
   public OffsetDateTime deserialize(@NotNull Decoder decoder) {
      return OffsetDateTime.parse(decoder.decodeString());
   }

   public void serialize(@NotNull Encoder encoder, @NotNull OffsetDateTime value) {
      encoder.encodeString(value.format(DateTimeFormatter.ISO_OFFSET_DATE_TIME));
   }
}
