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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class UpdateMetadataSerializer implements GeneratedSerializer<UpdateMetadata> {
   @NotNull
   public static final UpdateMetadataSerializer INSTANCE = new UpdateMetadataSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private UpdateMetadataSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull UpdateMetadata value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      UpdateMetadata.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final UpdateMetadata deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      String version = null;
      String url = null;
      String changelog = null;
      boolean mandatory = false;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         version = compositeDecoder.decodeStringElement(serialDescriptorx, 0);
         seenMask |= 1;
         url = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 1, StringSerializer.INSTANCE, url);
         seenMask |= 2;
         changelog = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 2, StringSerializer.INSTANCE, changelog);
         seenMask |= 4;
         mandatory = compositeDecoder.decodeBooleanElement(serialDescriptorx, 3);
         seenMask |= 8;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  version = compositeDecoder.decodeStringElement(serialDescriptorx, 0);
                  seenMask |= 1;
                  break;
               case 1:
                  url = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 1, StringSerializer.INSTANCE, url);
                  seenMask |= 2;
                  break;
               case 2:
                  changelog = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 2, StringSerializer.INSTANCE, changelog);
                  seenMask |= 4;
                  break;
               case 3:
                  mandatory = compositeDecoder.decodeBooleanElement(serialDescriptorx, 3);
                  seenMask |= 8;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new UpdateMetadata(seenMask, version, url, changelog, mandatory, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      return new KSerializer[]{
         StringSerializer.INSTANCE,
         BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE),
         BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE),
         BooleanSerializer.INSTANCE
      };
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V.R.R", INSTANCE, 4);
      pluginGeneratedSerialDescriptor.addElement("version", true);
      pluginGeneratedSerialDescriptor.addElement("url", true);
      pluginGeneratedSerialDescriptor.addElement("changelog", true);
      pluginGeneratedSerialDescriptor.addElement("mandatory", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
