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
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class SeraphHypixelDataSerializer implements GeneratedSerializer<SeraphHypixelData> {
   @NotNull
   public static final SeraphHypixelDataSerializer INSTANCE = new SeraphHypixelDataSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private SeraphHypixelDataSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull SeraphHypixelData value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      SeraphHypixelData.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final SeraphHypixelData deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      HypixelPlayer hypixelPlayer = null;
      boolean success = false;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         hypixelPlayer = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 0, HypixelPlayerSerializer.INSTANCE, hypixelPlayer);
         seenMask |= 1;
         success = compositeDecoder.decodeBooleanElement(serialDescriptorx, 1);
         seenMask |= 2;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  hypixelPlayer = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 0, HypixelPlayerSerializer.INSTANCE, hypixelPlayer);
                  seenMask |= 1;
                  break;
               case 1:
                  success = compositeDecoder.decodeBooleanElement(serialDescriptorx, 1);
                  seenMask |= 2;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new SeraphHypixelData(seenMask, hypixelPlayer, success, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      return new KSerializer[]{BuiltinSerializersKt.getNullable(HypixelPlayerSerializer.INSTANCE), BooleanSerializer.INSTANCE};
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V.R.L", INSTANCE, 2);
      pluginGeneratedSerialDescriptor.addElement("player", true);
      pluginGeneratedSerialDescriptor.addElement("success", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
