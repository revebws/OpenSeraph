package si.seraph.mod.api;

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
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectSerializer;
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class GuildResponseSerializer implements GeneratedSerializer<GuildResponse> {
   @NotNull
   public static final GuildResponseSerializer INSTANCE = new GuildResponseSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private GuildResponseSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull GuildResponse value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      GuildResponse.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final GuildResponse deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      byte seenMask = 0;
      JsonObject jsonObject = null;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         jsonObject = compositeDecoder.decodeSerializableElement(serialDescriptorx, 0, JsonObjectSerializer.INSTANCE, jsonObject);
         seenMask |= 1;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  jsonObject = compositeDecoder.decodeSerializableElement(serialDescriptorx, 0, JsonObjectSerializer.INSTANCE, jsonObject);
                  seenMask |= 1;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new GuildResponse(seenMask, jsonObject, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      return new KSerializer[]{JsonObjectSerializer.INSTANCE};
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.I.e2", INSTANCE, 1);
      pluginGeneratedSerialDescriptor.addElement("guild", false);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
