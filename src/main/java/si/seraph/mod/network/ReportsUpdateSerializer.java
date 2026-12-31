package si.seraph.mod.network;

import java.util.Map;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class ReportsUpdateSerializer implements GeneratedSerializer<ReportsUpdate> {
   @NotNull
   public static final ReportsUpdateSerializer INSTANCE = new ReportsUpdateSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private ReportsUpdateSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull ReportsUpdate value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      ReportsUpdate.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final ReportsUpdate deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      Map payloads = null;
      String error = null;
      boolean retryable = false;
      int version = 0;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      Lazy[] childSerializerCache = ReportsUpdate.getChildSerializerCache();
      if (compositeDecoder.decodeSequentially()) {
         payloads = compositeDecoder.decodeSerializableElement(serialDescriptorx, 0, (DeserializationStrategy<? extends Map>)childSerializerCache[0].getValue(), payloads);
         seenMask |= 1;
         error = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 1, StringSerializer.INSTANCE, error);
         seenMask |= 2;
         retryable = compositeDecoder.decodeBooleanElement(serialDescriptorx, 2);
         seenMask |= 4;
         version = compositeDecoder.decodeIntElement(serialDescriptorx, 3);
         seenMask |= 8;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  payloads = compositeDecoder.decodeSerializableElement(serialDescriptorx, 0, (DeserializationStrategy<? extends Map>)childSerializerCache[0].getValue(), payloads);
                  seenMask |= 1;
                  break;
               case 1:
                  error = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 1, StringSerializer.INSTANCE, error);
                  seenMask |= 2;
                  break;
               case 2:
                  retryable = compositeDecoder.decodeBooleanElement(serialDescriptorx, 2);
                  seenMask |= 4;
                  break;
               case 3:
                  version = compositeDecoder.decodeIntElement(serialDescriptorx, 3);
                  seenMask |= 8;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new ReportsUpdate(seenMask, payloads, error, retryable, version, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      Lazy[] childSerializerCache = ReportsUpdate.getChildSerializerCache();
      return new KSerializer[]{
         (KSerializer)childSerializerCache[0].getValue(), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BooleanSerializer.INSTANCE, IntSerializer.INSTANCE
      };
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("REPORTS_UPDATE", INSTANCE, 4);
      pluginGeneratedSerialDescriptor.addElement("payloads", true);
      pluginGeneratedSerialDescriptor.addElement("error", true);
      pluginGeneratedSerialDescriptor.addElement("retryable", true);
      pluginGeneratedSerialDescriptor.addElement("version", true);
      pluginGeneratedSerialDescriptor.pushClassAnnotation(new JsonClassDiscriminatorImpl("type"));
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
