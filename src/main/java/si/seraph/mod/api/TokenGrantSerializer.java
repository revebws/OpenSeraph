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
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class TokenGrantSerializer implements GeneratedSerializer<TokenGrant> {
   @NotNull
   public static final TokenGrantSerializer INSTANCE = new TokenGrantSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private TokenGrantSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull TokenGrant value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      TokenGrant.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final TokenGrant deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      String accessToken = null;
      String refreshToken = null;
      long expiresIn = 0L;
      String sessionId = null;
      String scope = null;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         accessToken = compositeDecoder.decodeStringElement(serialDescriptorx, 0);
         seenMask |= 1;
         refreshToken = compositeDecoder.decodeStringElement(serialDescriptorx, 1);
         seenMask |= 2;
         expiresIn = compositeDecoder.decodeLongElement(serialDescriptorx, 2);
         seenMask |= 4;
         sessionId = compositeDecoder.decodeStringElement(serialDescriptorx, 3);
         seenMask |= 8;
         scope = compositeDecoder.decodeStringElement(serialDescriptorx, 4);
         seenMask |= 16;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  accessToken = compositeDecoder.decodeStringElement(serialDescriptorx, 0);
                  seenMask |= 1;
                  break;
               case 1:
                  refreshToken = compositeDecoder.decodeStringElement(serialDescriptorx, 1);
                  seenMask |= 2;
                  break;
               case 2:
                  expiresIn = compositeDecoder.decodeLongElement(serialDescriptorx, 2);
                  seenMask |= 4;
                  break;
               case 3:
                  sessionId = compositeDecoder.decodeStringElement(serialDescriptorx, 3);
                  seenMask |= 8;
                  break;
               case 4:
                  scope = compositeDecoder.decodeStringElement(serialDescriptorx, 4);
                  seenMask |= 16;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new TokenGrant(seenMask, accessToken, refreshToken, expiresIn, sessionId, scope, null);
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
         StringSerializer.INSTANCE, StringSerializer.INSTANCE, LongSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE
      };
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.I.em", INSTANCE, 5);
      pluginGeneratedSerialDescriptor.addElement("access_token", false);
      pluginGeneratedSerialDescriptor.addElement("refresh_token", false);
      pluginGeneratedSerialDescriptor.addElement("expires_in", false);
      pluginGeneratedSerialDescriptor.addElement("session_id", true);
      pluginGeneratedSerialDescriptor.addElement("scope", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
