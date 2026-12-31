package si.seraph.mod.api;

import java.util.List;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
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
public final class SessionListingSerializer implements GeneratedSerializer<SessionListing> {
   @NotNull
   public static final SessionListingSerializer INSTANCE = new SessionListingSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private SessionListingSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull SessionListing value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      SessionListing.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final SessionListing deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      byte seenMask = 0;
      List sessions = null;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      Lazy[] childSerializerCache = SessionListing.getChildSerializerCache();
      if (compositeDecoder.decodeSequentially()) {
         sessions = compositeDecoder.decodeSerializableElement(serialDescriptorx, 0, (DeserializationStrategy<? extends List>)childSerializerCache[0].getValue(), sessions);
         seenMask |= 1;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  sessions = compositeDecoder.decodeSerializableElement(serialDescriptorx, 0, (DeserializationStrategy<? extends List>)childSerializerCache[0].getValue(), sessions);
                  seenMask |= 1;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new SessionListing(seenMask, sessions, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      Lazy[] childSerializerCache = SessionListing.getChildSerializerCache();
      return new KSerializer[]{(KSerializer)childSerializerCache[0].getValue()};
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.I.e0", INSTANCE, 1);
      pluginGeneratedSerialDescriptor.addElement("sessions", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
