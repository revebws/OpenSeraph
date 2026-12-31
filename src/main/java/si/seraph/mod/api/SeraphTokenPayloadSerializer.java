package si.seraph.mod.api;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class SeraphTokenPayloadSerializer implements GeneratedSerializer<SeraphTokenPayload> {
   @NotNull
   public static final SeraphTokenPayloadSerializer INSTANCE = new SeraphTokenPayloadSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private SeraphTokenPayloadSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull SeraphTokenPayload value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      SeraphTokenPayload.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final SeraphTokenPayload deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      String seraphApiKey = null;
      String ownerId = null;
      String grants = null;
      long exp = 0L;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         seraphApiKey = compositeDecoder.decodeStringElement(serialDescriptorx, 0);
         seenMask |= 1;
         ownerId = compositeDecoder.decodeStringElement(serialDescriptorx, 1);
         seenMask |= 2;
         grants = compositeDecoder.decodeStringElement(serialDescriptorx, 2);
         seenMask |= 4;
         exp = compositeDecoder.decodeLongElement(serialDescriptorx, 3);
         seenMask |= 8;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  seraphApiKey = compositeDecoder.decodeStringElement(serialDescriptorx, 0);
                  seenMask |= 1;
                  break;
               case 1:
                  ownerId = compositeDecoder.decodeStringElement(serialDescriptorx, 1);
                  seenMask |= 2;
                  break;
               case 2:
                  grants = compositeDecoder.decodeStringElement(serialDescriptorx, 2);
                  seenMask |= 4;
                  break;
               case 3:
                  exp = compositeDecoder.decodeLongElement(serialDescriptorx, 3);
                  seenMask |= 8;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new SeraphTokenPayload(seenMask, seraphApiKey, ownerId, grants, exp, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      return new KSerializer[]{StringSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE, LongSerializer.INSTANCE};
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.I.e", INSTANCE, 4);
      pluginGeneratedSerialDescriptor.addElement("seraph_api_key", false);
      pluginGeneratedSerialDescriptor.addElement("owner_id", false);
      pluginGeneratedSerialDescriptor.addElement("grants", false);
      pluginGeneratedSerialDescriptor.addElement("exp", false);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
