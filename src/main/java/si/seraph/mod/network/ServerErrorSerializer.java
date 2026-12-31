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
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class ServerErrorSerializer implements GeneratedSerializer<ServerError> {
   @NotNull
   public static final ServerErrorSerializer INSTANCE = new ServerErrorSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private ServerErrorSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull ServerError value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      ServerError.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final ServerError deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      String error = null;
      String action = null;
      int version = 0;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         error = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 0, StringSerializer.INSTANCE, error);
         seenMask |= 1;
         action = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 1, StringSerializer.INSTANCE, action);
         seenMask |= 2;
         version = compositeDecoder.decodeIntElement(serialDescriptorx, 2);
         seenMask |= 4;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  error = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 0, StringSerializer.INSTANCE, error);
                  seenMask |= 1;
                  break;
               case 1:
                  action = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 1, StringSerializer.INSTANCE, action);
                  seenMask |= 2;
                  break;
               case 2:
                  version = compositeDecoder.decodeIntElement(serialDescriptorx, 2);
                  seenMask |= 4;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new ServerError(seenMask, error, action, version, null);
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
         BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), IntSerializer.INSTANCE
      };
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("ERROR", INSTANCE, 3);
      pluginGeneratedSerialDescriptor.addElement("error", true);
      pluginGeneratedSerialDescriptor.addElement("action", true);
      pluginGeneratedSerialDescriptor.addElement("version", true);
      pluginGeneratedSerialDescriptor.pushClassAnnotation(new JsonClassDiscriminatorImpl("type"));
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
