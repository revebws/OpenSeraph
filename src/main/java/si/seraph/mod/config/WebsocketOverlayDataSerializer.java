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
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class WebsocketOverlayDataSerializer implements GeneratedSerializer<WebsocketOverlayData> {
   @NotNull
   public static final WebsocketOverlayDataSerializer INSTANCE = new WebsocketOverlayDataSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private WebsocketOverlayDataSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull WebsocketOverlayData value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebsocketOverlayData.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebsocketOverlayData deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      String customCubelifyApiUrls = null;
      int autoRefreshAttempts = 0;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         customCubelifyApiUrls = compositeDecoder.decodeStringElement(serialDescriptorx, 0);
         seenMask |= 1;
         autoRefreshAttempts = compositeDecoder.decodeIntElement(serialDescriptorx, 1);
         seenMask |= 2;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  customCubelifyApiUrls = compositeDecoder.decodeStringElement(serialDescriptorx, 0);
                  seenMask |= 1;
                  break;
               case 1:
                  autoRefreshAttempts = compositeDecoder.decodeIntElement(serialDescriptorx, 1);
                  seenMask |= 2;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebsocketOverlayData(seenMask, customCubelifyApiUrls, autoRefreshAttempts, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      return new KSerializer[]{StringSerializer.INSTANCE, IntSerializer.INSTANCE};
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V.cA", INSTANCE, 2);
      pluginGeneratedSerialDescriptor.addElement("custom_cubelify_api_urls", true);
      pluginGeneratedSerialDescriptor.addElement("auto_refresh_attempts", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
