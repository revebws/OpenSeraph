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
public final class WebsocketModeSpecificsSerializer implements GeneratedSerializer<WebsocketModeSpecifics> {
   @NotNull
   public static final WebsocketModeSpecificsSerializer INSTANCE = new WebsocketModeSpecificsSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private WebsocketModeSpecificsSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull WebsocketModeSpecifics value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebsocketModeSpecifics.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebsocketModeSpecifics deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      WebsocketModeSpecificOverlay websocketModeSpecificOverlay = null;
      WebsocketModeSpecificOverlay websocketModeSpecificOverlay1 = null;
      WebsocketModeSpecificOverlay websocketModeSpecificOverlay2 = null;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         websocketModeSpecificOverlay = compositeDecoder.decodeSerializableElement(
            serialDescriptorx, 0, WebsocketModeSpecificOverlaySerializer.INSTANCE, websocketModeSpecificOverlay
         );
         seenMask |= 1;
         websocketModeSpecificOverlay1 = compositeDecoder.decodeSerializableElement(
            serialDescriptorx, 1, WebsocketModeSpecificOverlaySerializer.INSTANCE, websocketModeSpecificOverlay1
         );
         seenMask |= 2;
         websocketModeSpecificOverlay2 = compositeDecoder.decodeSerializableElement(
            serialDescriptorx, 2, WebsocketModeSpecificOverlaySerializer.INSTANCE, websocketModeSpecificOverlay2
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
                  websocketModeSpecificOverlay = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 0, WebsocketModeSpecificOverlaySerializer.INSTANCE, websocketModeSpecificOverlay
                  );
                  seenMask |= 1;
                  break;
               case 1:
                  websocketModeSpecificOverlay1 = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 1, WebsocketModeSpecificOverlaySerializer.INSTANCE, websocketModeSpecificOverlay1
                  );
                  seenMask |= 2;
                  break;
               case 2:
                  websocketModeSpecificOverlay2 = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 2, WebsocketModeSpecificOverlaySerializer.INSTANCE, websocketModeSpecificOverlay2
                  );
                  seenMask |= 4;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebsocketModeSpecifics(seenMask, websocketModeSpecificOverlay, websocketModeSpecificOverlay1, websocketModeSpecificOverlay2, null);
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
         WebsocketModeSpecificOverlaySerializer.INSTANCE, WebsocketModeSpecificOverlaySerializer.INSTANCE, WebsocketModeSpecificOverlaySerializer.INSTANCE
      };
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V.q", INSTANCE, 3);
      pluginGeneratedSerialDescriptor.addElement("bw", true);
      pluginGeneratedSerialDescriptor.addElement("sw", true);
      pluginGeneratedSerialDescriptor.addElement("duels", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
