package si.seraph.mod.config;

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
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class WebsocketColorsSerializer implements GeneratedSerializer<WebsocketColors> {
   @NotNull
   public static final WebsocketColorsSerializer INSTANCE = new WebsocketColorsSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private WebsocketColorsSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull WebsocketColors value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebsocketColors.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebsocketColors deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      String primary = null;
      String accent = null;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         primary = compositeDecoder.decodeStringElement(serialDescriptorx, 0);
         seenMask |= 1;
         accent = compositeDecoder.decodeStringElement(serialDescriptorx, 1);
         seenMask |= 2;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  primary = compositeDecoder.decodeStringElement(serialDescriptorx, 0);
                  seenMask |= 1;
                  break;
               case 1:
                  accent = compositeDecoder.decodeStringElement(serialDescriptorx, 1);
                  seenMask |= 2;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebsocketColors(seenMask, primary, accent, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      return new KSerializer[]{StringSerializer.INSTANCE, StringSerializer.INSTANCE};
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V.i", INSTANCE, 2);
      pluginGeneratedSerialDescriptor.addElement("primary", true);
      pluginGeneratedSerialDescriptor.addElement("accent", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
