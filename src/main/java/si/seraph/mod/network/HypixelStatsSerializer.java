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
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class HypixelStatsSerializer implements GeneratedSerializer<HypixelStats> {
   @NotNull
   public static final HypixelStatsSerializer INSTANCE = new HypixelStatsSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private HypixelStatsSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull HypixelStats value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      HypixelStats.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final HypixelStats deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      BedwarsStats bedwarsStats = null;
      DuelsStats duelsStats = null;
      SkywarsStats skywarsStats = null;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         bedwarsStats = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 0, BedwarsStatsSerializer.INSTANCE, bedwarsStats);
         seenMask |= 1;
         duelsStats = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 1, DuelsStatsSerializer.INSTANCE, duelsStats);
         seenMask |= 2;
         skywarsStats = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 2, SkywarsStatsSerializer.INSTANCE, skywarsStats);
         seenMask |= 4;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  bedwarsStats = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 0, BedwarsStatsSerializer.INSTANCE, bedwarsStats);
                  seenMask |= 1;
                  break;
               case 1:
                  duelsStats = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 1, DuelsStatsSerializer.INSTANCE, duelsStats);
                  seenMask |= 2;
                  break;
               case 2:
                  skywarsStats = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 2, SkywarsStatsSerializer.INSTANCE, skywarsStats);
                  seenMask |= 4;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new HypixelStats(seenMask, bedwarsStats, duelsStats, skywarsStats, null);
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
         BuiltinSerializersKt.getNullable(BedwarsStatsSerializer.INSTANCE),
         BuiltinSerializersKt.getNullable(DuelsStatsSerializer.INSTANCE),
         BuiltinSerializersKt.getNullable(SkywarsStatsSerializer.INSTANCE)
      };
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V.R.Yn", INSTANCE, 3);
      pluginGeneratedSerialDescriptor.addElement("Bedwars", true);
      pluginGeneratedSerialDescriptor.addElement("Duels", true);
      pluginGeneratedSerialDescriptor.addElement("SkyWars", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
