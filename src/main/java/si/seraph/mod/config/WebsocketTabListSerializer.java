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
public final class WebsocketTabListSerializer implements GeneratedSerializer<WebsocketTabList> {
   @NotNull
   public static final WebsocketTabListSerializer INSTANCE = new WebsocketTabListSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private WebsocketTabListSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull WebsocketTabList value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebsocketTabList.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebsocketTabList deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      WebsocketTabListHeader websocketTabListHeader = null;
      WebsocketTabListRows websocketTabListRows = null;
      WebsocketTabListLayout websocketTabListLayout = null;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         websocketTabListHeader = compositeDecoder.decodeSerializableElement(
            serialDescriptorx, 0, WebsocketTabListHeaderSerializer.INSTANCE, websocketTabListHeader
         );
         seenMask |= 1;
         websocketTabListRows = compositeDecoder.decodeSerializableElement(serialDescriptorx, 1, WebsocketTabListRowsSerializer.INSTANCE, websocketTabListRows);
         seenMask |= 2;
         websocketTabListLayout = compositeDecoder.decodeSerializableElement(
            serialDescriptorx, 2, WebsocketTabListLayoutSerializer.INSTANCE, websocketTabListLayout
         );
         seenMask |= 4;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  websocketTabListHeader = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 0, WebsocketTabListHeaderSerializer.INSTANCE, websocketTabListHeader
                  );
                  seenMask |= 1;
                  break;
               case 1:
                  websocketTabListRows = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 1, WebsocketTabListRowsSerializer.INSTANCE, websocketTabListRows
                  );
                  seenMask |= 2;
                  break;
               case 2:
                  websocketTabListLayout = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 2, WebsocketTabListLayoutSerializer.INSTANCE, websocketTabListLayout
                  );
                  seenMask |= 4;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebsocketTabList(seenMask, websocketTabListHeader, websocketTabListRows, websocketTabListLayout, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      return new KSerializer[]{WebsocketTabListHeaderSerializer.INSTANCE, WebsocketTabListRowsSerializer.INSTANCE, WebsocketTabListLayoutSerializer.INSTANCE};
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V.k", INSTANCE, 3);
      pluginGeneratedSerialDescriptor.addElement("header", true);
      pluginGeneratedSerialDescriptor.addElement("rows", true);
      pluginGeneratedSerialDescriptor.addElement("layout", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
