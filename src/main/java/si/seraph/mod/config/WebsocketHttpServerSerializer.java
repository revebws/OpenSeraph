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
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class WebsocketHttpServerSerializer implements GeneratedSerializer<WebsocketHttpServer> {
   @NotNull
   public static final WebsocketHttpServerSerializer INSTANCE = new WebsocketHttpServerSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private WebsocketHttpServerSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull WebsocketHttpServer value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebsocketHttpServer.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebsocketHttpServer deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      boolean httpServerEnabled = false;
      int httpServerPort = 0;
      boolean httpPlayerCacheRouteEnabled = false;
      boolean httpLocationRouteEnabled = false;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         httpServerEnabled = compositeDecoder.decodeBooleanElement(serialDescriptorx, 0);
         seenMask |= 1;
         httpServerPort = compositeDecoder.decodeIntElement(serialDescriptorx, 1);
         seenMask |= 2;
         httpPlayerCacheRouteEnabled = compositeDecoder.decodeBooleanElement(serialDescriptorx, 2);
         seenMask |= 4;
         httpLocationRouteEnabled = compositeDecoder.decodeBooleanElement(serialDescriptorx, 3);
         seenMask |= 8;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  httpServerEnabled = compositeDecoder.decodeBooleanElement(serialDescriptorx, 0);
                  seenMask |= 1;
                  break;
               case 1:
                  httpServerPort = compositeDecoder.decodeIntElement(serialDescriptorx, 1);
                  seenMask |= 2;
                  break;
               case 2:
                  httpPlayerCacheRouteEnabled = compositeDecoder.decodeBooleanElement(serialDescriptorx, 2);
                  seenMask |= 4;
                  break;
               case 3:
                  httpLocationRouteEnabled = compositeDecoder.decodeBooleanElement(serialDescriptorx, 3);
                  seenMask |= 8;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebsocketHttpServer(seenMask, httpServerEnabled, httpServerPort, httpPlayerCacheRouteEnabled, httpLocationRouteEnabled, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      return new KSerializer[]{BooleanSerializer.INSTANCE, IntSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE};
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V.F", INSTANCE, 4);
      pluginGeneratedSerialDescriptor.addElement("http_server_enabled", true);
      pluginGeneratedSerialDescriptor.addElement("http_server_port", true);
      pluginGeneratedSerialDescriptor.addElement("http_player_cache_route_enabled", true);
      pluginGeneratedSerialDescriptor.addElement("http_location_route_enabled", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
