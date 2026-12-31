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
public final class WebsocketClientExtrasSerializer implements GeneratedSerializer<WebsocketClientExtras> {
   @NotNull
   public static final WebsocketClientExtrasSerializer INSTANCE = new WebsocketClientExtrasSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private WebsocketClientExtrasSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull WebsocketClientExtras value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebsocketClientExtras.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebsocketClientExtras deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      boolean mergerEnabled = false;
      boolean patpatModToggle = false;
      boolean replacePingData = false;
      boolean legacyNetworkCompatibility = false;
      boolean duelsPerformance = false;
      boolean muteLobbyPortalSounds = false;
      boolean showCapeOnNickSkin = false;
      boolean showNicknameNextToRealUser = false;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         mergerEnabled = compositeDecoder.decodeBooleanElement(serialDescriptorx, 0);
         seenMask |= 1;
         patpatModToggle = compositeDecoder.decodeBooleanElement(serialDescriptorx, 1);
         seenMask |= 2;
         replacePingData = compositeDecoder.decodeBooleanElement(serialDescriptorx, 2);
         seenMask |= 4;
         legacyNetworkCompatibility = compositeDecoder.decodeBooleanElement(serialDescriptorx, 3);
         seenMask |= 8;
         duelsPerformance = compositeDecoder.decodeBooleanElement(serialDescriptorx, 4);
         seenMask |= 16;
         muteLobbyPortalSounds = compositeDecoder.decodeBooleanElement(serialDescriptorx, 5);
         seenMask |= 32;
         showCapeOnNickSkin = compositeDecoder.decodeBooleanElement(serialDescriptorx, 6);
         seenMask |= 64;
         showNicknameNextToRealUser = compositeDecoder.decodeBooleanElement(serialDescriptorx, 7);
         seenMask |= 128;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  mergerEnabled = compositeDecoder.decodeBooleanElement(serialDescriptorx, 0);
                  seenMask |= 1;
                  break;
               case 1:
                  patpatModToggle = compositeDecoder.decodeBooleanElement(serialDescriptorx, 1);
                  seenMask |= 2;
                  break;
               case 2:
                  replacePingData = compositeDecoder.decodeBooleanElement(serialDescriptorx, 2);
                  seenMask |= 4;
                  break;
               case 3:
                  legacyNetworkCompatibility = compositeDecoder.decodeBooleanElement(serialDescriptorx, 3);
                  seenMask |= 8;
                  break;
               case 4:
                  duelsPerformance = compositeDecoder.decodeBooleanElement(serialDescriptorx, 4);
                  seenMask |= 16;
                  break;
               case 5:
                  muteLobbyPortalSounds = compositeDecoder.decodeBooleanElement(serialDescriptorx, 5);
                  seenMask |= 32;
                  break;
               case 6:
                  showCapeOnNickSkin = compositeDecoder.decodeBooleanElement(serialDescriptorx, 6);
                  seenMask |= 64;
                  break;
               case 7:
                  showNicknameNextToRealUser = compositeDecoder.decodeBooleanElement(serialDescriptorx, 7);
                  seenMask |= 128;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebsocketClientExtras(seenMask, mergerEnabled, patpatModToggle, replacePingData, legacyNetworkCompatibility, duelsPerformance, muteLobbyPortalSounds, showCapeOnNickSkin, showNicknameNextToRealUser, null);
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
         BooleanSerializer.INSTANCE,
         BooleanSerializer.INSTANCE,
         BooleanSerializer.INSTANCE,
         BooleanSerializer.INSTANCE,
         BooleanSerializer.INSTANCE,
         BooleanSerializer.INSTANCE,
         BooleanSerializer.INSTANCE,
         BooleanSerializer.INSTANCE
      };
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V.cJ", INSTANCE, 8);
      pluginGeneratedSerialDescriptor.addElement("merger_enabled", true);
      pluginGeneratedSerialDescriptor.addElement("pat_pat_mod_toggle", true);
      pluginGeneratedSerialDescriptor.addElement("replace_ping_data", true);
      pluginGeneratedSerialDescriptor.addElement("legacy_network_compatibility", true);
      pluginGeneratedSerialDescriptor.addElement("duels_performance", true);
      pluginGeneratedSerialDescriptor.addElement("mute_lobby_portal_sounds", true);
      pluginGeneratedSerialDescriptor.addElement("show_cape_on_nick_skin", true);
      pluginGeneratedSerialDescriptor.addElement("show_nickname_next_to_real_name", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
