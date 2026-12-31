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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class WebsocketPartyChatAlertsSerializer implements GeneratedSerializer<WebsocketPartyChatAlerts> {
   @NotNull
   public static final WebsocketPartyChatAlertsSerializer INSTANCE = new WebsocketPartyChatAlertsSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private WebsocketPartyChatAlertsSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull WebsocketPartyChatAlerts value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebsocketPartyChatAlerts.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebsocketPartyChatAlerts deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      boolean alertsInPartyChat = false;
      String partyChatCommand = null;
      int partyChatIntervalSeconds = 0;
      int partyChatQueueLimit = 0;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         alertsInPartyChat = compositeDecoder.decodeBooleanElement(serialDescriptorx, 0);
         seenMask |= 1;
         partyChatCommand = compositeDecoder.decodeStringElement(serialDescriptorx, 1);
         seenMask |= 2;
         partyChatIntervalSeconds = compositeDecoder.decodeIntElement(serialDescriptorx, 2);
         seenMask |= 4;
         partyChatQueueLimit = compositeDecoder.decodeIntElement(serialDescriptorx, 3);
         seenMask |= 8;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  alertsInPartyChat = compositeDecoder.decodeBooleanElement(serialDescriptorx, 0);
                  seenMask |= 1;
                  break;
               case 1:
                  partyChatCommand = compositeDecoder.decodeStringElement(serialDescriptorx, 1);
                  seenMask |= 2;
                  break;
               case 2:
                  partyChatIntervalSeconds = compositeDecoder.decodeIntElement(serialDescriptorx, 2);
                  seenMask |= 4;
                  break;
               case 3:
                  partyChatQueueLimit = compositeDecoder.decodeIntElement(serialDescriptorx, 3);
                  seenMask |= 8;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebsocketPartyChatAlerts(seenMask, alertsInPartyChat, partyChatCommand, partyChatIntervalSeconds, partyChatQueueLimit, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      return new KSerializer[]{BooleanSerializer.INSTANCE, StringSerializer.INSTANCE, IntSerializer.INSTANCE, IntSerializer.INSTANCE};
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V._F", INSTANCE, 4);
      pluginGeneratedSerialDescriptor.addElement("alerts_in_party_chat", true);
      pluginGeneratedSerialDescriptor.addElement("party_chat_command", true);
      pluginGeneratedSerialDescriptor.addElement("party_chat_interval_seconds", true);
      pluginGeneratedSerialDescriptor.addElement("party_chat_queue_limit", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
