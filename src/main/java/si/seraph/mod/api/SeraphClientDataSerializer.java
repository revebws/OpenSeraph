package si.seraph.mod.api;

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
public final class SeraphClientDataSerializer implements GeneratedSerializer<SeraphClientData> {
   @NotNull
   public static final SeraphClientDataSerializer INSTANCE = new SeraphClientDataSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private SeraphClientDataSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull SeraphClientData value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      SeraphClientData.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final SeraphClientData deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      SeraphClientType seraphClientType = null;
      ClientData clientData = null;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      Lazy[] childSerializerCache = SeraphClientData.getChildSerializerCache();
      if (compositeDecoder.decodeSequentially()) {
         seraphClientType = compositeDecoder.decodeSerializableElement(
            serialDescriptorx, 0, (DeserializationStrategy<? extends SeraphClientType>)childSerializerCache[0].getValue(), seraphClientType
         );
         seenMask |= 1;
         clientData = compositeDecoder.decodeSerializableElement(serialDescriptorx, 1, ClientDataSerializer.INSTANCE, clientData);
         seenMask |= 2;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  seraphClientType = compositeDecoder.decodeSerializableElement(
                     serialDescriptorx, 0, (DeserializationStrategy<? extends SeraphClientType>)childSerializerCache[0].getValue(), seraphClientType
                  );
                  seenMask |= 1;
                  break;
               case 1:
                  clientData = compositeDecoder.decodeSerializableElement(serialDescriptorx, 1, ClientDataSerializer.INSTANCE, clientData);
                  seenMask |= 2;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new SeraphClientData(seenMask, seraphClientType, clientData, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      Lazy[] childSerializerCache = SeraphClientData.getChildSerializerCache();
      return new KSerializer[]{(KSerializer)childSerializerCache[0].getValue(), ClientDataSerializer.INSTANCE};
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.I.ez", INSTANCE, 2);
      pluginGeneratedSerialDescriptor.addElement("clientId", false);
      pluginGeneratedSerialDescriptor.addElement("data", false);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
