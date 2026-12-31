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
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class SkywarsStatsSerializer implements GeneratedSerializer<SkywarsStats> {
   @NotNull
   public static final SkywarsStatsSerializer INSTANCE = new SkywarsStatsSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private SkywarsStatsSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull SkywarsStats value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      SkywarsStats.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final SkywarsStats deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      int deaths = 0;
      int kills = 0;
      String levelFormattedWithBrackets = null;
      int losses = 0;
      float skywarsExperience = 0.0F;
      int wins = 0;
      Integer winstreak = null;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         deaths = compositeDecoder.decodeIntElement(serialDescriptorx, 0);
         seenMask |= 1;
         kills = compositeDecoder.decodeIntElement(serialDescriptorx, 1);
         seenMask |= 2;
         levelFormattedWithBrackets = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 2, StringSerializer.INSTANCE, levelFormattedWithBrackets);
         seenMask |= 4;
         losses = compositeDecoder.decodeIntElement(serialDescriptorx, 3);
         seenMask |= 8;
         skywarsExperience = compositeDecoder.decodeFloatElement(serialDescriptorx, 4);
         seenMask |= 16;
         wins = compositeDecoder.decodeIntElement(serialDescriptorx, 5);
         seenMask |= 32;
         winstreak = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 6, IntSerializer.INSTANCE, winstreak);
         seenMask |= 64;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  deaths = compositeDecoder.decodeIntElement(serialDescriptorx, 0);
                  seenMask |= 1;
                  break;
               case 1:
                  kills = compositeDecoder.decodeIntElement(serialDescriptorx, 1);
                  seenMask |= 2;
                  break;
               case 2:
                  levelFormattedWithBrackets = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 2, StringSerializer.INSTANCE, levelFormattedWithBrackets);
                  seenMask |= 4;
                  break;
               case 3:
                  losses = compositeDecoder.decodeIntElement(serialDescriptorx, 3);
                  seenMask |= 8;
                  break;
               case 4:
                  skywarsExperience = compositeDecoder.decodeFloatElement(serialDescriptorx, 4);
                  seenMask |= 16;
                  break;
               case 5:
                  wins = compositeDecoder.decodeIntElement(serialDescriptorx, 5);
                  seenMask |= 32;
                  break;
               case 6:
                  winstreak = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 6, IntSerializer.INSTANCE, winstreak);
                  seenMask |= 64;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new SkywarsStats(seenMask, deaths, kills, levelFormattedWithBrackets, losses, skywarsExperience, wins, winstreak, null);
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
         BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE),
         IntSerializer.INSTANCE,
         FloatSerializer.INSTANCE,
         IntSerializer.INSTANCE,
         BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE)
      };
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V.R.Y4", INSTANCE, 7);
      pluginGeneratedSerialDescriptor.addElement("deaths", true);
      pluginGeneratedSerialDescriptor.addElement("kills", true);
      pluginGeneratedSerialDescriptor.addElement("levelFormattedWithBrackets", true);
      pluginGeneratedSerialDescriptor.addElement("losses", true);
      pluginGeneratedSerialDescriptor.addElement("skywars_experience", true);
      pluginGeneratedSerialDescriptor.addElement("wins", true);
      pluginGeneratedSerialDescriptor.addElement("winstreak", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
