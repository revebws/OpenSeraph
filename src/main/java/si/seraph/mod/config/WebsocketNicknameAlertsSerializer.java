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
public final class WebsocketNicknameAlertsSerializer implements GeneratedSerializer<WebsocketNicknameAlerts> {
   @NotNull
   public static final WebsocketNicknameAlertsSerializer INSTANCE = new WebsocketNicknameAlertsSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private WebsocketNicknameAlertsSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull WebsocketNicknameAlerts value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebsocketNicknameAlerts.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebsocketNicknameAlerts deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      boolean nicknameAlerts = false;
      boolean nicknameAlertsLobbies = false;
      String nicknameAlertMessage = null;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         nicknameAlerts = compositeDecoder.decodeBooleanElement(serialDescriptorx, 0);
         seenMask |= 1;
         nicknameAlertsLobbies = compositeDecoder.decodeBooleanElement(serialDescriptorx, 1);
         seenMask |= 2;
         nicknameAlertMessage = compositeDecoder.decodeStringElement(serialDescriptorx, 2);
         seenMask |= 4;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  nicknameAlerts = compositeDecoder.decodeBooleanElement(serialDescriptorx, 0);
                  seenMask |= 1;
                  break;
               case 1:
                  nicknameAlertsLobbies = compositeDecoder.decodeBooleanElement(serialDescriptorx, 1);
                  seenMask |= 2;
                  break;
               case 2:
                  nicknameAlertMessage = compositeDecoder.decodeStringElement(serialDescriptorx, 2);
                  seenMask |= 4;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebsocketNicknameAlerts(seenMask, nicknameAlerts, nicknameAlertsLobbies, nicknameAlertMessage, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      return new KSerializer[]{BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, StringSerializer.INSTANCE};
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V.n", INSTANCE, 3);
      pluginGeneratedSerialDescriptor.addElement("nickname_alerts", true);
      pluginGeneratedSerialDescriptor.addElement("nickname_alerts_for_lobbies", true);
      pluginGeneratedSerialDescriptor.addElement("nickname_alert_message", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
