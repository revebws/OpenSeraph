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
public final class WebsocketAnticheatAlertsSerializer implements GeneratedSerializer<WebsocketAnticheatAlerts> {
   @NotNull
   public static final WebsocketAnticheatAlertsSerializer INSTANCE = new WebsocketAnticheatAlertsSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private WebsocketAnticheatAlertsSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull WebsocketAnticheatAlerts value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebsocketAnticheatAlerts.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebsocketAnticheatAlerts deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      boolean flagPlaySound = false;
      String flagSound = null;
      String flagMessage = null;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         flagPlaySound = compositeDecoder.decodeBooleanElement(serialDescriptorx, 0);
         seenMask |= 1;
         flagSound = compositeDecoder.decodeStringElement(serialDescriptorx, 1);
         seenMask |= 2;
         flagMessage = compositeDecoder.decodeStringElement(serialDescriptorx, 2);
         seenMask |= 4;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  flagPlaySound = compositeDecoder.decodeBooleanElement(serialDescriptorx, 0);
                  seenMask |= 1;
                  break;
               case 1:
                  flagSound = compositeDecoder.decodeStringElement(serialDescriptorx, 1);
                  seenMask |= 2;
                  break;
               case 2:
                  flagMessage = compositeDecoder.decodeStringElement(serialDescriptorx, 2);
                  seenMask |= 4;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebsocketAnticheatAlerts(seenMask, flagPlaySound, flagSound, flagMessage, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      return new KSerializer[]{BooleanSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE};
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V.cd", INSTANCE, 3);
      pluginGeneratedSerialDescriptor.addElement("flag_play_sound", true);
      pluginGeneratedSerialDescriptor.addElement("flag_sound", true);
      pluginGeneratedSerialDescriptor.addElement("flag_message", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
