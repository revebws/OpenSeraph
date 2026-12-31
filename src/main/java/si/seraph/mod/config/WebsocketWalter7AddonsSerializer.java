package si.seraph.mod.config;

import java.util.Set;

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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class WebsocketWalter7AddonsSerializer implements GeneratedSerializer<WebsocketWalter7Addons> {
   @NotNull
   public static final WebsocketWalter7AddonsSerializer INSTANCE = new WebsocketWalter7AddonsSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private WebsocketWalter7AddonsSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull WebsocketWalter7Addons value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebsocketWalter7Addons.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebsocketWalter7Addons deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      boolean removeParticles = false;
      int nickGeneratorKeybind = 0;
      Set outOfArrowsReminderMode = null;
      boolean blockDroppingProtection = false;
      boolean betterTab = false;
      Set miningFatigueNotifierMode = null;
      boolean showDistanceShot = false;
      Set jumpBoostReminderMode = null;
      String outOfArrowsReminderSound = null;
      String jumpBoostReminderSound = null;
      String miningFatigueNotifierSound = null;
      boolean muteOwnSteps = false;
      Set distanceShotColour = null;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      Lazy[] childSerializerCache = WebsocketWalter7Addons.getChildSerializerCache();
      if (compositeDecoder.decodeSequentially()) {
         removeParticles = compositeDecoder.decodeBooleanElement(serialDescriptorx, 0);
         seenMask |= 1;
         nickGeneratorKeybind = compositeDecoder.decodeIntElement(serialDescriptorx, 1);
         seenMask |= 2;
         outOfArrowsReminderMode = compositeDecoder.decodeSerializableElement(serialDescriptorx, 2, (DeserializationStrategy<? extends Set>)childSerializerCache[2].getValue(), outOfArrowsReminderMode);
         seenMask |= 4;
         blockDroppingProtection = compositeDecoder.decodeBooleanElement(serialDescriptorx, 3);
         seenMask |= 8;
         betterTab = compositeDecoder.decodeBooleanElement(serialDescriptorx, 4);
         seenMask |= 16;
         miningFatigueNotifierMode = compositeDecoder.decodeSerializableElement(serialDescriptorx, 5, (DeserializationStrategy<? extends Set>)childSerializerCache[5].getValue(), miningFatigueNotifierMode);
         seenMask |= 32;
         showDistanceShot = compositeDecoder.decodeBooleanElement(serialDescriptorx, 6);
         seenMask |= 64;
         jumpBoostReminderMode = compositeDecoder.decodeSerializableElement(serialDescriptorx, 7, (DeserializationStrategy<? extends Set>)childSerializerCache[7].getValue(), jumpBoostReminderMode);
         seenMask |= 128;
         outOfArrowsReminderSound = compositeDecoder.decodeStringElement(serialDescriptorx, 8);
         seenMask |= 256;
         jumpBoostReminderSound = compositeDecoder.decodeStringElement(serialDescriptorx, 9);
         seenMask |= 512;
         miningFatigueNotifierSound = compositeDecoder.decodeStringElement(serialDescriptorx, 10);
         seenMask |= 1024;
         muteOwnSteps = compositeDecoder.decodeBooleanElement(serialDescriptorx, 11);
         seenMask |= 2048;
         distanceShotColour = compositeDecoder.decodeSerializableElement(serialDescriptorx, 12, (DeserializationStrategy<? extends Set>)childSerializerCache[12].getValue(), distanceShotColour);
         seenMask |= 4096;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  removeParticles = compositeDecoder.decodeBooleanElement(serialDescriptorx, 0);
                  seenMask |= 1;
                  break;
               case 1:
                  nickGeneratorKeybind = compositeDecoder.decodeIntElement(serialDescriptorx, 1);
                  seenMask |= 2;
                  break;
               case 2:
                  outOfArrowsReminderMode = compositeDecoder.decodeSerializableElement(serialDescriptorx, 2, (DeserializationStrategy<? extends Set>)childSerializerCache[2].getValue(), outOfArrowsReminderMode);
                  seenMask |= 4;
                  break;
               case 3:
                  blockDroppingProtection = compositeDecoder.decodeBooleanElement(serialDescriptorx, 3);
                  seenMask |= 8;
                  break;
               case 4:
                  betterTab = compositeDecoder.decodeBooleanElement(serialDescriptorx, 4);
                  seenMask |= 16;
                  break;
               case 5:
                  miningFatigueNotifierMode = compositeDecoder.decodeSerializableElement(serialDescriptorx, 5, (DeserializationStrategy<? extends Set>)childSerializerCache[5].getValue(), miningFatigueNotifierMode);
                  seenMask |= 32;
                  break;
               case 6:
                  showDistanceShot = compositeDecoder.decodeBooleanElement(serialDescriptorx, 6);
                  seenMask |= 64;
                  break;
               case 7:
                  jumpBoostReminderMode = compositeDecoder.decodeSerializableElement(serialDescriptorx, 7, (DeserializationStrategy<? extends Set>)childSerializerCache[7].getValue(), jumpBoostReminderMode);
                  seenMask |= 128;
                  break;
               case 8:
                  outOfArrowsReminderSound = compositeDecoder.decodeStringElement(serialDescriptorx, 8);
                  seenMask |= 256;
                  break;
               case 9:
                  jumpBoostReminderSound = compositeDecoder.decodeStringElement(serialDescriptorx, 9);
                  seenMask |= 512;
                  break;
               case 10:
                  miningFatigueNotifierSound = compositeDecoder.decodeStringElement(serialDescriptorx, 10);
                  seenMask |= 1024;
                  break;
               case 11:
                  muteOwnSteps = compositeDecoder.decodeBooleanElement(serialDescriptorx, 11);
                  seenMask |= 2048;
                  break;
               case 12:
                  distanceShotColour = compositeDecoder.decodeSerializableElement(serialDescriptorx, 12, (DeserializationStrategy<? extends Set>)childSerializerCache[12].getValue(), distanceShotColour);
                  seenMask |= 4096;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebsocketWalter7Addons(seenMask, removeParticles, nickGeneratorKeybind, outOfArrowsReminderMode, blockDroppingProtection, betterTab, miningFatigueNotifierMode, showDistanceShot, jumpBoostReminderMode, outOfArrowsReminderSound, jumpBoostReminderSound, miningFatigueNotifierSound, muteOwnSteps, distanceShotColour, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      Lazy[] childSerializerCache = WebsocketWalter7Addons.getChildSerializerCache();
      return new KSerializer[]{
         BooleanSerializer.INSTANCE,
         IntSerializer.INSTANCE,
         (KSerializer)childSerializerCache[2].getValue(),
         BooleanSerializer.INSTANCE,
         BooleanSerializer.INSTANCE,
         (KSerializer)childSerializerCache[5].getValue(),
         BooleanSerializer.INSTANCE,
         (KSerializer)childSerializerCache[7].getValue(),
         StringSerializer.INSTANCE,
         StringSerializer.INSTANCE,
         StringSerializer.INSTANCE,
         BooleanSerializer.INSTANCE,
         (KSerializer)childSerializerCache[12].getValue()
      };
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V.__", INSTANCE, 13);
      pluginGeneratedSerialDescriptor.addElement("remove_particles", true);
      pluginGeneratedSerialDescriptor.addElement("nick_generator_keybind", true);
      pluginGeneratedSerialDescriptor.addElement("out_of_arrows_reminder_mode", true);
      pluginGeneratedSerialDescriptor.addElement("block_dropping_protection", true);
      pluginGeneratedSerialDescriptor.addElement("better_tab", true);
      pluginGeneratedSerialDescriptor.addElement("mining_fatigue_notifier_mode", true);
      pluginGeneratedSerialDescriptor.addElement("show_distance_shot", true);
      pluginGeneratedSerialDescriptor.addElement("jump_boost_reminder_mode", true);
      pluginGeneratedSerialDescriptor.addElement("out_of_arrows_reminder_sound", true);
      pluginGeneratedSerialDescriptor.addElement("jump_boost_reminder_sound", true);
      pluginGeneratedSerialDescriptor.addElement("mining_fatigue_notifier_sound", true);
      pluginGeneratedSerialDescriptor.addElement("mute_own_steps", true);
      pluginGeneratedSerialDescriptor.addElement("distance_shot_colour", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
