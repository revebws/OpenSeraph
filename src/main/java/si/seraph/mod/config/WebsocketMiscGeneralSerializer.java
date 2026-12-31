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
public final class WebsocketMiscGeneralSerializer implements GeneratedSerializer<WebsocketMiscGeneral> {
   @NotNull
   public static final WebsocketMiscGeneralSerializer INSTANCE = new WebsocketMiscGeneralSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private WebsocketMiscGeneralSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull WebsocketMiscGeneral value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebsocketMiscGeneral.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebsocketMiscGeneral deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      WebsocketKeybinds websocketKeybinds = null;
      WebsocketAutotext websocketAutotext = null;
      WebsocketReminders websocketReminders = null;
      WebsocketBedwarsExtras websocketBedwarsExtras = null;
      WebsocketChatExtras websocketChatExtras = null;
      WebsocketReplayExtras websocketReplayExtras = null;
      WebsocketHttpServer websocketHttpServer = null;
      WebsocketClientExtras websocketClientExtras = null;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         websocketKeybinds = compositeDecoder.decodeSerializableElement(serialDescriptorx, 0, WebsocketKeybindsSerializer.INSTANCE, websocketKeybinds);
         seenMask |= 1;
         websocketAutotext = compositeDecoder.decodeSerializableElement(serialDescriptorx, 1, WebsocketAutotextSerializer.INSTANCE, websocketAutotext);
         seenMask |= 2;
         websocketReminders = compositeDecoder.decodeSerializableElement(serialDescriptorx, 2, WebsocketRemindersSerializer.INSTANCE, websocketReminders);
         seenMask |= 4;
         websocketBedwarsExtras = compositeDecoder.decodeSerializableElement(
            serialDescriptorx, 3, WebsocketBedwarsExtrasSerializer.INSTANCE, websocketBedwarsExtras
         );
         seenMask |= 8;
         websocketChatExtras = compositeDecoder.decodeSerializableElement(serialDescriptorx, 4, WebsocketChatExtrasSerializer.INSTANCE, websocketChatExtras);
         seenMask |= 16;
         websocketReplayExtras = compositeDecoder.decodeSerializableElement(
            serialDescriptorx, 5, WebsocketReplayExtrasSerializer.INSTANCE, websocketReplayExtras
         );
         seenMask |= 32;
         websocketHttpServer = compositeDecoder.decodeSerializableElement(serialDescriptorx, 6, WebsocketHttpServerSerializer.INSTANCE, websocketHttpServer);
         seenMask |= 64;
         websocketClientExtras = compositeDecoder.decodeSerializableElement(
            serialDescriptorx, 7, WebsocketClientExtrasSerializer.INSTANCE, websocketClientExtras
         );
         seenMask |= 128;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  websocketKeybinds = compositeDecoder.decodeSerializableElement(serialDescriptorx, 0, WebsocketKeybindsSerializer.INSTANCE, websocketKeybinds);
                  seenMask |= 1;
                  break;
               case 1:
                  websocketAutotext = compositeDecoder.decodeSerializableElement(serialDescriptorx, 1, WebsocketAutotextSerializer.INSTANCE, websocketAutotext);
                  seenMask |= 2;
                  break;
               case 2:
                  websocketReminders = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 2, WebsocketRemindersSerializer.INSTANCE, websocketReminders
                  );
                  seenMask |= 4;
                  break;
               case 3:
                  websocketBedwarsExtras = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 3, WebsocketBedwarsExtrasSerializer.INSTANCE, websocketBedwarsExtras
                  );
                  seenMask |= 8;
                  break;
               case 4:
                  websocketChatExtras = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 4, WebsocketChatExtrasSerializer.INSTANCE, websocketChatExtras
                  );
                  seenMask |= 16;
                  break;
               case 5:
                  websocketReplayExtras = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 5, WebsocketReplayExtrasSerializer.INSTANCE, websocketReplayExtras
                  );
                  seenMask |= 32;
                  break;
               case 6:
                  websocketHttpServer = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 6, WebsocketHttpServerSerializer.INSTANCE, websocketHttpServer
                  );
                  seenMask |= 64;
                  break;
               case 7:
                  websocketClientExtras = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 7, WebsocketClientExtrasSerializer.INSTANCE, websocketClientExtras
                  );
                  seenMask |= 128;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebsocketMiscGeneral(
         seenMask,
         websocketKeybinds,
         websocketAutotext,
         websocketReminders,
         websocketBedwarsExtras,
         websocketChatExtras,
         websocketReplayExtras,
         websocketHttpServer,
         websocketClientExtras,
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
         WebsocketKeybindsSerializer.INSTANCE,
         WebsocketAutotextSerializer.INSTANCE,
         WebsocketRemindersSerializer.INSTANCE,
         WebsocketBedwarsExtrasSerializer.INSTANCE,
         WebsocketChatExtrasSerializer.INSTANCE,
         WebsocketReplayExtrasSerializer.INSTANCE,
         WebsocketHttpServerSerializer.INSTANCE,
         WebsocketClientExtrasSerializer.INSTANCE
      };
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V._B", INSTANCE, 8);
      pluginGeneratedSerialDescriptor.addElement("keybinds", true);
      pluginGeneratedSerialDescriptor.addElement("autotext", true);
      pluginGeneratedSerialDescriptor.addElement("reminders", true);
      pluginGeneratedSerialDescriptor.addElement("bedwars", true);
      pluginGeneratedSerialDescriptor.addElement("chat", true);
      pluginGeneratedSerialDescriptor.addElement("replay", true);
      pluginGeneratedSerialDescriptor.addElement("httpServer", true);
      pluginGeneratedSerialDescriptor.addElement("client", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
