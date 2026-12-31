package si.seraph.mod.network;

import java.util.UUID;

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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class PlayerPartialUpdateSerializer implements GeneratedSerializer<PlayerPartialUpdate> {
   @NotNull
   public static final PlayerPartialUpdateSerializer INSTANCE = new PlayerPartialUpdateSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private PlayerPartialUpdateSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull PlayerPartialUpdate value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      PlayerPartialUpdate.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final PlayerPartialUpdate deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      UUID uUID = null;
      SeraphData seraphData = null;
      String error = null;
      int version = 0;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      Lazy[] childSerializerCache = PlayerPartialUpdate.getChildSerializerCache();
      if (compositeDecoder.decodeSequentially()) {
         uUID = compositeDecoder.decodeSerializableElement(serialDescriptorx, 0, (DeserializationStrategy<? extends UUID>)childSerializerCache[0].getValue(), uUID);
         seenMask |= 1;
         seraphData = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 1, SeraphDataSerializer.INSTANCE, seraphData);
         seenMask |= 2;
         error = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 2, StringSerializer.INSTANCE, error);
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
                  uUID = compositeDecoder.decodeSerializableElement(serialDescriptorx, 0, (DeserializationStrategy<? extends UUID>)childSerializerCache[0].getValue(), uUID);
                  seenMask |= 1;
                  break;
               case 1:
                  seraphData = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 1, SeraphDataSerializer.INSTANCE, seraphData);
                  seenMask |= 2;
                  break;
               case 2:
                  error = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 2, StringSerializer.INSTANCE, error);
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
      return new PlayerPartialUpdate(seenMask, uUID, seraphData, error, version, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      Lazy[] childSerializerCache = PlayerPartialUpdate.getChildSerializerCache();
      return new KSerializer[]{
         (KSerializer)childSerializerCache[0].getValue(),
         BuiltinSerializersKt.getNullable(SeraphDataSerializer.INSTANCE),
         BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE),
         IntSerializer.INSTANCE
      };
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("PARTIAL_PLAYER_UPDATE", INSTANCE, 4);
      pluginGeneratedSerialDescriptor.addElement("id", false);
      pluginGeneratedSerialDescriptor.addElement("payload", true);
      pluginGeneratedSerialDescriptor.addElement("error", true);
      pluginGeneratedSerialDescriptor.addElement("version", true);
      pluginGeneratedSerialDescriptor.pushClassAnnotation(new JsonClassDiscriminatorImpl("type"));
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
