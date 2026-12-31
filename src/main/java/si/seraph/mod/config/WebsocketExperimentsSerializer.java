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
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class WebsocketExperimentsSerializer implements GeneratedSerializer<WebsocketExperiments> {
   @NotNull
   public static final WebsocketExperimentsSerializer INSTANCE = new WebsocketExperimentsSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private WebsocketExperimentsSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull WebsocketExperiments value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebsocketExperiments.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebsocketExperiments deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      boolean playerAlertImplementation = false;
      boolean noBreakDelayImplementation = false;
      boolean useSeraphSocket = false;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         playerAlertImplementation = compositeDecoder.decodeBooleanElement(serialDescriptorx, 0);
         seenMask |= 1;
         noBreakDelayImplementation = compositeDecoder.decodeBooleanElement(serialDescriptorx, 1);
         seenMask |= 2;
         useSeraphSocket = compositeDecoder.decodeBooleanElement(serialDescriptorx, 2);
         seenMask |= 4;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  playerAlertImplementation = compositeDecoder.decodeBooleanElement(serialDescriptorx, 0);
                  seenMask |= 1;
                  break;
               case 1:
                  noBreakDelayImplementation = compositeDecoder.decodeBooleanElement(serialDescriptorx, 1);
                  seenMask |= 2;
                  break;
               case 2:
                  useSeraphSocket = compositeDecoder.decodeBooleanElement(serialDescriptorx, 2);
                  seenMask |= 4;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebsocketExperiments(seenMask, playerAlertImplementation, noBreakDelayImplementation, useSeraphSocket, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      return new KSerializer[]{BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE};
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V._x", INSTANCE, 3);
      pluginGeneratedSerialDescriptor.addElement("player_alert_implementation", true);
      pluginGeneratedSerialDescriptor.addElement("no_break_delay_implementation", true);
      pluginGeneratedSerialDescriptor.addElement("use_seraph_socket", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
