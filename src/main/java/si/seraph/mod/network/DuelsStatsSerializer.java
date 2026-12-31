package si.seraph.mod.network;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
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
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class DuelsStatsSerializer implements GeneratedSerializer<DuelsStats> {
   @NotNull
   public static final DuelsStatsSerializer INSTANCE = new DuelsStatsSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private DuelsStatsSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull DuelsStats value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      DuelsStats.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final DuelsStats deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      Integer currentWinstreak = null;
      int deaths = 0;
      int kills = 0;
      int losses = 0;
      int wins = 0;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         currentWinstreak = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 0, IntSerializer.INSTANCE, currentWinstreak);
         seenMask |= 1;
         deaths = compositeDecoder.decodeIntElement(serialDescriptorx, 1);
         seenMask |= 2;
         kills = compositeDecoder.decodeIntElement(serialDescriptorx, 2);
         seenMask |= 4;
         losses = compositeDecoder.decodeIntElement(serialDescriptorx, 3);
         seenMask |= 8;
         wins = compositeDecoder.decodeIntElement(serialDescriptorx, 4);
         seenMask |= 16;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  currentWinstreak = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 0, IntSerializer.INSTANCE, currentWinstreak);
                  seenMask |= 1;
                  break;
               case 1:
                  deaths = compositeDecoder.decodeIntElement(serialDescriptorx, 1);
                  seenMask |= 2;
                  break;
               case 2:
                  kills = compositeDecoder.decodeIntElement(serialDescriptorx, 2);
                  seenMask |= 4;
                  break;
               case 3:
                  losses = compositeDecoder.decodeIntElement(serialDescriptorx, 3);
                  seenMask |= 8;
                  break;
               case 4:
                  wins = compositeDecoder.decodeIntElement(serialDescriptorx, 4);
                  seenMask |= 16;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new DuelsStats(seenMask, currentWinstreak, deaths, kills, losses, wins, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      return new KSerializer[]{
         BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE),
         IntSerializer.INSTANCE,
         IntSerializer.INSTANCE,
         IntSerializer.INSTANCE,
         IntSerializer.INSTANCE
      };
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V.R.q", INSTANCE, 5);
      pluginGeneratedSerialDescriptor.addElement("current_winstreak", true);
      pluginGeneratedSerialDescriptor.addElement("deaths", true);
      pluginGeneratedSerialDescriptor.addElement("kills", true);
      pluginGeneratedSerialDescriptor.addElement("losses", true);
      pluginGeneratedSerialDescriptor.addElement("wins", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
