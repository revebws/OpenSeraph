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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class WebsocketAnticheatThresholdsSerializer implements GeneratedSerializer<WebsocketAnticheatThresholds> {
   @NotNull
   public static final WebsocketAnticheatThresholdsSerializer INSTANCE = new WebsocketAnticheatThresholdsSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private WebsocketAnticheatThresholdsSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull WebsocketAnticheatThresholds value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebsocketAnticheatThresholds.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebsocketAnticheatThresholds deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      int autoblockThreshold = 0;
      int legitScaffoldThreshold = 0;
      int noBreakDelayThreshold = 0;
      int noBreakDelayStreak = 0;
      int noBreakDelayCooldown = 0;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         autoblockThreshold = compositeDecoder.decodeIntElement(serialDescriptorx, 0);
         seenMask |= 1;
         legitScaffoldThreshold = compositeDecoder.decodeIntElement(serialDescriptorx, 1);
         seenMask |= 2;
         noBreakDelayThreshold = compositeDecoder.decodeIntElement(serialDescriptorx, 2);
         seenMask |= 4;
         noBreakDelayStreak = compositeDecoder.decodeIntElement(serialDescriptorx, 3);
         seenMask |= 8;
         noBreakDelayCooldown = compositeDecoder.decodeIntElement(serialDescriptorx, 4);
         seenMask |= 16;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  autoblockThreshold = compositeDecoder.decodeIntElement(serialDescriptorx, 0);
                  seenMask |= 1;
                  break;
               case 1:
                  legitScaffoldThreshold = compositeDecoder.decodeIntElement(serialDescriptorx, 1);
                  seenMask |= 2;
                  break;
               case 2:
                  noBreakDelayThreshold = compositeDecoder.decodeIntElement(serialDescriptorx, 2);
                  seenMask |= 4;
                  break;
               case 3:
                  noBreakDelayStreak = compositeDecoder.decodeIntElement(serialDescriptorx, 3);
                  seenMask |= 8;
                  break;
               case 4:
                  noBreakDelayCooldown = compositeDecoder.decodeIntElement(serialDescriptorx, 4);
                  seenMask |= 16;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebsocketAnticheatThresholds(seenMask, autoblockThreshold, legitScaffoldThreshold, noBreakDelayThreshold, noBreakDelayStreak, noBreakDelayCooldown, (SerializationConstructorMarker)null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      return new KSerializer[]{IntSerializer.INSTANCE, IntSerializer.INSTANCE, IntSerializer.INSTANCE, IntSerializer.INSTANCE, IntSerializer.INSTANCE};
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V._A", INSTANCE, 5);
      pluginGeneratedSerialDescriptor.addElement("autoblock_threshold", true);
      pluginGeneratedSerialDescriptor.addElement("legit_scaffold_threshold", true);
      pluginGeneratedSerialDescriptor.addElement("no_break_delay_threshold", true);
      pluginGeneratedSerialDescriptor.addElement("no_break_delay_streak", true);
      pluginGeneratedSerialDescriptor.addElement("no_break_delay_cooldown", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
