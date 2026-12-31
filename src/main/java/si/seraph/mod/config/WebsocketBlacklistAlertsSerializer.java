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
public final class WebsocketBlacklistAlertsSerializer implements GeneratedSerializer<WebsocketBlacklistAlerts> {
   @NotNull
   public static final WebsocketBlacklistAlertsSerializer INSTANCE = new WebsocketBlacklistAlertsSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private WebsocketBlacklistAlertsSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull WebsocketBlacklistAlerts value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebsocketBlacklistAlerts.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebsocketBlacklistAlerts deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      boolean blacklistAlerts = false;
      boolean onlyAlertOnVerifiedReports = false;
      boolean blacklistAlertsPlaySound = false;
      String blacklistAlertsSound = null;
      boolean blacklistAlertsTeammates = false;
      boolean blacklistAlertsLobbies = false;
      String blacklistAlertMessage = null;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         blacklistAlerts = compositeDecoder.decodeBooleanElement(serialDescriptorx, 0);
         seenMask |= 1;
         onlyAlertOnVerifiedReports = compositeDecoder.decodeBooleanElement(serialDescriptorx, 1);
         seenMask |= 2;
         blacklistAlertsPlaySound = compositeDecoder.decodeBooleanElement(serialDescriptorx, 2);
         seenMask |= 4;
         blacklistAlertsSound = compositeDecoder.decodeStringElement(serialDescriptorx, 3);
         seenMask |= 8;
         blacklistAlertsTeammates = compositeDecoder.decodeBooleanElement(serialDescriptorx, 4);
         seenMask |= 16;
         blacklistAlertsLobbies = compositeDecoder.decodeBooleanElement(serialDescriptorx, 5);
         seenMask |= 32;
         blacklistAlertMessage = compositeDecoder.decodeStringElement(serialDescriptorx, 6);
         seenMask |= 64;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  blacklistAlerts = compositeDecoder.decodeBooleanElement(serialDescriptorx, 0);
                  seenMask |= 1;
                  break;
               case 1:
                  onlyAlertOnVerifiedReports = compositeDecoder.decodeBooleanElement(serialDescriptorx, 1);
                  seenMask |= 2;
                  break;
               case 2:
                  blacklistAlertsPlaySound = compositeDecoder.decodeBooleanElement(serialDescriptorx, 2);
                  seenMask |= 4;
                  break;
               case 3:
                  blacklistAlertsSound = compositeDecoder.decodeStringElement(serialDescriptorx, 3);
                  seenMask |= 8;
                  break;
               case 4:
                  blacklistAlertsTeammates = compositeDecoder.decodeBooleanElement(serialDescriptorx, 4);
                  seenMask |= 16;
                  break;
               case 5:
                  blacklistAlertsLobbies = compositeDecoder.decodeBooleanElement(serialDescriptorx, 5);
                  seenMask |= 32;
                  break;
               case 6:
                  blacklistAlertMessage = compositeDecoder.decodeStringElement(serialDescriptorx, 6);
                  seenMask |= 64;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebsocketBlacklistAlerts(seenMask, blacklistAlerts, onlyAlertOnVerifiedReports, blacklistAlertsPlaySound, blacklistAlertsSound, blacklistAlertsTeammates, blacklistAlertsLobbies, blacklistAlertMessage, null);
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
         BooleanSerializer.INSTANCE,
         BooleanSerializer.INSTANCE,
         BooleanSerializer.INSTANCE,
         StringSerializer.INSTANCE,
         BooleanSerializer.INSTANCE,
         BooleanSerializer.INSTANCE,
         StringSerializer.INSTANCE
      };
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V.cb", INSTANCE, 7);
      pluginGeneratedSerialDescriptor.addElement("blacklist_alerts", true);
      pluginGeneratedSerialDescriptor.addElement("only_alert_on_verified_reports", true);
      pluginGeneratedSerialDescriptor.addElement("blacklist_alerts_play_sound", true);
      pluginGeneratedSerialDescriptor.addElement("blacklist_alerts_sound", true);
      pluginGeneratedSerialDescriptor.addElement("blacklist_alerts_for_teammates", true);
      pluginGeneratedSerialDescriptor.addElement("blacklist_alerts_for_lobbies", true);
      pluginGeneratedSerialDescriptor.addElement("blacklist_alert_message", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
