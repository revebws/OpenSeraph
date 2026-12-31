package si.seraph.mod.api;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class GuildResponseEnvelopeSerializer implements GeneratedSerializer<GuildResponseEnvelope> {
   @NotNull
   public static final GuildResponseEnvelopeSerializer INSTANCE = new GuildResponseEnvelopeSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private GuildResponseEnvelopeSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull GuildResponseEnvelope value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      GuildResponseEnvelope.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final GuildResponseEnvelope deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      byte seenMask = 0;
      GuildResponse guildResponse = null;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         guildResponse = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 0, GuildResponseSerializer.INSTANCE, guildResponse);
         seenMask |= 1;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  guildResponse = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 0, GuildResponseSerializer.INSTANCE, guildResponse);
                  seenMask |= 1;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new GuildResponseEnvelope(seenMask, guildResponse, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      return new KSerializer[]{BuiltinSerializersKt.getNullable(GuildResponseSerializer.INSTANCE)};
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.I.e_", INSTANCE, 1);
      pluginGeneratedSerialDescriptor.addElement("guild", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
