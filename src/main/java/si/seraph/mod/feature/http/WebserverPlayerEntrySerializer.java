package si.seraph.mod.feature.http;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.uuid.Uuid;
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
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.internal.UuidSerializer;
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class WebserverPlayerEntrySerializer implements GeneratedSerializer<WebserverPlayerEntry> {
   @NotNull
   public static final WebserverPlayerEntrySerializer INSTANCE = new WebserverPlayerEntrySerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private WebserverPlayerEntrySerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull WebserverPlayerEntry value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebserverPlayerEntry.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebserverPlayerEntry deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      Uuid uuid = null;
      String name = null;
      String displayName = null;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         uuid = compositeDecoder.decodeSerializableElement(serialDescriptorx, 0, UuidSerializer.INSTANCE, uuid);
         seenMask |= 1;
         name = compositeDecoder.decodeStringElement(serialDescriptorx, 1);
         seenMask |= 2;
         displayName = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 2, StringSerializer.INSTANCE, displayName);
         seenMask |= 4;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  uuid = compositeDecoder.decodeSerializableElement(serialDescriptorx, 0, UuidSerializer.INSTANCE, uuid);
                  seenMask |= 1;
                  break;
               case 1:
                  name = compositeDecoder.decodeStringElement(serialDescriptorx, 1);
                  seenMask |= 2;
                  break;
               case 2:
                  displayName = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 2, StringSerializer.INSTANCE, displayName);
                  seenMask |= 4;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebserverPlayerEntry(seenMask, uuid, name, displayName, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      return new KSerializer[]{UuidSerializer.INSTANCE, StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE)};
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.G.C.W", INSTANCE, 3);
      pluginGeneratedSerialDescriptor.addElement("id", false);
      pluginGeneratedSerialDescriptor.addElement("name", false);
      pluginGeneratedSerialDescriptor.addElement("displayName", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
