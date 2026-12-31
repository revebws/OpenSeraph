package si.seraph.mod.api;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.uuid.Uuid;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.internal.UuidSerializer;
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class MojangResponseSerializer implements GeneratedSerializer<MojangResponse> {
   @NotNull
   public static final MojangResponseSerializer INSTANCE = new MojangResponseSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private MojangResponseSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull MojangResponse value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      MojangResponse.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final MojangResponse deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      String name = null;
      Uuid uuid = null;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         name = compositeDecoder.decodeStringElement(serialDescriptorx, 0);
         seenMask |= 1;
         uuid = compositeDecoder.decodeSerializableElement(serialDescriptorx, 1, UuidSerializer.INSTANCE, uuid);
         seenMask |= 2;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  name = compositeDecoder.decodeStringElement(serialDescriptorx, 0);
                  seenMask |= 1;
                  break;
               case 1:
                  uuid = compositeDecoder.decodeSerializableElement(serialDescriptorx, 1, UuidSerializer.INSTANCE, uuid);
                  seenMask |= 2;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new MojangResponse(seenMask, name, uuid, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      return new KSerializer[]{StringSerializer.INSTANCE, UuidSerializer.INSTANCE};
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.I.eO", INSTANCE, 2);
      pluginGeneratedSerialDescriptor.addElement("name", false);
      pluginGeneratedSerialDescriptor.addElement("id", false);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
