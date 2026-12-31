package si.seraph.mod.network;

import java.time.OffsetDateTime;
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

import si.seraph.mod.api.GuildResponseEnvelope;
import si.seraph.mod.api.GuildResponseEnvelopeSerializer;
import si.seraph.mod.api.SeraphBlacklistData;
import si.seraph.mod.api.SeraphBlacklistDataSerializer;
import si.seraph.mod.api.SeraphPingData;
import si.seraph.mod.api.SeraphPingDataSerializer;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class SeraphDataSerializer implements GeneratedSerializer<SeraphData> {
   @NotNull
   public static final SeraphDataSerializer INSTANCE = new SeraphDataSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private SeraphDataSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull SeraphData value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      SeraphData.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final SeraphData deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      SeraphPingData seraphPingData = null;
      List client = null;
      SeraphHypixelData seraphHypixelData = null;
      GuildResponseEnvelope guildResponseEnvelope = null;
      SeraphBlacklistData seraphBlacklistData = null;
      OffsetDateTime offsetDateTime = null;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      Lazy[] childSerializerCache = SeraphData.getChildSerializerCache();
      if (compositeDecoder.decodeSequentially()) {
         seraphPingData = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 0, SeraphPingDataSerializer.INSTANCE, seraphPingData);
         seenMask |= 1;
         client = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 1, (DeserializationStrategy<? extends List>)childSerializerCache[1].getValue(), client);
         seenMask |= 2;
         seraphHypixelData = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 2, SeraphHypixelDataSerializer.INSTANCE, seraphHypixelData);
         seenMask |= 4;
         guildResponseEnvelope = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 3, GuildResponseEnvelopeSerializer.INSTANCE, guildResponseEnvelope);
         seenMask |= 8;
         seraphBlacklistData = compositeDecoder.decodeNullableSerializableElement(
            serialDescriptorx, 4, SeraphBlacklistDataSerializer.INSTANCE, seraphBlacklistData
         );
         seenMask |= 16;
         offsetDateTime = compositeDecoder.decodeNullableSerializableElement(
            serialDescriptorx, 5, (DeserializationStrategy<? extends OffsetDateTime>)childSerializerCache[5].getValue(), offsetDateTime
         );
         seenMask |= 32;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  seraphPingData = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 0, SeraphPingDataSerializer.INSTANCE, seraphPingData);
                  seenMask |= 1;
                  break;
               case 1:
                  client = compositeDecoder.decodeNullableSerializableElement(
                     serialDescriptorx, 1, (DeserializationStrategy<? extends List>)childSerializerCache[1].getValue(), client
                  );
                  seenMask |= 2;
                  break;
               case 2:
                  seraphHypixelData = compositeDecoder.decodeNullableSerializableElement(
                     serialDescriptorx, 2, SeraphHypixelDataSerializer.INSTANCE, seraphHypixelData
                  );
                  seenMask |= 4;
                  break;
               case 3:
                  guildResponseEnvelope = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 3, GuildResponseEnvelopeSerializer.INSTANCE, guildResponseEnvelope);
                  seenMask |= 8;
                  break;
               case 4:
                  seraphBlacklistData = compositeDecoder.decodeNullableSerializableElement(
                     serialDescriptorx, 4, SeraphBlacklistDataSerializer.INSTANCE, seraphBlacklistData
                  );
                  seenMask |= 16;
                  break;
               case 5:
                  offsetDateTime = compositeDecoder.decodeNullableSerializableElement(
                     serialDescriptorx, 5, (DeserializationStrategy<? extends OffsetDateTime>)childSerializerCache[5].getValue(), offsetDateTime
                  );
                  seenMask |= 32;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new SeraphData(seenMask, seraphPingData, client, seraphHypixelData, guildResponseEnvelope, seraphBlacklistData, offsetDateTime, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      Lazy[] childSerializerCache = SeraphData.getChildSerializerCache();
      return new KSerializer[]{
         BuiltinSerializersKt.getNullable(SeraphPingDataSerializer.INSTANCE),
         BuiltinSerializersKt.getNullable((KSerializer)childSerializerCache[1].getValue()),
         BuiltinSerializersKt.getNullable(SeraphHypixelDataSerializer.INSTANCE),
         BuiltinSerializersKt.getNullable(GuildResponseEnvelopeSerializer.INSTANCE),
         BuiltinSerializersKt.getNullable(SeraphBlacklistDataSerializer.INSTANCE),
         BuiltinSerializersKt.getNullable((KSerializer)childSerializerCache[5].getValue())
      };
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V.R.A", INSTANCE, 6);
      pluginGeneratedSerialDescriptor.addElement("ping", true);
      pluginGeneratedSerialDescriptor.addElement("client", true);
      pluginGeneratedSerialDescriptor.addElement("player", true);
      pluginGeneratedSerialDescriptor.addElement("guild", true);
      pluginGeneratedSerialDescriptor.addElement("blacklist", true);
      pluginGeneratedSerialDescriptor.addElement("updated_at", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
