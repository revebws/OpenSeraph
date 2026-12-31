package si.seraph.mod.command;

import java.util.UUID;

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
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class NicknamedPlayerSerializer implements GeneratedSerializer<NicknamedPlayer> {
   @NotNull
   public static final NicknamedPlayerSerializer INSTANCE = new NicknamedPlayerSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private NicknamedPlayerSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull NicknamedPlayer value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      NicknamedPlayer.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final NicknamedPlayer deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      UUID uUID = null;
      String playerName = null;
      String nick = null;
      boolean permanent = false;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      Lazy[] childSerializerCache = NicknamedPlayer.getChildSerializerCache();
      if (compositeDecoder.decodeSequentially()) {
         uUID = compositeDecoder.decodeSerializableElement(serialDescriptorx, 0, (DeserializationStrategy<? extends UUID>)childSerializerCache[0].getValue(), uUID);
         seenMask |= 1;
         playerName = compositeDecoder.decodeStringElement(serialDescriptorx, 1);
         seenMask |= 2;
         nick = compositeDecoder.decodeStringElement(serialDescriptorx, 2);
         seenMask |= 4;
         permanent = compositeDecoder.decodeBooleanElement(serialDescriptorx, 3);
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
                  playerName = compositeDecoder.decodeStringElement(serialDescriptorx, 1);
                  seenMask |= 2;
                  break;
               case 2:
                  nick = compositeDecoder.decodeStringElement(serialDescriptorx, 2);
                  seenMask |= 4;
                  break;
               case 3:
                  permanent = compositeDecoder.decodeBooleanElement(serialDescriptorx, 3);
                  seenMask |= 8;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new NicknamedPlayer(seenMask, uUID, playerName, nick, permanent, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      Lazy[] childSerializerCache = NicknamedPlayer.getChildSerializerCache();
      return new KSerializer[]{(KSerializer)childSerializerCache[0].getValue(), StringSerializer.INSTANCE, StringSerializer.INSTANCE, BooleanSerializer.INSTANCE};
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.S.S", INSTANCE, 4);
      pluginGeneratedSerialDescriptor.addElement("playerId", false);
      pluginGeneratedSerialDescriptor.addElement("playerName", false);
      pluginGeneratedSerialDescriptor.addElement("nick", false);
      pluginGeneratedSerialDescriptor.addElement("permanent", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
