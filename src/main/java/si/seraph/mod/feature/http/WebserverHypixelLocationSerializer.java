package si.seraph.mod.feature.http;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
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
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class WebserverHypixelLocationSerializer implements GeneratedSerializer<WebserverHypixelLocation> {
   @NotNull
   public static final WebserverHypixelLocationSerializer INSTANCE = new WebserverHypixelLocationSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private WebserverHypixelLocationSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull WebserverHypixelLocation value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebserverHypixelLocation.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebserverHypixelLocation deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      String serverType = null;
      String lobbyName = null;
      String mode = null;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         serverType = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 0, StringSerializer.INSTANCE, serverType);
         seenMask |= 1;
         lobbyName = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 1, StringSerializer.INSTANCE, lobbyName);
         seenMask |= 2;
         mode = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 2, StringSerializer.INSTANCE, mode);
         seenMask |= 4;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  serverType = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 0, StringSerializer.INSTANCE, serverType);
                  seenMask |= 1;
                  break;
               case 1:
                  lobbyName = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 1, StringSerializer.INSTANCE, lobbyName);
                  seenMask |= 2;
                  break;
               case 2:
                  mode = compositeDecoder.decodeNullableSerializableElement(serialDescriptorx, 2, StringSerializer.INSTANCE, mode);
                  seenMask |= 4;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebserverHypixelLocation(seenMask, serverType, lobbyName, mode, null);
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
         BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE),
         BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE),
         BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE)
      };
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.G.C.X", INSTANCE, 3);
      pluginGeneratedSerialDescriptor.addElement("serverType", false);
      pluginGeneratedSerialDescriptor.addElement("lobbyName", false);
      pluginGeneratedSerialDescriptor.addElement("mode", false);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
