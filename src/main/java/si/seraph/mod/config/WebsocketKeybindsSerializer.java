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
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class WebsocketKeybindsSerializer implements GeneratedSerializer<WebsocketKeybinds> {
   @NotNull
   public static final WebsocketKeybindsSerializer INSTANCE = new WebsocketKeybindsSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private WebsocketKeybindsSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull WebsocketKeybinds value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebsocketKeybinds.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebsocketKeybinds deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      int openConfigKeybind = 0;
      int recheckKeybind = 0;
      int clearPlayersKeybind = 0;
      int toggleOverlayKeybind = 0;
      int patKeybind = 0;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         openConfigKeybind = compositeDecoder.decodeIntElement(serialDescriptorx, 0);
         seenMask |= 1;
         recheckKeybind = compositeDecoder.decodeIntElement(serialDescriptorx, 1);
         seenMask |= 2;
         clearPlayersKeybind = compositeDecoder.decodeIntElement(serialDescriptorx, 2);
         seenMask |= 4;
         toggleOverlayKeybind = compositeDecoder.decodeIntElement(serialDescriptorx, 3);
         seenMask |= 8;
         patKeybind = compositeDecoder.decodeIntElement(serialDescriptorx, 4);
         seenMask |= 16;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  openConfigKeybind = compositeDecoder.decodeIntElement(serialDescriptorx, 0);
                  seenMask |= 1;
                  break;
               case 1:
                  recheckKeybind = compositeDecoder.decodeIntElement(serialDescriptorx, 1);
                  seenMask |= 2;
                  break;
               case 2:
                  clearPlayersKeybind = compositeDecoder.decodeIntElement(serialDescriptorx, 2);
                  seenMask |= 4;
                  break;
               case 3:
                  toggleOverlayKeybind = compositeDecoder.decodeIntElement(serialDescriptorx, 3);
                  seenMask |= 8;
                  break;
               case 4:
                  patKeybind = compositeDecoder.decodeIntElement(serialDescriptorx, 4);
                  seenMask |= 16;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebsocketKeybinds(seenMask, openConfigKeybind, recheckKeybind, clearPlayersKeybind, toggleOverlayKeybind, patKeybind, (SerializationConstructorMarker)null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      return new KSerializer[]{IntSerializer.INSTANCE, IntSerializer.INSTANCE, IntSerializer.INSTANCE, IntSerializer.INSTANCE, IntSerializer.INSTANCE};
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V.cz", INSTANCE, 5);
      pluginGeneratedSerialDescriptor.addElement("open_config_keybind", true);
      pluginGeneratedSerialDescriptor.addElement("recheck_keybind", true);
      pluginGeneratedSerialDescriptor.addElement("clear_players_keybind", true);
      pluginGeneratedSerialDescriptor.addElement("toggle_overlay_keybind", true);
      pluginGeneratedSerialDescriptor.addElement("pat_keybind", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
