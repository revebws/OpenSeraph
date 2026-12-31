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
public final class BedwarsStatsSerializer implements GeneratedSerializer<BedwarsStats> {
   @NotNull
   public static final BedwarsStatsSerializer INSTANCE = new BedwarsStatsSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private BedwarsStatsSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull BedwarsStats value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      BedwarsStats.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final BedwarsStats deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      int bedsBroken = 0;
      int bedsLost = 0;
      int deaths = 0;
      int finalDeaths = 0;
      int finalKills = 0;
      int kills = 0;
      int losses = 0;
      int wins = 0;
      Integer winstreak = null;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         bedsBroken = compositeDecoder.decodeIntElement(serialDescriptorx, 0);
         seenMask |= 1;
         bedsLost = compositeDecoder.decodeIntElement(serialDescriptorx, 1);
         seenMask |= 2;
         deaths = compositeDecoder.decodeIntElement(serialDescriptorx, 2);
         seenMask |= 4;
         finalDeaths = compositeDecoder.decodeIntElement(serialDescriptorx, 3);
         seenMask |= 8;
         finalKills = compositeDecoder.decodeIntElement(serialDescriptorx, 4);
         seenMask |= 16;
         kills = compositeDecoder.decodeIntElement(serialDescriptorx, 5);
         seenMask |= 32;
         losses = compositeDecoder.decodeIntElement(serialDescriptorx, 6);
         seenMask |= 64;
         wins = compositeDecoder.decodeIntElement(serialDescriptorx, 7);
         seenMask |= 128;
         winstreak = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 8, IntSerializer.INSTANCE, winstreak);
         seenMask |= 256;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  bedsBroken = compositeDecoder.decodeIntElement(serialDescriptorx, 0);
                  seenMask |= 1;
                  break;
               case 1:
                  bedsLost = compositeDecoder.decodeIntElement(serialDescriptorx, 1);
                  seenMask |= 2;
                  break;
               case 2:
                  deaths = compositeDecoder.decodeIntElement(serialDescriptorx, 2);
                  seenMask |= 4;
                  break;
               case 3:
                  finalDeaths = compositeDecoder.decodeIntElement(serialDescriptorx, 3);
                  seenMask |= 8;
                  break;
               case 4:
                  finalKills = compositeDecoder.decodeIntElement(serialDescriptorx, 4);
                  seenMask |= 16;
                  break;
               case 5:
                  kills = compositeDecoder.decodeIntElement(serialDescriptorx, 5);
                  seenMask |= 32;
                  break;
               case 6:
                  losses = compositeDecoder.decodeIntElement(serialDescriptorx, 6);
                  seenMask |= 64;
                  break;
               case 7:
                  wins = compositeDecoder.decodeIntElement(serialDescriptorx, 7);
                  seenMask |= 128;
                  break;
               case 8:
                  winstreak = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 8, IntSerializer.INSTANCE, winstreak);
                  seenMask |= 256;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new BedwarsStats(seenMask, bedsBroken, bedsLost, deaths, finalDeaths, finalKills, kills, losses, wins, winstreak, null);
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
         IntSerializer.INSTANCE,
         IntSerializer.INSTANCE,
         IntSerializer.INSTANCE,
         IntSerializer.INSTANCE,
         IntSerializer.INSTANCE,
         IntSerializer.INSTANCE,
         IntSerializer.INSTANCE,
         IntSerializer.INSTANCE,
         BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE)
      };
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V.R.p", INSTANCE, 9);
      pluginGeneratedSerialDescriptor.addElement("beds_broken_bedwars", true);
      pluginGeneratedSerialDescriptor.addElement("beds_lost_bedwars", true);
      pluginGeneratedSerialDescriptor.addElement("deaths_bedwars", true);
      pluginGeneratedSerialDescriptor.addElement("final_deaths_bedwars", true);
      pluginGeneratedSerialDescriptor.addElement("final_kills_bedwars", true);
      pluginGeneratedSerialDescriptor.addElement("kills_bedwars", true);
      pluginGeneratedSerialDescriptor.addElement("losses_bedwars", true);
      pluginGeneratedSerialDescriptor.addElement("wins_bedwars", true);
      pluginGeneratedSerialDescriptor.addElement("winstreak", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
