package si.seraph.mod.api;

import java.util.List;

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
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class CustomTagResponseSerializer implements GeneratedSerializer<CustomTagResponse> {
   @NotNull
   public static final CustomTagResponseSerializer INSTANCE = new CustomTagResponseSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private CustomTagResponseSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull CustomTagResponse value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      CustomTagResponse.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final CustomTagResponse deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      byte seenMask = 0;
      List tags = null;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      Lazy[] childSerializerCache = CustomTagResponse.getChildSerializerCache();
      if (compositeDecoder.decodeSequentially()) {
         tags = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 0, (DeserializationStrategy<? extends List>)childSerializerCache[0].getValue(), tags);
         seenMask |= 1;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  tags = compositeDecoder.decodeNullableSerializableElement(
                     serialDescriptorx, 0, (DeserializationStrategy<? extends List>)childSerializerCache[0].getValue(), tags
                  );
                  seenMask |= 1;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new CustomTagResponse(seenMask, tags, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      Lazy[] childSerializerCache = CustomTagResponse.getChildSerializerCache();
      return new KSerializer[]{BuiltinSerializersKt.getNullable((KSerializer)childSerializerCache[0].getValue())};
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.I.t", INSTANCE, 1);
      pluginGeneratedSerialDescriptor.addElement("tags", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
