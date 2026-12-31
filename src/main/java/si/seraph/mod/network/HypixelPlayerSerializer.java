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
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class HypixelPlayerSerializer implements GeneratedSerializer<HypixelPlayer> {
   @NotNull
   public static final HypixelPlayerSerializer INSTANCE = new HypixelPlayerSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private HypixelPlayerSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull HypixelPlayer value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      HypixelPlayer.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final HypixelPlayer deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      Map achievements = null;
      String monthlyPackageRank = null;
      String monthlyRankColor = null;
      long networkExp = 0L;
      String newPackageRank = null;
      String rankPlusColor = null;
      HypixelStats hypixelStats = null;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      Lazy[] childSerializerCache = HypixelPlayer.getChildSerializerCache();
      if (compositeDecoder.decodeSequentially()) {
         achievements = compositeDecoder.decodeSerializableElement(serialDescriptorx, 0, (DeserializationStrategy<? extends Map>)childSerializerCache[0].getValue(), achievements);
         seenMask |= 1;
         monthlyPackageRank = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 1, StringSerializer.INSTANCE, monthlyPackageRank);
         seenMask |= 2;
         monthlyRankColor = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 2, StringSerializer.INSTANCE, monthlyRankColor);
         seenMask |= 4;
         networkExp = compositeDecoder.decodeLongElement(serialDescriptorx, 3);
         seenMask |= 8;
         newPackageRank = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 4, StringSerializer.INSTANCE, newPackageRank);
         seenMask |= 16;
         rankPlusColor = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 5, StringSerializer.INSTANCE, rankPlusColor);
         seenMask |= 32;
         hypixelStats = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 6, HypixelStatsSerializer.INSTANCE, hypixelStats);
         seenMask |= 64;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  achievements = compositeDecoder.decodeSerializableElement(serialDescriptorx, 0, (DeserializationStrategy<? extends Map>)childSerializerCache[0].getValue(), achievements);
                  seenMask |= 1;
                  break;
               case 1:
                  monthlyPackageRank = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 1, StringSerializer.INSTANCE, monthlyPackageRank);
                  seenMask |= 2;
                  break;
               case 2:
                  monthlyRankColor = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 2, StringSerializer.INSTANCE, monthlyRankColor);
                  seenMask |= 4;
                  break;
               case 3:
                  networkExp = compositeDecoder.decodeLongElement(serialDescriptorx, 3);
                  seenMask |= 8;
                  break;
               case 4:
                  newPackageRank = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 4, StringSerializer.INSTANCE, newPackageRank);
                  seenMask |= 16;
                  break;
               case 5:
                  rankPlusColor = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 5, StringSerializer.INSTANCE, rankPlusColor);
                  seenMask |= 32;
                  break;
               case 6:
                  hypixelStats = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 6, HypixelStatsSerializer.INSTANCE, hypixelStats);
                  seenMask |= 64;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new HypixelPlayer(seenMask, achievements, monthlyPackageRank, monthlyRankColor, networkExp, newPackageRank, rankPlusColor, hypixelStats, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      Lazy[] childSerializerCache = HypixelPlayer.getChildSerializerCache();
      return new KSerializer[]{
         (KSerializer)childSerializerCache[0].getValue(),
         BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE),
         BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE),
         LongSerializer.INSTANCE,
         BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE),
         BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE),
         BuiltinSerializersKt.getNullable(HypixelStatsSerializer.INSTANCE)
      };
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V.R.r", INSTANCE, 7);
      pluginGeneratedSerialDescriptor.addElement("achievements", true);
      pluginGeneratedSerialDescriptor.addElement("monthlyPackageRank", true);
      pluginGeneratedSerialDescriptor.addElement("monthlyRankColor", true);
      pluginGeneratedSerialDescriptor.addElement("networkExp", true);
      pluginGeneratedSerialDescriptor.addElement("newPackageRank", true);
      pluginGeneratedSerialDescriptor.addElement("rankPlusColor", true);
      pluginGeneratedSerialDescriptor.addElement("stats", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
