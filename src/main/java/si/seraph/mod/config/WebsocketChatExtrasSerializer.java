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
public final class WebsocketChatExtrasSerializer implements GeneratedSerializer<WebsocketChatExtras> {
   @NotNull
   public static final WebsocketChatExtrasSerializer INSTANCE = new WebsocketChatExtrasSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private WebsocketChatExtrasSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull WebsocketChatExtras value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebsocketChatExtras.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebsocketChatExtras deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      String chatPrefix = null;
      boolean cleanChat = false;
      boolean autoWho = false;
      boolean randomizedAutoGg = false;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         chatPrefix = compositeDecoder.decodeStringElement(serialDescriptorx, 0);
         seenMask |= 1;
         cleanChat = compositeDecoder.decodeBooleanElement(serialDescriptorx, 1);
         seenMask |= 2;
         autoWho = compositeDecoder.decodeBooleanElement(serialDescriptorx, 2);
         seenMask |= 4;
         randomizedAutoGg = compositeDecoder.decodeBooleanElement(serialDescriptorx, 3);
         seenMask |= 8;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  chatPrefix = compositeDecoder.decodeStringElement(serialDescriptorx, 0);
                  seenMask |= 1;
                  break;
               case 1:
                  cleanChat = compositeDecoder.decodeBooleanElement(serialDescriptorx, 1);
                  seenMask |= 2;
                  break;
               case 2:
                  autoWho = compositeDecoder.decodeBooleanElement(serialDescriptorx, 2);
                  seenMask |= 4;
                  break;
               case 3:
                  randomizedAutoGg = compositeDecoder.decodeBooleanElement(serialDescriptorx, 3);
                  seenMask |= 8;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebsocketChatExtras(seenMask, chatPrefix, cleanChat, autoWho, randomizedAutoGg, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      return new KSerializer[]{StringSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE};
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V._M", INSTANCE, 4);
      pluginGeneratedSerialDescriptor.addElement("chat_prefix", true);
      pluginGeneratedSerialDescriptor.addElement("clean_chat", true);
      pluginGeneratedSerialDescriptor.addElement("auto_who", true);
      pluginGeneratedSerialDescriptor.addElement("randomized_auto_gg", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
