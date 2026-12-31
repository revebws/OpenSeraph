package si.seraph.mod.config;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlinx.serialization.DeserializationStrategy;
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
public final class WebsocketEnumColourRuleSerializer implements GeneratedSerializer<WebsocketEnumColourRule> {
   @NotNull
   public static final WebsocketEnumColourRuleSerializer INSTANCE = new WebsocketEnumColourRuleSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private WebsocketEnumColourRuleSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull WebsocketEnumColourRule value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebsocketEnumColourRule.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebsocketEnumColourRule deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      String id = null;
      ThresholdOperator thresholdOperator = null;
      int condition = 0;
      String color = null;
      boolean enabled = false;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      Lazy[] childSerializerCache = WebsocketEnumColourRule.getChildSerializerCache();
      if (compositeDecoder.decodeSequentially()) {
         id = compositeDecoder.decodeStringElement(serialDescriptorx, 0);
         seenMask |= 1;
         thresholdOperator = compositeDecoder.decodeSerializableElement(
            serialDescriptorx, 1, (DeserializationStrategy<? extends ThresholdOperator>)childSerializerCache[1].getValue(), thresholdOperator
         );
         seenMask |= 2;
         condition = compositeDecoder.decodeIntElement(serialDescriptorx, 2);
         seenMask |= 4;
         color = compositeDecoder.decodeStringElement(serialDescriptorx, 3);
         seenMask |= 8;
         enabled = compositeDecoder.decodeBooleanElement(serialDescriptorx, 4);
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
                  thresholdOperator = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 1, (DeserializationStrategy<? extends ThresholdOperator>)childSerializerCache[1].getValue(), thresholdOperator
                  );
                  seenMask |= 2;
                  break;
               case 2:
                  condition = compositeDecoder.decodeIntElement(serialDescriptorx, 2);
                  seenMask |= 4;
                  break;
               case 3:
                  color = compositeDecoder.decodeStringElement(serialDescriptorx, 3);
                  seenMask |= 8;
                  break;
               case 4:
                  enabled = compositeDecoder.decodeBooleanElement(serialDescriptorx, 4);
                  seenMask |= 16;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebsocketEnumColourRule(seenMask, id, thresholdOperator, condition, color, enabled, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      Lazy[] childSerializerCache = WebsocketEnumColourRule.getChildSerializerCache();
      return new KSerializer[]{
         StringSerializer.INSTANCE, (KSerializer)childSerializerCache[1].getValue(), IntSerializer.INSTANCE, StringSerializer.INSTANCE, BooleanSerializer.INSTANCE
      };
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V._o", INSTANCE, 5);
      pluginGeneratedSerialDescriptor.addElement("id", true);
      pluginGeneratedSerialDescriptor.addElement("op", true);
      pluginGeneratedSerialDescriptor.addElement("condition", true);
      pluginGeneratedSerialDescriptor.addElement("color", true);
      pluginGeneratedSerialDescriptor.addElement("enabled", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
