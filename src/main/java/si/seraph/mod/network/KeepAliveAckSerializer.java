package si.seraph.mod.network;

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
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class KeepAliveAckSerializer implements GeneratedSerializer<KeepAliveAck> {
   @NotNull
   public static final KeepAliveAckSerializer INSTANCE = new KeepAliveAckSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private KeepAliveAckSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull KeepAliveAck value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      KeepAliveAck.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final KeepAliveAck deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      long time = 0L;
      int oldestVersion = 0;
      int newestVersion = 0;
      int version = 0;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         time = compositeDecoder.decodeLongElement(serialDescriptorx, 0);
         seenMask |= 1;
         oldestVersion = compositeDecoder.decodeIntElement(serialDescriptorx, 1);
         seenMask |= 2;
         newestVersion = compositeDecoder.decodeIntElement(serialDescriptorx, 2);
         seenMask |= 4;
         version = compositeDecoder.decodeIntElement(serialDescriptorx, 3);
         seenMask |= 8;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  time = compositeDecoder.decodeLongElement(serialDescriptorx, 0);
                  seenMask |= 1;
                  break;
               case 1:
                  oldestVersion = compositeDecoder.decodeIntElement(serialDescriptorx, 1);
                  seenMask |= 2;
                  break;
               case 2:
                  newestVersion = compositeDecoder.decodeIntElement(serialDescriptorx, 2);
                  seenMask |= 4;
                  break;
               case 3:
                  version = compositeDecoder.decodeIntElement(serialDescriptorx, 3);
                  seenMask |= 8;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new KeepAliveAck(seenMask, time, oldestVersion, newestVersion, version, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      return new KSerializer[]{LongSerializer.INSTANCE, IntSerializer.INSTANCE, IntSerializer.INSTANCE, IntSerializer.INSTANCE};
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("PONG", INSTANCE, 4);
      pluginGeneratedSerialDescriptor.addElement("time", true);
      pluginGeneratedSerialDescriptor.addElement("oldest_version", true);
      pluginGeneratedSerialDescriptor.addElement("newest_version", true);
      pluginGeneratedSerialDescriptor.addElement("version", true);
      pluginGeneratedSerialDescriptor.pushClassAnnotation(new JsonClassDiscriminatorImpl("type"));
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
