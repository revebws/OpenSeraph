package si.seraph.mod.network;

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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class UpdateAvailableSerializer implements GeneratedSerializer<UpdateAvailable> {
   @NotNull
   public static final UpdateAvailableSerializer INSTANCE = new UpdateAvailableSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private UpdateAvailableSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull UpdateAvailable value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      UpdateAvailable.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final UpdateAvailable deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      UpdateMetadata updateMetadata = null;
      int version = 0;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         updateMetadata = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 0, UpdateMetadataSerializer.INSTANCE, updateMetadata);
         seenMask |= 1;
         version = compositeDecoder.decodeIntElement(serialDescriptorx, 1);
         seenMask |= 2;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  updateMetadata = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 0, UpdateMetadataSerializer.INSTANCE, updateMetadata);
                  seenMask |= 1;
                  break;
               case 1:
                  version = compositeDecoder.decodeIntElement(serialDescriptorx, 1);
                  seenMask |= 2;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new UpdateAvailable(seenMask, updateMetadata, version, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      return new KSerializer[]{BuiltinSerializersKt.getNullable(UpdateMetadataSerializer.INSTANCE), IntSerializer.INSTANCE};
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("UPDATE_AVAILABLE", INSTANCE, 2);
      pluginGeneratedSerialDescriptor.addElement("update", true);
      pluginGeneratedSerialDescriptor.addElement("version", true);
      pluginGeneratedSerialDescriptor.pushClassAnnotation(new JsonClassDiscriminatorImpl("type"));
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
