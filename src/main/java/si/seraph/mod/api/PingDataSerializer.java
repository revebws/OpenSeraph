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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class PingDataSerializer implements GeneratedSerializer<PingData> {
   @NotNull
   public static final PingDataSerializer INSTANCE = new PingDataSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private PingDataSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull PingData value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      PingData.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final PingData deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      int min = 0;
      int max = 0;
      int avg = 0;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         min = compositeDecoder.decodeIntElement(serialDescriptorx, 0);
         seenMask |= 1;
         max = compositeDecoder.decodeIntElement(serialDescriptorx, 1);
         seenMask |= 2;
         avg = compositeDecoder.decodeIntElement(serialDescriptorx, 2);
         seenMask |= 4;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  min = compositeDecoder.decodeIntElement(serialDescriptorx, 0);
                  seenMask |= 1;
                  break;
               case 1:
                  max = compositeDecoder.decodeIntElement(serialDescriptorx, 1);
                  seenMask |= 2;
                  break;
               case 2:
                  avg = compositeDecoder.decodeIntElement(serialDescriptorx, 2);
                  seenMask |= 4;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new PingData(seenMask, min, max, avg, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      return new KSerializer[]{IntSerializer.INSTANCE, IntSerializer.INSTANCE, IntSerializer.INSTANCE};
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor(
         "si.seraph.mod.api.SeraphPingData.Data.PingData", INSTANCE, 3
      );
      pluginGeneratedSerialDescriptor.addElement("min", false);
      pluginGeneratedSerialDescriptor.addElement("max", false);
      pluginGeneratedSerialDescriptor.addElement("avg", false);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
