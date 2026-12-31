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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class WebsocketOverlayAppearanceSerializer implements GeneratedSerializer<WebsocketOverlayAppearance> {
   @NotNull
   public static final WebsocketOverlayAppearanceSerializer INSTANCE = new WebsocketOverlayAppearanceSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private WebsocketOverlayAppearanceSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull WebsocketOverlayAppearance value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebsocketOverlayAppearance.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebsocketOverlayAppearance deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      float bgOpacity = 0.0F;
      boolean showInLobbies = false;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         bgOpacity = compositeDecoder.decodeFloatElement(serialDescriptorx, 0);
         seenMask |= 1;
         showInLobbies = compositeDecoder.decodeBooleanElement(serialDescriptorx, 1);
         seenMask |= 2;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  bgOpacity = compositeDecoder.decodeFloatElement(serialDescriptorx, 0);
                  seenMask |= 1;
                  break;
               case 1:
                  showInLobbies = compositeDecoder.decodeBooleanElement(serialDescriptorx, 1);
                  seenMask |= 2;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebsocketOverlayAppearance(seenMask, bgOpacity, showInLobbies, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      return new KSerializer[]{FloatSerializer.INSTANCE, BooleanSerializer.INSTANCE};
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V.Z", INSTANCE, 2);
      pluginGeneratedSerialDescriptor.addElement("background_opacity", true);
      pluginGeneratedSerialDescriptor.addElement("show_in_lobbies", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
