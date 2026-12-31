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
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class WebsocketConfigSerializer implements GeneratedSerializer<WebsocketConfig> {
   @NotNull
   public static final WebsocketConfigSerializer INSTANCE = new WebsocketConfigSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private WebsocketConfigSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull WebsocketConfig value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebsocketConfig.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebsocketConfig deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      WebsocketAnticheat websocketAnticheat = null;
      WebsocketOverlay websocketOverlay = null;
      WebsocketApiConfig websocketApiConfig = null;
      WebsocketMisc websocketMisc = null;
      WebsocketTags websocketTags = null;
      WebsocketExperiments websocketExperiments = null;
      WebsocketPlugins websocketPlugins = null;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         websocketAnticheat = compositeDecoder.decodeSerializableElement(serialDescriptorx, 0, AnticheatConfigGrouping.INSTANCE, websocketAnticheat);
         seenMask |= 1;
         websocketOverlay = compositeDecoder.decodeSerializableElement(serialDescriptorx, 1, WebsocketOverlaySerializer.INSTANCE, websocketOverlay);
         seenMask |= 2;
         websocketApiConfig = compositeDecoder.decodeSerializableElement(serialDescriptorx, 2, WebsocketApiConfigSerializer.INSTANCE, websocketApiConfig);
         seenMask |= 4;
         websocketMisc = compositeDecoder.decodeSerializableElement(serialDescriptorx, 3, WebsocketMiscSerializer.INSTANCE, websocketMisc);
         seenMask |= 8;
         websocketTags = compositeDecoder.decodeSerializableElement(serialDescriptorx, 4, AlertConfigGrouping.INSTANCE, websocketTags);
         seenMask |= 16;
         websocketExperiments = compositeDecoder.decodeSerializableElement(serialDescriptorx, 5, WebsocketExperimentsSerializer.INSTANCE, websocketExperiments);
         seenMask |= 32;
         websocketPlugins = compositeDecoder.decodeSerializableElement(serialDescriptorx, 6, WebsocketPluginsSerializer.INSTANCE, websocketPlugins);
         seenMask |= 64;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  websocketAnticheat = compositeDecoder.decodeSerializableElement(serialDescriptorx, 0, AnticheatConfigGrouping.INSTANCE, websocketAnticheat);
                  seenMask |= 1;
                  break;
               case 1:
                  websocketOverlay = compositeDecoder.decodeSerializableElement(serialDescriptorx, 1, WebsocketOverlaySerializer.INSTANCE, websocketOverlay);
                  seenMask |= 2;
                  break;
               case 2:
                  websocketApiConfig = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 2, WebsocketApiConfigSerializer.INSTANCE, websocketApiConfig
                  );
                  seenMask |= 4;
                  break;
               case 3:
                  websocketMisc = compositeDecoder.decodeSerializableElement(serialDescriptorx, 3, WebsocketMiscSerializer.INSTANCE, websocketMisc);
                  seenMask |= 8;
                  break;
               case 4:
                  websocketTags = compositeDecoder.decodeSerializableElement(serialDescriptorx, 4, AlertConfigGrouping.INSTANCE, websocketTags);
                  seenMask |= 16;
                  break;
               case 5:
                  websocketExperiments = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 5, WebsocketExperimentsSerializer.INSTANCE, websocketExperiments
                  );
                  seenMask |= 32;
                  break;
               case 6:
                  websocketPlugins = compositeDecoder.decodeSerializableElement(serialDescriptorx, 6, WebsocketPluginsSerializer.INSTANCE, websocketPlugins);
                  seenMask |= 64;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebsocketConfig(
         seenMask, websocketAnticheat, websocketOverlay, websocketApiConfig, websocketMisc, websocketTags, websocketExperiments, websocketPlugins, null
      );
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
         AnticheatConfigGrouping.INSTANCE,
         WebsocketOverlaySerializer.INSTANCE,
         WebsocketApiConfigSerializer.INSTANCE,
         WebsocketMiscSerializer.INSTANCE,
         AlertConfigGrouping.INSTANCE,
         WebsocketExperimentsSerializer.INSTANCE,
         WebsocketPluginsSerializer.INSTANCE
      };
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V.cn", INSTANCE, 7);
      pluginGeneratedSerialDescriptor.addElement("anticheat", true);
      pluginGeneratedSerialDescriptor.addElement("overlay", true);
      pluginGeneratedSerialDescriptor.addElement("api", true);
      pluginGeneratedSerialDescriptor.addElement("misc", true);
      pluginGeneratedSerialDescriptor.addElement("tags", true);
      pluginGeneratedSerialDescriptor.addElement("experiments", true);
      pluginGeneratedSerialDescriptor.addElement("plugins", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
