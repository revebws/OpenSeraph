package si.seraph.mod.api;

import java.util.List;
import java.util.Map;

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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class SeraphBulkBlacklistResponseSerializer implements GeneratedSerializer<SeraphBulkBlacklistResponse> {
   @NotNull
   public static final SeraphBulkBlacklistResponseSerializer INSTANCE = new SeraphBulkBlacklistResponseSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private SeraphBulkBlacklistResponseSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull SeraphBulkBlacklistResponse value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      SeraphBulkBlacklistResponse.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final SeraphBulkBlacklistResponse deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      boolean success = false;
      int code = 0;
      Map results = null;
      List invalid = null;
      long msTime = 0L;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      Lazy[] childSerializerCache = SeraphBulkBlacklistResponse.getChildSerializerCache();
      if (compositeDecoder.decodeSequentially()) {
         success = compositeDecoder.decodeBooleanElement(serialDescriptorx, 0);
         seenMask |= 1;
         code = compositeDecoder.decodeIntElement(serialDescriptorx, 1);
         seenMask |= 2;
         results = compositeDecoder.decodeSerializableElement(serialDescriptorx, 2, (DeserializationStrategy<? extends Map>)childSerializerCache[2].getValue(), results);
         seenMask |= 4;
         invalid = compositeDecoder.decodeSerializableElement(serialDescriptorx, 3, (DeserializationStrategy<? extends List>)childSerializerCache[3].getValue(), invalid);
         seenMask |= 8;
         msTime = compositeDecoder.decodeLongElement(serialDescriptorx, 4);
         seenMask |= 16;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  success = compositeDecoder.decodeBooleanElement(serialDescriptorx, 0);
                  seenMask |= 1;
                  break;
               case 1:
                  code = compositeDecoder.decodeIntElement(serialDescriptorx, 1);
                  seenMask |= 2;
                  break;
               case 2:
                  results = compositeDecoder.decodeSerializableElement(serialDescriptorx, 2, (DeserializationStrategy<? extends Map>)childSerializerCache[2].getValue(), results);
                  seenMask |= 4;
                  break;
               case 3:
                  invalid = compositeDecoder.decodeSerializableElement(serialDescriptorx, 3, (DeserializationStrategy<? extends List>)childSerializerCache[3].getValue(), invalid);
                  seenMask |= 8;
                  break;
               case 4:
                  msTime = compositeDecoder.decodeLongElement(serialDescriptorx, 4);
                  seenMask |= 16;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new SeraphBulkBlacklistResponse(seenMask, success, code, results, invalid, msTime, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      Lazy[] childSerializerCache = SeraphBulkBlacklistResponse.getChildSerializerCache();
      return new KSerializer[]{
         BooleanSerializer.INSTANCE, IntSerializer.INSTANCE, (KSerializer)childSerializerCache[2].getValue(), (KSerializer)childSerializerCache[3].getValue(), LongSerializer.INSTANCE
      };
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.I.eu", INSTANCE, 5);
      pluginGeneratedSerialDescriptor.addElement("success", true);
      pluginGeneratedSerialDescriptor.addElement("code", true);
      pluginGeneratedSerialDescriptor.addElement("results", true);
      pluginGeneratedSerialDescriptor.addElement("invalid", true);
      pluginGeneratedSerialDescriptor.addElement("msTime", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
