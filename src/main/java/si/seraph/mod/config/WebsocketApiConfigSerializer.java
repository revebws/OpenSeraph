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
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class WebsocketApiConfigSerializer implements GeneratedSerializer<WebsocketApiConfig> {
   @NotNull
   public static final WebsocketApiConfigSerializer INSTANCE = new WebsocketApiConfigSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private WebsocketApiConfigSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull WebsocketApiConfig value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebsocketApiConfig.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebsocketApiConfig deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      String hypixelApiKey = null;
      String hypixelCustomProxy = null;
      boolean useSeraphPlayerCache = false;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         hypixelApiKey = compositeDecoder.decodeStringElement(serialDescriptorx, 0);
         seenMask |= 1;
         hypixelCustomProxy = compositeDecoder.decodeStringElement(serialDescriptorx, 1);
         seenMask |= 2;
         useSeraphPlayerCache = compositeDecoder.decodeBooleanElement(serialDescriptorx, 2);
         seenMask |= 4;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  hypixelApiKey = compositeDecoder.decodeStringElement(serialDescriptorx, 0);
                  seenMask |= 1;
                  break;
               case 1:
                  hypixelCustomProxy = compositeDecoder.decodeStringElement(serialDescriptorx, 1);
                  seenMask |= 2;
                  break;
               case 2:
                  useSeraphPlayerCache = compositeDecoder.decodeBooleanElement(serialDescriptorx, 2);
                  seenMask |= 4;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebsocketApiConfig(seenMask, hypixelApiKey, hypixelCustomProxy, useSeraphPlayerCache, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      return new KSerializer[]{StringSerializer.INSTANCE, StringSerializer.INSTANCE, BooleanSerializer.INSTANCE};
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V._W", INSTANCE, 3);
      pluginGeneratedSerialDescriptor.addElement("hypixel_api_key", true);
      pluginGeneratedSerialDescriptor.addElement("hypixel_custom_proxy", true);
      pluginGeneratedSerialDescriptor.addElement("use_seraph_player_cache", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
