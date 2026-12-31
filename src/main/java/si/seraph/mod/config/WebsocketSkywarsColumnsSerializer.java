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
public final class WebsocketSkywarsColumnsSerializer implements GeneratedSerializer<WebsocketSkywarsColumns> {
   @NotNull
   public static final WebsocketSkywarsColumnsSerializer INSTANCE = new WebsocketSkywarsColumnsSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private WebsocketSkywarsColumnsSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull WebsocketSkywarsColumns value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebsocketSkywarsColumns.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebsocketSkywarsColumns deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      WebsocketColorConfig websocketColorConfig = null;
      WebsocketColorConfig nwLevelColors = null;
      WebsocketColorConfig healthColors = null;
      WebsocketColorConfig winsColors = null;
      WebsocketColorConfig winstreakColors = null;
      WebsocketColorConfig killsColors = null;
      WebsocketColorConfig kdrColors = null;
      WebsocketColorConfig wlrColors = null;
      WebsocketColorConfig levelColors = null;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         websocketColorConfig = compositeDecoder.decodeSerializableElement(serialDescriptorx, 0, WebsocketColorConfigSerializer.INSTANCE, websocketColorConfig);
         seenMask |= 1;
         nwLevelColors = compositeDecoder.decodeSerializableElement(
            serialDescriptorx, 1, WebsocketColorConfigSerializer.INSTANCE, nwLevelColors
         );
         seenMask |= 2;
         healthColors = compositeDecoder.decodeSerializableElement(
            serialDescriptorx, 2, WebsocketColorConfigSerializer.INSTANCE, healthColors
         );
         seenMask |= 4;
         winsColors = compositeDecoder.decodeSerializableElement(
            serialDescriptorx, 3, WebsocketColorConfigSerializer.INSTANCE, winsColors
         );
         seenMask |= 8;
         winstreakColors = compositeDecoder.decodeSerializableElement(
            serialDescriptorx, 4, WebsocketColorConfigSerializer.INSTANCE, winstreakColors
         );
         seenMask |= 16;
         killsColors = compositeDecoder.decodeSerializableElement(
            serialDescriptorx, 5, WebsocketColorConfigSerializer.INSTANCE, killsColors
         );
         seenMask |= 32;
         kdrColors = compositeDecoder.decodeSerializableElement(
            serialDescriptorx, 6, WebsocketColorConfigSerializer.INSTANCE, kdrColors
         );
         seenMask |= 64;
         wlrColors = compositeDecoder.decodeSerializableElement(
            serialDescriptorx, 7, WebsocketColorConfigSerializer.INSTANCE, wlrColors
         );
         seenMask |= 128;
         levelColors = compositeDecoder.decodeSerializableElement(
            serialDescriptorx, 8, WebsocketColorConfigSerializer.INSTANCE, levelColors
         );
         seenMask |= 256;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  websocketColorConfig = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 0, WebsocketColorConfigSerializer.INSTANCE, websocketColorConfig
                  );
                  seenMask |= 1;
                  break;
               case 1:
                  nwLevelColors = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 1, WebsocketColorConfigSerializer.INSTANCE, nwLevelColors
                  );
                  seenMask |= 2;
                  break;
               case 2:
                  healthColors = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 2, WebsocketColorConfigSerializer.INSTANCE, healthColors
                  );
                  seenMask |= 4;
                  break;
               case 3:
                  winsColors = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 3, WebsocketColorConfigSerializer.INSTANCE, winsColors
                  );
                  seenMask |= 8;
                  break;
               case 4:
                  winstreakColors = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 4, WebsocketColorConfigSerializer.INSTANCE, winstreakColors
                  );
                  seenMask |= 16;
                  break;
               case 5:
                  killsColors = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 5, WebsocketColorConfigSerializer.INSTANCE, killsColors
                  );
                  seenMask |= 32;
                  break;
               case 6:
                  kdrColors = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 6, WebsocketColorConfigSerializer.INSTANCE, kdrColors
                  );
                  seenMask |= 64;
                  break;
               case 7:
                  wlrColors = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 7, WebsocketColorConfigSerializer.INSTANCE, wlrColors
                  );
                  seenMask |= 128;
                  break;
               case 8:
                  levelColors = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 8, WebsocketColorConfigSerializer.INSTANCE, levelColors
                  );
                  seenMask |= 256;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebsocketSkywarsColumns(
         seenMask,
         websocketColorConfig,
         nwLevelColors,
         healthColors,
         winsColors,
         winstreakColors,
         killsColors,
         kdrColors,
         wlrColors,
         levelColors,
         null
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
         WebsocketColorConfigSerializer.INSTANCE,
         WebsocketColorConfigSerializer.INSTANCE,
         WebsocketColorConfigSerializer.INSTANCE,
         WebsocketColorConfigSerializer.INSTANCE,
         WebsocketColorConfigSerializer.INSTANCE,
         WebsocketColorConfigSerializer.INSTANCE,
         WebsocketColorConfigSerializer.INSTANCE,
         WebsocketColorConfigSerializer.INSTANCE,
         WebsocketColorConfigSerializer.INSTANCE
      };
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V.cr", INSTANCE, 9);
      pluginGeneratedSerialDescriptor.addElement("ping_colors", true);
      pluginGeneratedSerialDescriptor.addElement("nw_level_colors", true);
      pluginGeneratedSerialDescriptor.addElement("health_colors", true);
      pluginGeneratedSerialDescriptor.addElement("wins_colors", true);
      pluginGeneratedSerialDescriptor.addElement("winstreak_colors", true);
      pluginGeneratedSerialDescriptor.addElement("kills_colors", true);
      pluginGeneratedSerialDescriptor.addElement("kdr_colors", true);
      pluginGeneratedSerialDescriptor.addElement("wlr_colors", true);
      pluginGeneratedSerialDescriptor.addElement("level_colors", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
