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
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class WebsocketColorRuleSerializer implements GeneratedSerializer<WebsocketColorRule> {
   @NotNull
   public static final WebsocketColorRuleSerializer INSTANCE = new WebsocketColorRuleSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private WebsocketColorRuleSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull WebsocketColorRule value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebsocketColorRule.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebsocketColorRule deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      ThresholdOperator thresholdOperator = null;
      double number = 0.0;
      int color = 0;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      Lazy[] childSerializerCache = WebsocketColorRule.getChildSerializerCache();
      if (compositeDecoder.decodeSequentially()) {
         thresholdOperator = compositeDecoder.decodeSerializableElement(
            serialDescriptorx, 0, (DeserializationStrategy<? extends ThresholdOperator>)childSerializerCache[0].getValue(), thresholdOperator
         );
         seenMask |= 1;
         number = compositeDecoder.decodeDoubleElement(serialDescriptorx, 1);
         seenMask |= 2;
         color = compositeDecoder.decodeIntElement(serialDescriptorx, 2);
         seenMask |= 4;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  thresholdOperator = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 0, (DeserializationStrategy<? extends ThresholdOperator>)childSerializerCache[0].getValue(), thresholdOperator
                  );
                  seenMask |= 1;
                  break;
               case 1:
                  number = compositeDecoder.decodeDoubleElement(serialDescriptorx, 1);
                  seenMask |= 2;
                  break;
               case 2:
                  color = compositeDecoder.decodeIntElement(serialDescriptorx, 2);
                  seenMask |= 4;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebsocketColorRule(seenMask, thresholdOperator, number, color, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      Lazy[] childSerializerCache = WebsocketColorRule.getChildSerializerCache();
      return new KSerializer[]{(KSerializer)childSerializerCache[0].getValue(), DoubleSerializer.INSTANCE, IntSerializer.INSTANCE};
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V.Q", INSTANCE, 3);
      pluginGeneratedSerialDescriptor.addElement("op", true);
      pluginGeneratedSerialDescriptor.addElement("number", true);
      pluginGeneratedSerialDescriptor.addElement("color", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
