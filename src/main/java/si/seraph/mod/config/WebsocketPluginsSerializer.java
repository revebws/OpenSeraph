package si.seraph.mod.config;

import java.util.Set;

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
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class WebsocketPluginsSerializer implements GeneratedSerializer<WebsocketPlugins> {
   @NotNull
   public static final WebsocketPluginsSerializer INSTANCE = new WebsocketPluginsSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private WebsocketPluginsSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull WebsocketPlugins value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebsocketPlugins.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebsocketPlugins deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      boolean masterEnabled = false;
      Set enabledPlugins = null;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      Lazy[] childSerializerCache = WebsocketPlugins.getChildSerializerCache();
      if (compositeDecoder.decodeSequentially()) {
         masterEnabled = compositeDecoder.decodeBooleanElement(serialDescriptorx, 0);
         seenMask |= 1;
         enabledPlugins = compositeDecoder.decodeSerializableElement(serialDescriptorx, 1, (DeserializationStrategy<? extends Set>)childSerializerCache[1].getValue(), enabledPlugins);
         seenMask |= 2;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  masterEnabled = compositeDecoder.decodeBooleanElement(serialDescriptorx, 0);
                  seenMask |= 1;
                  break;
               case 1:
                  enabledPlugins = compositeDecoder.decodeSerializableElement(serialDescriptorx, 1, (DeserializationStrategy<? extends Set>)childSerializerCache[1].getValue(), enabledPlugins);
                  seenMask |= 2;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebsocketPlugins(seenMask, masterEnabled, enabledPlugins, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      Lazy[] childSerializerCache = WebsocketPlugins.getChildSerializerCache();
      return new KSerializer[]{BooleanSerializer.INSTANCE, (KSerializer)childSerializerCache[1].getValue()};
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V.e", INSTANCE, 2);
      pluginGeneratedSerialDescriptor.addElement("master_enabled", true);
      pluginGeneratedSerialDescriptor.addElement("enabled_plugins", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
