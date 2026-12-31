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
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class WebsocketTabListRowsSerializer implements GeneratedSerializer<WebsocketTabListRows> {
   @NotNull
   public static final WebsocketTabListRowsSerializer INSTANCE = new WebsocketTabListRowsSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private WebsocketTabListRowsSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull WebsocketTabListRows value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebsocketTabListRows.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebsocketTabListRows deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      boolean showPlayerHeads = false;
      boolean showPingBars = false;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         showPlayerHeads = compositeDecoder.decodeBooleanElement(serialDescriptorx, 0);
         seenMask |= 1;
         showPingBars = compositeDecoder.decodeBooleanElement(serialDescriptorx, 1);
         seenMask |= 2;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  showPlayerHeads = compositeDecoder.decodeBooleanElement(serialDescriptorx, 0);
                  seenMask |= 1;
                  break;
               case 1:
                  showPingBars = compositeDecoder.decodeBooleanElement(serialDescriptorx, 1);
                  seenMask |= 2;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebsocketTabListRows(seenMask, showPlayerHeads, showPingBars, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      return new KSerializer[]{BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE};
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V._h", INSTANCE, 2);
      pluginGeneratedSerialDescriptor.addElement("show_player_heads", true);
      pluginGeneratedSerialDescriptor.addElement("show_ping_bars", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
