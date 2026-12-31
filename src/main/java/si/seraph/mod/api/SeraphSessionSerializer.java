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
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class SeraphSessionSerializer implements GeneratedSerializer<SeraphSession> {
   @NotNull
   public static final SeraphSessionSerializer INSTANCE = new SeraphSessionSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private SeraphSessionSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull SeraphSession value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      SeraphSession.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final SeraphSession deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      int version = 0;
      String clientId = null;
      String refreshToken = null;
      String sessionId = null;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         version = compositeDecoder.decodeIntElement(serialDescriptorx, 0);
         seenMask |= 1;
         clientId = compositeDecoder.decodeStringElement(serialDescriptorx, 1);
         seenMask |= 2;
         refreshToken = compositeDecoder.decodeStringElement(serialDescriptorx, 2);
         seenMask |= 4;
         sessionId = compositeDecoder.decodeStringElement(serialDescriptorx, 3);
         seenMask |= 8;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  version = compositeDecoder.decodeIntElement(serialDescriptorx, 0);
                  seenMask |= 1;
                  break;
               case 1:
                  clientId = compositeDecoder.decodeStringElement(serialDescriptorx, 1);
                  seenMask |= 2;
                  break;
               case 2:
                  refreshToken = compositeDecoder.decodeStringElement(serialDescriptorx, 2);
                  seenMask |= 4;
                  break;
               case 3:
                  sessionId = compositeDecoder.decodeStringElement(serialDescriptorx, 3);
                  seenMask |= 8;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new SeraphSession(seenMask, version, clientId, refreshToken, sessionId, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      return new KSerializer[]{IntSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE};
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.I.V", INSTANCE, 4);
      pluginGeneratedSerialDescriptor.addElement("version", true);
      pluginGeneratedSerialDescriptor.addElement("client_id", true);
      pluginGeneratedSerialDescriptor.addElement("refresh_token", true);
      pluginGeneratedSerialDescriptor.addElement("session_id", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
