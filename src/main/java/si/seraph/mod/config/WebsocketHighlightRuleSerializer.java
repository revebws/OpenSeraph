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
public final class WebsocketHighlightRuleSerializer implements GeneratedSerializer<WebsocketHighlightRule> {
   @NotNull
   public static final WebsocketHighlightRuleSerializer INSTANCE = new WebsocketHighlightRuleSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private WebsocketHighlightRuleSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull WebsocketHighlightRule value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebsocketHighlightRule.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebsocketHighlightRule deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      String id = null;
      String condition = null;
      int color = 0;
      boolean enabled = false;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         id = compositeDecoder.decodeStringElement(serialDescriptorx, 0);
         seenMask |= 1;
         condition = compositeDecoder.decodeStringElement(serialDescriptorx, 1);
         seenMask |= 2;
         color = compositeDecoder.decodeIntElement(serialDescriptorx, 2);
         seenMask |= 4;
         enabled = compositeDecoder.decodeBooleanElement(serialDescriptorx, 3);
         seenMask |= 8;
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
                  condition = compositeDecoder.decodeStringElement(serialDescriptorx, 1);
                  seenMask |= 2;
                  break;
               case 2:
                  color = compositeDecoder.decodeIntElement(serialDescriptorx, 2);
                  seenMask |= 4;
                  break;
               case 3:
                  enabled = compositeDecoder.decodeBooleanElement(serialDescriptorx, 3);
                  seenMask |= 8;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebsocketHighlightRule(seenMask, id, condition, color, enabled, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      return new KSerializer[]{StringSerializer.INSTANCE, StringSerializer.INSTANCE, IntSerializer.INSTANCE, BooleanSerializer.INSTANCE};
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V._H", INSTANCE, 4);
      pluginGeneratedSerialDescriptor.addElement("id", true);
      pluginGeneratedSerialDescriptor.addElement("condition", true);
      pluginGeneratedSerialDescriptor.addElement("color", true);
      pluginGeneratedSerialDescriptor.addElement("enabled", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
