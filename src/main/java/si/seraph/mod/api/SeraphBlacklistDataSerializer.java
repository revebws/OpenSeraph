package si.seraph.mod.api;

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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class SeraphBlacklistDataSerializer implements GeneratedSerializer<SeraphBlacklistData> {
   @NotNull
   public static final SeraphBlacklistDataSerializer INSTANCE = new SeraphBlacklistDataSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private SeraphBlacklistDataSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull SeraphBlacklistData value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      SeraphBlacklistData.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final SeraphBlacklistData deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      UUID uUID = null;
      long timeadded = 0L;
      Long lastUpdate = null;
      String reportBy = null;
      String reason = null;
      String reportType = null;
      String clip = null;
      String updatedReportBy = null;
      Long updatedAt = null;
      String updatedReportReason = null;
      boolean verified = false;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      Lazy[] childSerializerCache = SeraphBlacklistData.getChildSerializerCache();
      if (compositeDecoder.decodeSequentially()) {
         uUID = compositeDecoder.decodeSerializableElement(serialDescriptorx, 0, (DeserializationStrategy<? extends UUID>)childSerializerCache[0].getValue(), uUID);
         seenMask |= 1;
         timeadded = compositeDecoder.decodeSerializableElement(serialDescriptorx, 1, (DeserializationStrategy<? extends Long>)childSerializerCache[1].getValue(), timeadded).longValue();
         seenMask |= 2;
         lastUpdate = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 2, (DeserializationStrategy<? extends Long>)childSerializerCache[2].getValue(), lastUpdate);
         seenMask |= 4;
         reportBy = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 3, StringSerializer.INSTANCE, reportBy);
         seenMask |= 8;
         reason = compositeDecoder.decodeStringElement(serialDescriptorx, 4);
         seenMask |= 16;
         reportType = compositeDecoder.decodeStringElement(serialDescriptorx, 5);
         seenMask |= 32;
         clip = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 6, StringSerializer.INSTANCE, clip);
         seenMask |= 64;
         updatedReportBy = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 7, StringSerializer.INSTANCE, updatedReportBy);
         seenMask |= 128;
         updatedAt = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 8, (DeserializationStrategy<? extends Long>)childSerializerCache[8].getValue(), updatedAt);
         seenMask |= 256;
         updatedReportReason = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 9, StringSerializer.INSTANCE, updatedReportReason);
         seenMask |= 512;
         verified = compositeDecoder.decodeBooleanElement(serialDescriptorx, 10);
         seenMask |= 1024;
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
                  timeadded = compositeDecoder.decodeSerializableElement(serialDescriptorx, 1, (DeserializationStrategy<? extends Long>)childSerializerCache[1].getValue(), timeadded)
                     .longValue();
                  seenMask |= 2;
                  break;
               case 2:
                  lastUpdate = compositeDecoder.decodeNullableSerializableElement(
                     serialDescriptorx, 2, (DeserializationStrategy<? extends Long>)childSerializerCache[2].getValue(), lastUpdate
                  );
                  seenMask |= 4;
                  break;
               case 3:
                  reportBy = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 3, StringSerializer.INSTANCE, reportBy);
                  seenMask |= 8;
                  break;
               case 4:
                  reason = compositeDecoder.decodeStringElement(serialDescriptorx, 4);
                  seenMask |= 16;
                  break;
               case 5:
                  reportType = compositeDecoder.decodeStringElement(serialDescriptorx, 5);
                  seenMask |= 32;
                  break;
               case 6:
                  clip = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 6, StringSerializer.INSTANCE, clip);
                  seenMask |= 64;
                  break;
               case 7:
                  updatedReportBy = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 7, StringSerializer.INSTANCE, updatedReportBy);
                  seenMask |= 128;
                  break;
               case 8:
                  updatedAt = compositeDecoder.decodeNullableSerializableElement(
                     serialDescriptorx, 8, (DeserializationStrategy<? extends Long>)childSerializerCache[8].getValue(), updatedAt
                  );
                  seenMask |= 256;
                  break;
               case 9:
                  updatedReportReason = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 9, StringSerializer.INSTANCE, updatedReportReason);
                  seenMask |= 512;
                  break;
               case 10:
                  verified = compositeDecoder.decodeBooleanElement(serialDescriptorx, 10);
                  seenMask |= 1024;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new SeraphBlacklistData(seenMask, uUID, timeadded, lastUpdate, reportBy, reason, reportType, clip, updatedReportBy, updatedAt, updatedReportReason, verified, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      Lazy[] childSerializerCache = SeraphBlacklistData.getChildSerializerCache();
      return new KSerializer[]{
         (KSerializer)childSerializerCache[0].getValue(),
         (KSerializer)childSerializerCache[1].getValue(),
         BuiltinSerializersKt.getNullable((KSerializer)childSerializerCache[2].getValue()),
         BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE),
         StringSerializer.INSTANCE,
         StringSerializer.INSTANCE,
         BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE),
         BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE),
         BuiltinSerializersKt.getNullable((KSerializer)childSerializerCache[8].getValue()),
         BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE),
         BooleanSerializer.INSTANCE
      };
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.I.m", INSTANCE, 11);
      pluginGeneratedSerialDescriptor.addElement("player_uuid", false);
      pluginGeneratedSerialDescriptor.addElement("timeadded", false);
      pluginGeneratedSerialDescriptor.addElement("last_update", true);
      pluginGeneratedSerialDescriptor.addElement("first_report", true);
      pluginGeneratedSerialDescriptor.addElement("reason", false);
      pluginGeneratedSerialDescriptor.addElement("report_type", false);
      pluginGeneratedSerialDescriptor.addElement("clip", true);
      pluginGeneratedSerialDescriptor.addElement("updated_report_by", true);
      pluginGeneratedSerialDescriptor.addElement("updated_at", true);
      pluginGeneratedSerialDescriptor.addElement("updated_report_reason", true);
      pluginGeneratedSerialDescriptor.addElement("verified", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
