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
public final class WebsocketTagsSerializer implements GeneratedSerializer<WebsocketTags> {
   @NotNull
   public static final WebsocketTagsSerializer INSTANCE = new WebsocketTagsSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private WebsocketTagsSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull WebsocketTags value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebsocketTags.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebsocketTags deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      WebsocketTagDisplay websocketTagDisplay = null;
      WebsocketBlacklistAlerts websocketBlacklistAlerts = null;
      WebsocketNicknameAlerts websocketNicknameAlerts = null;
      WebsocketPartyChatAlerts websocketPartyChatAlerts = null;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         websocketTagDisplay = compositeDecoder.decodeSerializableElement(serialDescriptorx, 0, WebsocketTagDisplaySerializer.INSTANCE, websocketTagDisplay);
         seenMask |= 1;
         websocketBlacklistAlerts = compositeDecoder.decodeSerializableElement(
            serialDescriptorx, 1, WebsocketBlacklistAlertsSerializer.INSTANCE, websocketBlacklistAlerts
         );
         seenMask |= 2;
         websocketNicknameAlerts = compositeDecoder.decodeSerializableElement(
            serialDescriptorx, 2, WebsocketNicknameAlertsSerializer.INSTANCE, websocketNicknameAlerts
         );
         seenMask |= 4;
         websocketPartyChatAlerts = compositeDecoder.decodeSerializableElement(
            serialDescriptorx, 3, WebsocketPartyChatAlertsSerializer.INSTANCE, websocketPartyChatAlerts
         );
         seenMask |= 8;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  websocketTagDisplay = compositeDecoder.decodeSerializableElement(serialDescriptorx, 0, WebsocketTagDisplaySerializer.INSTANCE, websocketTagDisplay);
                  seenMask |= 1;
                  break;
               case 1:
                  websocketBlacklistAlerts = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 1, WebsocketBlacklistAlertsSerializer.INSTANCE, websocketBlacklistAlerts
                  );
                  seenMask |= 2;
                  break;
               case 2:
                  websocketNicknameAlerts = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 2, WebsocketNicknameAlertsSerializer.INSTANCE, websocketNicknameAlerts
                  );
                  seenMask |= 4;
                  break;
               case 3:
                  websocketPartyChatAlerts = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 3, WebsocketPartyChatAlertsSerializer.INSTANCE, websocketPartyChatAlerts
                  );
                  seenMask |= 8;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebsocketTags(seenMask, websocketTagDisplay, websocketBlacklistAlerts, websocketNicknameAlerts, websocketPartyChatAlerts, null);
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
         WebsocketTagDisplaySerializer.INSTANCE,
         WebsocketBlacklistAlertsSerializer.INSTANCE,
         WebsocketNicknameAlertsSerializer.INSTANCE,
         WebsocketPartyChatAlertsSerializer.INSTANCE
      };
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V.cZ", INSTANCE, 4);
      pluginGeneratedSerialDescriptor.addElement("display", true);
      pluginGeneratedSerialDescriptor.addElement("blacklist", true);
      pluginGeneratedSerialDescriptor.addElement("nickname", true);
      pluginGeneratedSerialDescriptor.addElement("party", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
