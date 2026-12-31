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
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class WebsocketOverlayPlacementSerializer implements GeneratedSerializer<WebsocketOverlayPlacement> {
   @NotNull
   public static final WebsocketOverlayPlacementSerializer INSTANCE = new WebsocketOverlayPlacementSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private WebsocketOverlayPlacementSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull WebsocketOverlayPlacement value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebsocketOverlayPlacement.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebsocketOverlayPlacement deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      String anchor = null;
      int offsetX = 0;
      int offsetY = 0;
      float scale = 0.0F;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         anchor = compositeDecoder.decodeStringElement(serialDescriptorx, 0);
         seenMask |= 1;
         offsetX = compositeDecoder.decodeIntElement(serialDescriptorx, 1);
         seenMask |= 2;
         offsetY = compositeDecoder.decodeIntElement(serialDescriptorx, 2);
         seenMask |= 4;
         scale = compositeDecoder.decodeFloatElement(serialDescriptorx, 3);
         seenMask |= 8;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  anchor = compositeDecoder.decodeStringElement(serialDescriptorx, 0);
                  seenMask |= 1;
                  break;
               case 1:
                  offsetX = compositeDecoder.decodeIntElement(serialDescriptorx, 1);
                  seenMask |= 2;
                  break;
               case 2:
                  offsetY = compositeDecoder.decodeIntElement(serialDescriptorx, 2);
                  seenMask |= 4;
                  break;
               case 3:
                  scale = compositeDecoder.decodeFloatElement(serialDescriptorx, 3);
                  seenMask |= 8;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebsocketOverlayPlacement(seenMask, anchor, offsetX, offsetY, scale, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      return new KSerializer[]{StringSerializer.INSTANCE, IntSerializer.INSTANCE, IntSerializer.INSTANCE, FloatSerializer.INSTANCE};
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V.d", INSTANCE, 4);
      pluginGeneratedSerialDescriptor.addElement("anchor", true);
      pluginGeneratedSerialDescriptor.addElement("offset_x", true);
      pluginGeneratedSerialDescriptor.addElement("offset_y", true);
      pluginGeneratedSerialDescriptor.addElement("scale", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
