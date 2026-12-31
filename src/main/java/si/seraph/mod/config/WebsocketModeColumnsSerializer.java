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
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class WebsocketModeColumnsSerializer implements GeneratedSerializer<WebsocketModeColumns> {
   @NotNull
   public static final WebsocketModeColumnsSerializer INSTANCE = new WebsocketModeColumnsSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private WebsocketModeColumnsSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull WebsocketModeColumns value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebsocketModeColumns.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebsocketModeColumns deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      WebsocketColumnsGroup websocketColumnsGroup = null;
      WebsocketColumnsGroup sw = null;
      WebsocketColumnsGroup duels = null;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      Lazy[] childSerializerCache = WebsocketModeColumns.getChildSerializerCache();
      if (compositeDecoder.decodeSequentially()) {
         websocketColumnsGroup = compositeDecoder.decodeSerializableElement(
            serialDescriptorx, 0, (DeserializationStrategy<? extends WebsocketColumnsGroup>)childSerializerCache[0].getValue(), websocketColumnsGroup
         );
         seenMask |= 1;
         sw = compositeDecoder.decodeSerializableElement(
            serialDescriptorx, 1, (DeserializationStrategy<? extends WebsocketColumnsGroup>)childSerializerCache[1].getValue(), sw
         );
         seenMask |= 2;
         duels = compositeDecoder.decodeSerializableElement(
            serialDescriptorx, 2, (DeserializationStrategy<? extends WebsocketColumnsGroup>)childSerializerCache[2].getValue(), duels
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
                  websocketColumnsGroup = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 0, (DeserializationStrategy<? extends WebsocketColumnsGroup>)childSerializerCache[0].getValue(), websocketColumnsGroup
                  );
                  seenMask |= 1;
                  break;
               case 1:
                  sw = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 1, (DeserializationStrategy<? extends WebsocketColumnsGroup>)childSerializerCache[1].getValue(), sw
                  );
                  seenMask |= 2;
                  break;
               case 2:
                  duels = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 2, (DeserializationStrategy<? extends WebsocketColumnsGroup>)childSerializerCache[2].getValue(), duels
                  );
                  seenMask |= 4;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebsocketModeColumns(seenMask, websocketColumnsGroup, sw, duels, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      Lazy[] childSerializerCache = WebsocketModeColumns.getChildSerializerCache();
      return new KSerializer[]{(KSerializer)childSerializerCache[0].getValue(), (KSerializer)childSerializerCache[1].getValue(), (KSerializer)childSerializerCache[2].getValue()};
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V._w", INSTANCE, 3);
      pluginGeneratedSerialDescriptor.addElement("bw", true);
      pluginGeneratedSerialDescriptor.addElement("sw", true);
      pluginGeneratedSerialDescriptor.addElement("duels", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
