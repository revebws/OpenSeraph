package si.seraph.mod.network;

import java.util.UUID;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlinx.serialization.DeserializationStrategy;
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
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class UpdateSubscribeSerializer implements GeneratedSerializer<UpdateSubscribe> {
   @NotNull
   public static final UpdateSubscribeSerializer INSTANCE = new UpdateSubscribeSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private UpdateSubscribeSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull UpdateSubscribe value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      UpdateSubscribe.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final UpdateSubscribe deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      UUID uUID = null;
      String clientVersion = null;
      String clientChannel = null;
      int version = 0;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      Lazy[] childSerializerCache = UpdateSubscribe.getChildSerializerCache();
      if (compositeDecoder.decodeSequentially()) {
         uUID = compositeDecoder.decodeSerializableElement(serialDescriptorx, 0, (DeserializationStrategy<? extends UUID>)childSerializerCache[0].getValue(), uUID);
         seenMask |= 1;
         clientVersion = compositeDecoder.decodeStringElement(serialDescriptorx, 1);
         seenMask |= 2;
         clientChannel = compositeDecoder.decodeStringElement(serialDescriptorx, 2);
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
                  uUID = compositeDecoder.decodeSerializableElement(serialDescriptorx, 0, (DeserializationStrategy<? extends UUID>)childSerializerCache[0].getValue(), uUID);
                  seenMask |= 1;
                  break;
               case 1:
                  clientVersion = compositeDecoder.decodeStringElement(serialDescriptorx, 1);
                  seenMask |= 2;
                  break;
               case 2:
                  clientChannel = compositeDecoder.decodeStringElement(serialDescriptorx, 2);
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
      return new UpdateSubscribe(seenMask, uUID, clientVersion, clientChannel, version, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      Lazy[] childSerializerCache = UpdateSubscribe.getChildSerializerCache();
      return new KSerializer[]{(KSerializer)childSerializerCache[0].getValue(), StringSerializer.INSTANCE, StringSerializer.INSTANCE, IntSerializer.INSTANCE};
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("SUBSCRIBE_UPDATES", INSTANCE, 4);
      pluginGeneratedSerialDescriptor.addElement("id", true);
      pluginGeneratedSerialDescriptor.addElement("client_version", true);
      pluginGeneratedSerialDescriptor.addElement("client_channel", true);
      pluginGeneratedSerialDescriptor.addElement("version", true);
      pluginGeneratedSerialDescriptor.pushClassAnnotation(new JsonClassDiscriminatorImpl("action"));
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
