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
public final class WebsocketAnticheatChecksSerializer implements GeneratedSerializer<WebsocketAnticheatChecks> {
   @NotNull
   public static final WebsocketAnticheatChecksSerializer INSTANCE = new WebsocketAnticheatChecksSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private WebsocketAnticheatChecksSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull WebsocketAnticheatChecks value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebsocketAnticheatChecks.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebsocketAnticheatChecks deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      boolean autoblock = false;
      boolean legitScaffold = false;
      boolean noBreakDelay = false;
      boolean ignoreNpcs = false;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         autoblock = compositeDecoder.decodeBooleanElement(serialDescriptorx, 0);
         seenMask |= 1;
         legitScaffold = compositeDecoder.decodeBooleanElement(serialDescriptorx, 1);
         seenMask |= 2;
         noBreakDelay = compositeDecoder.decodeBooleanElement(serialDescriptorx, 2);
         seenMask |= 4;
         ignoreNpcs = compositeDecoder.decodeBooleanElement(serialDescriptorx, 3);
         seenMask |= 8;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  autoblock = compositeDecoder.decodeBooleanElement(serialDescriptorx, 0);
                  seenMask |= 1;
                  break;
               case 1:
                  legitScaffold = compositeDecoder.decodeBooleanElement(serialDescriptorx, 1);
                  seenMask |= 2;
                  break;
               case 2:
                  noBreakDelay = compositeDecoder.decodeBooleanElement(serialDescriptorx, 2);
                  seenMask |= 4;
                  break;
               case 3:
                  ignoreNpcs = compositeDecoder.decodeBooleanElement(serialDescriptorx, 3);
                  seenMask |= 8;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebsocketAnticheatChecks(seenMask, autoblock, legitScaffold, noBreakDelay, ignoreNpcs, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      return new KSerializer[]{BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE};
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V.cp", INSTANCE, 4);
      pluginGeneratedSerialDescriptor.addElement("autoblock", true);
      pluginGeneratedSerialDescriptor.addElement("legit_scaffold", true);
      pluginGeneratedSerialDescriptor.addElement("no_break_delay", true);
      pluginGeneratedSerialDescriptor.addElement("ignore_npcs", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
