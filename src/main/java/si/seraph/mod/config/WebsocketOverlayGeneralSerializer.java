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
public final class WebsocketOverlayGeneralSerializer implements GeneratedSerializer<WebsocketOverlayGeneral> {
   @NotNull
   public static final WebsocketOverlayGeneralSerializer INSTANCE = new WebsocketOverlayGeneralSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private WebsocketOverlayGeneralSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull WebsocketOverlayGeneral value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebsocketOverlayGeneral.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebsocketOverlayGeneral deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      WebsocketOverlayHighlighting websocketOverlayHighlighting = null;
      WebsocketOverlayTimers websocketOverlayTimers = null;
      WebsocketOverlayPlacement websocketOverlayPlacement = null;
      WebsocketOverlayAppearance websocketOverlayAppearance = null;
      WebsocketOverlayData websocketOverlayData = null;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         websocketOverlayHighlighting = compositeDecoder.decodeSerializableElement(
            serialDescriptorx, 0, WebsocketOverlayHighlightingSerializer.INSTANCE, websocketOverlayHighlighting
         );
         seenMask |= 1;
         websocketOverlayTimers = compositeDecoder.decodeSerializableElement(
            serialDescriptorx, 1, WebsocketOverlayTimersSerializer.INSTANCE, websocketOverlayTimers
         );
         seenMask |= 2;
         websocketOverlayPlacement = compositeDecoder.decodeSerializableElement(
            serialDescriptorx, 2, WebsocketOverlayPlacementSerializer.INSTANCE, websocketOverlayPlacement
         );
         seenMask |= 4;
         websocketOverlayAppearance = compositeDecoder.decodeSerializableElement(
            serialDescriptorx, 3, WebsocketOverlayAppearanceSerializer.INSTANCE, websocketOverlayAppearance
         );
         seenMask |= 8;
         websocketOverlayData = compositeDecoder.decodeSerializableElement(serialDescriptorx, 4, WebsocketOverlayDataSerializer.INSTANCE, websocketOverlayData);
         seenMask |= 16;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  websocketOverlayHighlighting = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 0, WebsocketOverlayHighlightingSerializer.INSTANCE, websocketOverlayHighlighting
                  );
                  seenMask |= 1;
                  break;
               case 1:
                  websocketOverlayTimers = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 1, WebsocketOverlayTimersSerializer.INSTANCE, websocketOverlayTimers
                  );
                  seenMask |= 2;
                  break;
               case 2:
                  websocketOverlayPlacement = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 2, WebsocketOverlayPlacementSerializer.INSTANCE, websocketOverlayPlacement
                  );
                  seenMask |= 4;
                  break;
               case 3:
                  websocketOverlayAppearance = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 3, WebsocketOverlayAppearanceSerializer.INSTANCE, websocketOverlayAppearance
                  );
                  seenMask |= 8;
                  break;
               case 4:
                  websocketOverlayData = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 4, WebsocketOverlayDataSerializer.INSTANCE, websocketOverlayData
                  );
                  seenMask |= 16;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebsocketOverlayGeneral(
         seenMask, websocketOverlayHighlighting, websocketOverlayTimers, websocketOverlayPlacement, websocketOverlayAppearance, websocketOverlayData, null
      );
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
         WebsocketOverlayHighlightingSerializer.INSTANCE,
         WebsocketOverlayTimersSerializer.INSTANCE,
         WebsocketOverlayPlacementSerializer.INSTANCE,
         WebsocketOverlayAppearanceSerializer.INSTANCE,
         WebsocketOverlayDataSerializer.INSTANCE
      };
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V.cw", INSTANCE, 5);
      pluginGeneratedSerialDescriptor.addElement("highlighting", true);
      pluginGeneratedSerialDescriptor.addElement("timers", true);
      pluginGeneratedSerialDescriptor.addElement("placement", true);
      pluginGeneratedSerialDescriptor.addElement("appearance", true);
      pluginGeneratedSerialDescriptor.addElement("data", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
