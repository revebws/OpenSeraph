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
public final class DeviceAuthorisationSerializer implements GeneratedSerializer<DeviceAuthorisation> {
   @NotNull
   public static final DeviceAuthorisationSerializer INSTANCE = new DeviceAuthorisationSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private DeviceAuthorisationSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull DeviceAuthorisation value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      DeviceAuthorisation.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final DeviceAuthorisation deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      String deviceCode = null;
      String userCode = null;
      String verificationUri = null;
      String verificationUriComplete = null;
      long expiresIn = 0L;
      long interval = 0L;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         deviceCode = compositeDecoder.decodeStringElement(serialDescriptorx, 0);
         seenMask |= 1;
         userCode = compositeDecoder.decodeStringElement(serialDescriptorx, 1);
         seenMask |= 2;
         verificationUri = compositeDecoder.decodeStringElement(serialDescriptorx, 2);
         seenMask |= 4;
         verificationUriComplete = compositeDecoder.decodeStringElement(serialDescriptorx, 3);
         seenMask |= 8;
         expiresIn = compositeDecoder.decodeLongElement(serialDescriptorx, 4);
         seenMask |= 16;
         interval = compositeDecoder.decodeLongElement(serialDescriptorx, 5);
         seenMask |= 32;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  deviceCode = compositeDecoder.decodeStringElement(serialDescriptorx, 0);
                  seenMask |= 1;
                  break;
               case 1:
                  userCode = compositeDecoder.decodeStringElement(serialDescriptorx, 1);
                  seenMask |= 2;
                  break;
               case 2:
                  verificationUri = compositeDecoder.decodeStringElement(serialDescriptorx, 2);
                  seenMask |= 4;
                  break;
               case 3:
                  verificationUriComplete = compositeDecoder.decodeStringElement(serialDescriptorx, 3);
                  seenMask |= 8;
                  break;
               case 4:
                  expiresIn = compositeDecoder.decodeLongElement(serialDescriptorx, 4);
                  seenMask |= 16;
                  break;
               case 5:
                  interval = compositeDecoder.decodeLongElement(serialDescriptorx, 5);
                  seenMask |= 32;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new DeviceAuthorisation(seenMask, deviceCode, userCode, verificationUri, verificationUriComplete, expiresIn, interval, null);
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
         LongSerializer.INSTANCE,
         LongSerializer.INSTANCE
      };
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.I.g", INSTANCE, 6);
      pluginGeneratedSerialDescriptor.addElement("device_code", false);
      pluginGeneratedSerialDescriptor.addElement("user_code", false);
      pluginGeneratedSerialDescriptor.addElement("verification_uri", false);
      pluginGeneratedSerialDescriptor.addElement("verification_uri_complete", true);
      pluginGeneratedSerialDescriptor.addElement("expires_in", false);
      pluginGeneratedSerialDescriptor.addElement("interval", false);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
