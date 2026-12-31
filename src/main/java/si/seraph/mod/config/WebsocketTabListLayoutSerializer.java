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
public final class WebsocketTabListLayoutSerializer implements GeneratedSerializer<WebsocketTabListLayout> {
   @NotNull
   public static final WebsocketTabListLayoutSerializer INSTANCE = new WebsocketTabListLayoutSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private WebsocketTabListLayoutSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull WebsocketTabListLayout value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebsocketTabListLayout.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebsocketTabListLayout deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      int maxRowsPerColumn = 0;
      int maxColumns = 0;
      int columnGap = 0;
      int rowGap = 0;
      int padding = 0;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         maxRowsPerColumn = compositeDecoder.decodeIntElement(serialDescriptorx, 0);
         seenMask |= 1;
         maxColumns = compositeDecoder.decodeIntElement(serialDescriptorx, 1);
         seenMask |= 2;
         columnGap = compositeDecoder.decodeIntElement(serialDescriptorx, 2);
         seenMask |= 4;
         rowGap = compositeDecoder.decodeIntElement(serialDescriptorx, 3);
         seenMask |= 8;
         padding = compositeDecoder.decodeIntElement(serialDescriptorx, 4);
         seenMask |= 16;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  maxRowsPerColumn = compositeDecoder.decodeIntElement(serialDescriptorx, 0);
                  seenMask |= 1;
                  break;
               case 1:
                  maxColumns = compositeDecoder.decodeIntElement(serialDescriptorx, 1);
                  seenMask |= 2;
                  break;
               case 2:
                  columnGap = compositeDecoder.decodeIntElement(serialDescriptorx, 2);
                  seenMask |= 4;
                  break;
               case 3:
                  rowGap = compositeDecoder.decodeIntElement(serialDescriptorx, 3);
                  seenMask |= 8;
                  break;
               case 4:
                  padding = compositeDecoder.decodeIntElement(serialDescriptorx, 4);
                  seenMask |= 16;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebsocketTabListLayout(seenMask, maxRowsPerColumn, maxColumns, columnGap, rowGap, padding, (SerializationConstructorMarker)null);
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
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V.cO", INSTANCE, 5);
      pluginGeneratedSerialDescriptor.addElement("max_rows_per_column", true);
      pluginGeneratedSerialDescriptor.addElement("max_columns", true);
      pluginGeneratedSerialDescriptor.addElement("column_gap", true);
      pluginGeneratedSerialDescriptor.addElement("row_gap", true);
      pluginGeneratedSerialDescriptor.addElement("padding", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
