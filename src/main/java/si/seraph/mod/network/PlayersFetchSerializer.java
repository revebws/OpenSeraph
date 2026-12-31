package si.seraph.mod.network;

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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class PlayersFetchSerializer implements GeneratedSerializer<PlayersFetch> {
   @NotNull
   public static final PlayersFetchSerializer INSTANCE = new PlayersFetchSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private PlayersFetchSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull PlayersFetch value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      PlayersFetch.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final PlayersFetch deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      List ids = null;
      boolean dontReply = false;
      List options = null;
      int version = 0;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      Lazy[] childSerializerCache = PlayersFetch.getChildSerializerCache();
      if (compositeDecoder.decodeSequentially()) {
         ids = compositeDecoder.decodeSerializableElement(serialDescriptorx, 0, (DeserializationStrategy<? extends List>)childSerializerCache[0].getValue(), ids);
         seenMask |= 1;
         dontReply = compositeDecoder.decodeBooleanElement(serialDescriptorx, 1);
         seenMask |= 2;
         options = compositeDecoder.decodeSerializableElement(serialDescriptorx, 2, (DeserializationStrategy<? extends List>)childSerializerCache[2].getValue(), options);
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
                  ids = compositeDecoder.decodeSerializableElement(serialDescriptorx, 0, (DeserializationStrategy<? extends List>)childSerializerCache[0].getValue(), ids);
                  seenMask |= 1;
                  break;
               case 1:
                  dontReply = compositeDecoder.decodeBooleanElement(serialDescriptorx, 1);
                  seenMask |= 2;
                  break;
               case 2:
                  options = compositeDecoder.decodeSerializableElement(serialDescriptorx, 2, (DeserializationStrategy<? extends List>)childSerializerCache[2].getValue(), options);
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
      return new PlayersFetch(seenMask, ids, dontReply, options, version, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      Lazy[] childSerializerCache = PlayersFetch.getChildSerializerCache();
      return new KSerializer[]{(KSerializer)childSerializerCache[0].getValue(), BooleanSerializer.INSTANCE, (KSerializer)childSerializerCache[2].getValue(), IntSerializer.INSTANCE};
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("FETCH_PLAYERS", INSTANCE, 4);
      pluginGeneratedSerialDescriptor.addElement("ids", false);
      pluginGeneratedSerialDescriptor.addElement("dont_reply", true);
      pluginGeneratedSerialDescriptor.addElement("options", true);
      pluginGeneratedSerialDescriptor.addElement("version", true);
      pluginGeneratedSerialDescriptor.pushClassAnnotation(new JsonClassDiscriminatorImpl("action"));
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
