package si.seraph.mod.api;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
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
public final class SeraphAccountDataSerializer implements GeneratedSerializer<SeraphAccountData> {
   @NotNull
   public static final SeraphAccountDataSerializer INSTANCE = new SeraphAccountDataSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private SeraphAccountDataSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull SeraphAccountData value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      SeraphAccountData.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final SeraphAccountData deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      String owner = null;
      String discordId = null;
      String apiKey = null;
      String keyType = null;
      boolean isEnabled = false;
      String hypixelApiKey = null;
      String manageUrl = null;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         owner = compositeDecoder.decodeStringElement(serialDescriptorx, 0);
         seenMask |= 1;
         discordId = compositeDecoder.decodeStringElement(serialDescriptorx, 1);
         seenMask |= 2;
         apiKey = compositeDecoder.decodeStringElement(serialDescriptorx, 2);
         seenMask |= 4;
         keyType = compositeDecoder.decodeStringElement(serialDescriptorx, 3);
         seenMask |= 8;
         isEnabled = compositeDecoder.decodeBooleanElement(serialDescriptorx, 4);
         seenMask |= 16;
         hypixelApiKey = compositeDecoder.decodeStringElement(serialDescriptorx, 5);
         seenMask |= 32;
         manageUrl = compositeDecoder.decodeStringElement(serialDescriptorx, 6);
         seenMask |= 64;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  owner = compositeDecoder.decodeStringElement(serialDescriptorx, 0);
                  seenMask |= 1;
                  break;
               case 1:
                  discordId = compositeDecoder.decodeStringElement(serialDescriptorx, 1);
                  seenMask |= 2;
                  break;
               case 2:
                  apiKey = compositeDecoder.decodeStringElement(serialDescriptorx, 2);
                  seenMask |= 4;
                  break;
               case 3:
                  keyType = compositeDecoder.decodeStringElement(serialDescriptorx, 3);
                  seenMask |= 8;
                  break;
               case 4:
                  isEnabled = compositeDecoder.decodeBooleanElement(serialDescriptorx, 4);
                  seenMask |= 16;
                  break;
               case 5:
                  hypixelApiKey = compositeDecoder.decodeStringElement(serialDescriptorx, 5);
                  seenMask |= 32;
                  break;
               case 6:
                  manageUrl = compositeDecoder.decodeStringElement(serialDescriptorx, 6);
                  seenMask |= 64;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new SeraphAccountData(seenMask, owner, discordId, apiKey, keyType, isEnabled, hypixelApiKey, manageUrl, null);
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
         StringSerializer.INSTANCE,
         StringSerializer.INSTANCE,
         StringSerializer.INSTANCE,
         StringSerializer.INSTANCE,
         BooleanSerializer.INSTANCE,
         StringSerializer.INSTANCE,
         StringSerializer.INSTANCE
      };
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.I.o", INSTANCE, 7);
      pluginGeneratedSerialDescriptor.addElement("owner", true);
      pluginGeneratedSerialDescriptor.addElement("discord_id", true);
      pluginGeneratedSerialDescriptor.addElement("api_key", true);
      pluginGeneratedSerialDescriptor.addElement("key_type", true);
      pluginGeneratedSerialDescriptor.addElement("is_enabled", true);
      pluginGeneratedSerialDescriptor.addElement("hypixel_api_key", true);
      pluginGeneratedSerialDescriptor.addElement("manage_url", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
