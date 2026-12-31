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
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class WebsocketMiscSerializer implements GeneratedSerializer<WebsocketMisc> {
   @NotNull
   public static final WebsocketMiscSerializer INSTANCE = new WebsocketMiscSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private WebsocketMiscSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull WebsocketMisc value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebsocketMisc.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebsocketMisc deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      WebsocketColors websocketColors = null;
      WebsocketMiscGeneral websocketMiscGeneral = null;
      WebsocketWalter7Addons websocketWalter7Addons = null;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         websocketColors = compositeDecoder.decodeSerializableElement(serialDescriptorx, 0, WebsocketColorsSerializer.INSTANCE, websocketColors);
         seenMask |= 1;
         websocketMiscGeneral = compositeDecoder.decodeSerializableElement(serialDescriptorx, 1, GeneralConfigGrouping.INSTANCE, websocketMiscGeneral);
         seenMask |= 2;
         websocketWalter7Addons = compositeDecoder.decodeSerializableElement(
            serialDescriptorx, 2, WebsocketWalter7AddonsSerializer.INSTANCE, websocketWalter7Addons
         );
         seenMask |= 4;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  websocketColors = compositeDecoder.decodeSerializableElement(serialDescriptorx, 0, WebsocketColorsSerializer.INSTANCE, websocketColors);
                  seenMask |= 1;
                  break;
               case 1:
                  websocketMiscGeneral = compositeDecoder.decodeSerializableElement(serialDescriptorx, 1, GeneralConfigGrouping.INSTANCE, websocketMiscGeneral);
                  seenMask |= 2;
                  break;
               case 2:
                  websocketWalter7Addons = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 2, WebsocketWalter7AddonsSerializer.INSTANCE, websocketWalter7Addons
                  );
                  seenMask |= 4;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebsocketMisc(seenMask, websocketColors, websocketMiscGeneral, websocketWalter7Addons, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      return new KSerializer[]{WebsocketColorsSerializer.INSTANCE, GeneralConfigGrouping.INSTANCE, WebsocketWalter7AddonsSerializer.INSTANCE};
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V._4", INSTANCE, 3);
      pluginGeneratedSerialDescriptor.addElement("colors", true);
      pluginGeneratedSerialDescriptor.addElement("general", true);
      pluginGeneratedSerialDescriptor.addElement("walter7addons", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
