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
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class WebsocketTabListHeaderSerializer implements GeneratedSerializer<WebsocketTabListHeader> {
   @NotNull
   public static final WebsocketTabListHeaderSerializer INSTANCE = new WebsocketTabListHeaderSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private WebsocketTabListHeaderSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull WebsocketTabListHeader value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebsocketTabListHeader.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebsocketTabListHeader deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      boolean showServerHeader = false;
      boolean showServerFooter = false;
      String customHeader = null;
      String customFooter = null;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         showServerHeader = compositeDecoder.decodeBooleanElement(serialDescriptorx, 0);
         seenMask |= 1;
         showServerFooter = compositeDecoder.decodeBooleanElement(serialDescriptorx, 1);
         seenMask |= 2;
         customHeader = compositeDecoder.decodeStringElement(serialDescriptorx, 2);
         seenMask |= 4;
         customFooter = compositeDecoder.decodeStringElement(serialDescriptorx, 3);
         seenMask |= 8;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  showServerHeader = compositeDecoder.decodeBooleanElement(serialDescriptorx, 0);
                  seenMask |= 1;
                  break;
               case 1:
                  showServerFooter = compositeDecoder.decodeBooleanElement(serialDescriptorx, 1);
                  seenMask |= 2;
                  break;
               case 2:
                  customHeader = compositeDecoder.decodeStringElement(serialDescriptorx, 2);
                  seenMask |= 4;
                  break;
               case 3:
                  customFooter = compositeDecoder.decodeStringElement(serialDescriptorx, 3);
                  seenMask |= 8;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebsocketTabListHeader(seenMask, showServerHeader, showServerFooter, customHeader, customFooter, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      return new KSerializer[]{BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE};
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V.cL", INSTANCE, 4);
      pluginGeneratedSerialDescriptor.addElement("show_server_header", true);
      pluginGeneratedSerialDescriptor.addElement("show_server_footer", true);
      pluginGeneratedSerialDescriptor.addElement("custom_header", true);
      pluginGeneratedSerialDescriptor.addElement("custom_footer", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
