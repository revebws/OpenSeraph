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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class CustomTagSchemaSerializer implements GeneratedSerializer<CustomTagSchema> {
   @NotNull
   public static final CustomTagSchemaSerializer INSTANCE = new CustomTagSchemaSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private CustomTagSchemaSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull CustomTagSchema value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      CustomTagSchema.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final CustomTagSchema deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      String icon = null;
      String decodedIcon = null;
      String tooltip = null;
      int color = 0;
      Boolean alert = null;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         icon = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 0, StringSerializer.INSTANCE, icon);
         seenMask |= 1;
         decodedIcon = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 1, StringSerializer.INSTANCE, decodedIcon);
         seenMask |= 2;
         tooltip = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 2, StringSerializer.INSTANCE, tooltip);
         seenMask |= 4;
         color = compositeDecoder.decodeIntElement(serialDescriptorx, 3);
         seenMask |= 8;
         alert = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 4, BooleanSerializer.INSTANCE, alert);
         seenMask |= 16;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  icon = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 0, StringSerializer.INSTANCE, icon);
                  seenMask |= 1;
                  break;
               case 1:
                  decodedIcon = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 1, StringSerializer.INSTANCE, decodedIcon);
                  seenMask |= 2;
                  break;
               case 2:
                  tooltip = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 2, StringSerializer.INSTANCE, tooltip);
                  seenMask |= 4;
                  break;
               case 3:
                  color = compositeDecoder.decodeIntElement(serialDescriptorx, 3);
                  seenMask |= 8;
                  break;
               case 4:
                  alert = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 4, BooleanSerializer.INSTANCE, alert);
                  seenMask |= 16;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new CustomTagSchema(seenMask, icon, decodedIcon, tooltip, color, alert, null);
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
         BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE),
         BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE),
         BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE),
         IntSerializer.INSTANCE,
         BuiltinSerializersKt.getNullable(BooleanSerializer.INSTANCE)
      };
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.I.d", INSTANCE, 5);
      pluginGeneratedSerialDescriptor.addElement("icon", true);
      pluginGeneratedSerialDescriptor.addElement("text", true);
      pluginGeneratedSerialDescriptor.addElement("tooltip", true);
      pluginGeneratedSerialDescriptor.addElement("color", true);
      pluginGeneratedSerialDescriptor.addElement("alert", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
