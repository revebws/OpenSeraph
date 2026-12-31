package si.seraph.mod.config;

import java.util.List;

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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class WebsocketAutotextSerializer implements GeneratedSerializer<WebsocketAutotext> {
   @NotNull
   public static final WebsocketAutotextSerializer INSTANCE = new WebsocketAutotextSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private WebsocketAutotextSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull WebsocketAutotext value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebsocketAutotext.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebsocketAutotext deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      boolean autotextEnabled = false;
      boolean autotextHypixelOnly = false;
      List autotextEntries = null;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      Lazy[] childSerializerCache = WebsocketAutotext.getChildSerializerCache();
      if (compositeDecoder.decodeSequentially()) {
         autotextEnabled = compositeDecoder.decodeBooleanElement(serialDescriptorx, 0);
         seenMask |= 1;
         autotextHypixelOnly = compositeDecoder.decodeBooleanElement(serialDescriptorx, 1);
         seenMask |= 2;
         autotextEntries = compositeDecoder.decodeSerializableElement(serialDescriptorx, 2, (DeserializationStrategy<? extends List>)childSerializerCache[2].getValue(), autotextEntries);
         seenMask |= 4;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  autotextEnabled = compositeDecoder.decodeBooleanElement(serialDescriptorx, 0);
                  seenMask |= 1;
                  break;
               case 1:
                  autotextHypixelOnly = compositeDecoder.decodeBooleanElement(serialDescriptorx, 1);
                  seenMask |= 2;
                  break;
               case 2:
                  autotextEntries = compositeDecoder.decodeSerializableElement(serialDescriptorx, 2, (DeserializationStrategy<? extends List>)childSerializerCache[2].getValue(), autotextEntries);
                  seenMask |= 4;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebsocketAutotext(seenMask, autotextEnabled, autotextHypixelOnly, autotextEntries, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      Lazy[] childSerializerCache = WebsocketAutotext.getChildSerializerCache();
      return new KSerializer[]{BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, (KSerializer)childSerializerCache[2].getValue()};
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V.cX", INSTANCE, 3);
      pluginGeneratedSerialDescriptor.addElement("autotext_enabled", true);
      pluginGeneratedSerialDescriptor.addElement("autotext_hypixel_only", true);
      pluginGeneratedSerialDescriptor.addElement("autotext_entries", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
