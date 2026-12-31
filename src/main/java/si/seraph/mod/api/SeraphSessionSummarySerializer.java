package si.seraph.mod.api;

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
public final class SeraphSessionSummarySerializer implements GeneratedSerializer<SeraphSessionSummary> {
   @NotNull
   public static final SeraphSessionSummarySerializer INSTANCE = new SeraphSessionSummarySerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private SeraphSessionSummarySerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull SeraphSessionSummary value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      SeraphSessionSummary.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final SeraphSessionSummary deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      String id = null;
      String clientName = null;
      String deviceLabel = null;
      String lastSeenAt = null;
      boolean current = false;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         id = compositeDecoder.decodeStringElement(serialDescriptorx, 0);
         seenMask |= 1;
         clientName = compositeDecoder.decodeStringElement(serialDescriptorx, 1);
         seenMask |= 2;
         deviceLabel = compositeDecoder.decodeStringElement(serialDescriptorx, 2);
         seenMask |= 4;
         lastSeenAt = compositeDecoder.decodeStringElement(serialDescriptorx, 3);
         seenMask |= 8;
         current = compositeDecoder.decodeBooleanElement(serialDescriptorx, 4);
         seenMask |= 16;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  id = compositeDecoder.decodeStringElement(serialDescriptorx, 0);
                  seenMask |= 1;
                  break;
               case 1:
                  clientName = compositeDecoder.decodeStringElement(serialDescriptorx, 1);
                  seenMask |= 2;
                  break;
               case 2:
                  deviceLabel = compositeDecoder.decodeStringElement(serialDescriptorx, 2);
                  seenMask |= 4;
                  break;
               case 3:
                  lastSeenAt = compositeDecoder.decodeStringElement(serialDescriptorx, 3);
                  seenMask |= 8;
                  break;
               case 4:
                  current = compositeDecoder.decodeBooleanElement(serialDescriptorx, 4);
                  seenMask |= 16;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new SeraphSessionSummary(seenMask, id, clientName, deviceLabel, lastSeenAt, current, null);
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
         StringSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE, BooleanSerializer.INSTANCE
      };
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.I.F", INSTANCE, 5);
      pluginGeneratedSerialDescriptor.addElement("id", true);
      pluginGeneratedSerialDescriptor.addElement("client_name", true);
      pluginGeneratedSerialDescriptor.addElement("device_label", true);
      pluginGeneratedSerialDescriptor.addElement("last_seen_at", true);
      pluginGeneratedSerialDescriptor.addElement("current", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
