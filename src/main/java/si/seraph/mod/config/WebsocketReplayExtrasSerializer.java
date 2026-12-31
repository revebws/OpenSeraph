package si.seraph.mod.config;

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
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class WebsocketReplayExtrasSerializer implements GeneratedSerializer<WebsocketReplayExtras> {
   @NotNull
   public static final WebsocketReplayExtrasSerializer INSTANCE = new WebsocketReplayExtrasSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private WebsocketReplayExtrasSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull WebsocketReplayExtras value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebsocketReplayExtras.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebsocketReplayExtras deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      boolean fixReplayAutocomplete = false;
      boolean addAutoWhoInReplay = false;
      boolean copyReplayLink = false;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         fixReplayAutocomplete = compositeDecoder.decodeBooleanElement(serialDescriptorx, 0);
         seenMask |= 1;
         addAutoWhoInReplay = compositeDecoder.decodeBooleanElement(serialDescriptorx, 1);
         seenMask |= 2;
         copyReplayLink = compositeDecoder.decodeBooleanElement(serialDescriptorx, 2);
         seenMask |= 4;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  fixReplayAutocomplete = compositeDecoder.decodeBooleanElement(serialDescriptorx, 0);
                  seenMask |= 1;
                  break;
               case 1:
                  addAutoWhoInReplay = compositeDecoder.decodeBooleanElement(serialDescriptorx, 1);
                  seenMask |= 2;
                  break;
               case 2:
                  copyReplayLink = compositeDecoder.decodeBooleanElement(serialDescriptorx, 2);
                  seenMask |= 4;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebsocketReplayExtras(seenMask, fixReplayAutocomplete, addAutoWhoInReplay, copyReplayLink, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      return new KSerializer[]{BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE};
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V._k", INSTANCE, 3);
      pluginGeneratedSerialDescriptor.addElement("fix_replay_autocomplete", true);
      pluginGeneratedSerialDescriptor.addElement("add_auto_who_in_replay", true);
      pluginGeneratedSerialDescriptor.addElement("copy_replay_link", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
