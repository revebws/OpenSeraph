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
public final class WebsocketAnticheatSerializer implements GeneratedSerializer<WebsocketAnticheat> {
   @NotNull
   public static final WebsocketAnticheatSerializer INSTANCE = new WebsocketAnticheatSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private WebsocketAnticheatSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull WebsocketAnticheat value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebsocketAnticheat.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebsocketAnticheat deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      WebsocketAnticheatChecks websocketAnticheatChecks = null;
      WebsocketAnticheatThresholds websocketAnticheatThresholds = null;
      WebsocketAnticheatAlerts websocketAnticheatAlerts = null;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         websocketAnticheatChecks = compositeDecoder.decodeSerializableElement(
            serialDescriptorx, 0, WebsocketAnticheatChecksSerializer.INSTANCE, websocketAnticheatChecks
         );
         seenMask |= 1;
         websocketAnticheatThresholds = compositeDecoder.decodeSerializableElement(
            serialDescriptorx, 1, WebsocketAnticheatThresholdsSerializer.INSTANCE, websocketAnticheatThresholds
         );
         seenMask |= 2;
         websocketAnticheatAlerts = compositeDecoder.decodeSerializableElement(
            serialDescriptorx, 2, WebsocketAnticheatAlertsSerializer.INSTANCE, websocketAnticheatAlerts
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
                  websocketAnticheatChecks = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 0, WebsocketAnticheatChecksSerializer.INSTANCE, websocketAnticheatChecks
                  );
                  seenMask |= 1;
                  break;
               case 1:
                  websocketAnticheatThresholds = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 1, WebsocketAnticheatThresholdsSerializer.INSTANCE, websocketAnticheatThresholds
                  );
                  seenMask |= 2;
                  break;
               case 2:
                  websocketAnticheatAlerts = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 2, WebsocketAnticheatAlertsSerializer.INSTANCE, websocketAnticheatAlerts
                  );
                  seenMask |= 4;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebsocketAnticheat(seenMask, websocketAnticheatChecks, websocketAnticheatThresholds, websocketAnticheatAlerts, null);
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
         WebsocketAnticheatChecksSerializer.INSTANCE, WebsocketAnticheatThresholdsSerializer.INSTANCE, WebsocketAnticheatAlertsSerializer.INSTANCE
      };
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V._Y", INSTANCE, 3);
      pluginGeneratedSerialDescriptor.addElement("checks", true);
      pluginGeneratedSerialDescriptor.addElement("thresholds", true);
      pluginGeneratedSerialDescriptor.addElement("alerts", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
