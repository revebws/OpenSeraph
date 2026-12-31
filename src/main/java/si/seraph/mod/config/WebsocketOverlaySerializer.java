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
public final class WebsocketOverlaySerializer implements GeneratedSerializer<WebsocketOverlay> {
   @NotNull
   public static final WebsocketOverlaySerializer INSTANCE = new WebsocketOverlaySerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private WebsocketOverlaySerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull WebsocketOverlay value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebsocketOverlay.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebsocketOverlay deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      WebsocketOverlayGeneral websocketOverlayGeneral = null;
      WebsocketModeSpecifics websocketModeSpecifics = null;
      WebsocketModeColumns websocketModeColumns = null;
      WebsocketTabList websocketTabList = null;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         websocketOverlayGeneral = compositeDecoder.decodeSerializableElement(serialDescriptorx, 0, OverlayConfigGrouping.INSTANCE, websocketOverlayGeneral);
         seenMask |= 1;
         websocketModeSpecifics = compositeDecoder.decodeSerializableElement(
            serialDescriptorx, 1, WebsocketModeSpecificsSerializer.INSTANCE, websocketModeSpecifics
         );
         seenMask |= 2;
         websocketModeColumns = compositeDecoder.decodeSerializableElement(serialDescriptorx, 2, WebsocketModeColumnsSerializer.INSTANCE, websocketModeColumns);
         seenMask |= 4;
         websocketTabList = compositeDecoder.decodeSerializableElement(serialDescriptorx, 3, HudConfigGrouping.INSTANCE, websocketTabList);
         seenMask |= 8;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  websocketOverlayGeneral = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 0, OverlayConfigGrouping.INSTANCE, websocketOverlayGeneral
                  );
                  seenMask |= 1;
                  break;
               case 1:
                  websocketModeSpecifics = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 1, WebsocketModeSpecificsSerializer.INSTANCE, websocketModeSpecifics
                  );
                  seenMask |= 2;
                  break;
               case 2:
                  websocketModeColumns = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 2, WebsocketModeColumnsSerializer.INSTANCE, websocketModeColumns
                  );
                  seenMask |= 4;
                  break;
               case 3:
                  websocketTabList = compositeDecoder.decodeSerializableElement(serialDescriptorx, 3, HudConfigGrouping.INSTANCE, websocketTabList);
                  seenMask |= 8;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebsocketOverlay(seenMask, websocketOverlayGeneral, websocketModeSpecifics, websocketModeColumns, websocketTabList, null);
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
         OverlayConfigGrouping.INSTANCE, WebsocketModeSpecificsSerializer.INSTANCE, WebsocketModeColumnsSerializer.INSTANCE, HudConfigGrouping.INSTANCE
      };
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V.M", INSTANCE, 4);
      pluginGeneratedSerialDescriptor.addElement("general", true);
      pluginGeneratedSerialDescriptor.addElement("modes", true);
      pluginGeneratedSerialDescriptor.addElement("columns", true);
      pluginGeneratedSerialDescriptor.addElement("tablist", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
