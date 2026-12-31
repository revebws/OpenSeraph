package si.seraph.mod.config;

import java.util.List;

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
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class WebsocketColorConfigSerializer implements GeneratedSerializer<WebsocketColorConfig> {
   @NotNull
   public static final WebsocketColorConfigSerializer INSTANCE = new WebsocketColorConfigSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private WebsocketColorConfigSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull WebsocketColorConfig value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebsocketColorConfig.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebsocketColorConfig deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      int defaultColor = 0;
      List rules = null;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      Lazy[] childSerializerCache = WebsocketColorConfig.getChildSerializerCache();
      if (compositeDecoder.decodeSequentially()) {
         defaultColor = compositeDecoder.decodeIntElement(serialDescriptorx, 0);
         seenMask |= 1;
         rules = compositeDecoder.decodeSerializableElement(serialDescriptorx, 1, (DeserializationStrategy<? extends List>)childSerializerCache[1].getValue(), rules);
         seenMask |= 2;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  defaultColor = compositeDecoder.decodeIntElement(serialDescriptorx, 0);
                  seenMask |= 1;
                  break;
               case 1:
                  rules = compositeDecoder.decodeSerializableElement(serialDescriptorx, 1, (DeserializationStrategy<? extends List>)childSerializerCache[1].getValue(), rules);
                  seenMask |= 2;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebsocketColorConfig(seenMask, defaultColor, rules, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      Lazy[] childSerializerCache = WebsocketColorConfig.getChildSerializerCache();
      return new KSerializer[]{IntSerializer.INSTANCE, (KSerializer)childSerializerCache[1].getValue()};
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V.g", INSTANCE, 2);
      pluginGeneratedSerialDescriptor.addElement("defaultColor", true);
      pluginGeneratedSerialDescriptor.addElement("rules", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
