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
public final class WebsocketRemindersSerializer implements GeneratedSerializer<WebsocketReminders> {
   @NotNull
   public static final WebsocketRemindersSerializer INSTANCE = new WebsocketRemindersSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private WebsocketRemindersSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull WebsocketReminders value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebsocketReminders.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebsocketReminders deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      boolean magicMilkTimer = false;
      Set magicMilkReminderMode = null;
      String magicMilkReminderSound = null;
      boolean missingTrapReminder = false;
      int missingTrapReminderSeconds = 0;
      boolean shoutTimer = false;
      int shoutTimerSeconds = 0;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      Lazy[] childSerializerCache = WebsocketReminders.getChildSerializerCache();
      if (compositeDecoder.decodeSequentially()) {
         magicMilkTimer = compositeDecoder.decodeBooleanElement(serialDescriptorx, 0);
         seenMask |= 1;
         magicMilkReminderMode = compositeDecoder.decodeSerializableElement(serialDescriptorx, 1, (DeserializationStrategy<? extends Set>)childSerializerCache[1].getValue(), magicMilkReminderMode);
         seenMask |= 2;
         magicMilkReminderSound = compositeDecoder.decodeStringElement(serialDescriptorx, 2);
         seenMask |= 4;
         missingTrapReminder = compositeDecoder.decodeBooleanElement(serialDescriptorx, 3);
         seenMask |= 8;
         missingTrapReminderSeconds = compositeDecoder.decodeIntElement(serialDescriptorx, 4);
         seenMask |= 16;
         shoutTimer = compositeDecoder.decodeBooleanElement(serialDescriptorx, 5);
         seenMask |= 32;
         shoutTimerSeconds = compositeDecoder.decodeIntElement(serialDescriptorx, 6);
         seenMask |= 64;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  magicMilkTimer = compositeDecoder.decodeBooleanElement(serialDescriptorx, 0);
                  seenMask |= 1;
                  break;
               case 1:
                  magicMilkReminderMode = compositeDecoder.decodeSerializableElement(serialDescriptorx, 1, (DeserializationStrategy<? extends Set>)childSerializerCache[1].getValue(), magicMilkReminderMode);
                  seenMask |= 2;
                  break;
               case 2:
                  magicMilkReminderSound = compositeDecoder.decodeStringElement(serialDescriptorx, 2);
                  seenMask |= 4;
                  break;
               case 3:
                  missingTrapReminder = compositeDecoder.decodeBooleanElement(serialDescriptorx, 3);
                  seenMask |= 8;
                  break;
               case 4:
                  missingTrapReminderSeconds = compositeDecoder.decodeIntElement(serialDescriptorx, 4);
                  seenMask |= 16;
                  break;
               case 5:
                  shoutTimer = compositeDecoder.decodeBooleanElement(serialDescriptorx, 5);
                  seenMask |= 32;
                  break;
               case 6:
                  shoutTimerSeconds = compositeDecoder.decodeIntElement(serialDescriptorx, 6);
                  seenMask |= 64;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebsocketReminders(seenMask, magicMilkTimer, magicMilkReminderMode, magicMilkReminderSound, missingTrapReminder, missingTrapReminderSeconds, shoutTimer, shoutTimerSeconds, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      Lazy[] childSerializerCache = WebsocketReminders.getChildSerializerCache();
      return new KSerializer[]{
         BooleanSerializer.INSTANCE,
         (KSerializer)childSerializerCache[1].getValue(),
         StringSerializer.INSTANCE,
         BooleanSerializer.INSTANCE,
         IntSerializer.INSTANCE,
         BooleanSerializer.INSTANCE,
         IntSerializer.INSTANCE
      };
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V.cu", INSTANCE, 7);
      pluginGeneratedSerialDescriptor.addElement("magic_milk_timer", true);
      pluginGeneratedSerialDescriptor.addElement("magic_milk_reminder_mode", true);
      pluginGeneratedSerialDescriptor.addElement("magic_milk_reminder_sound", true);
      pluginGeneratedSerialDescriptor.addElement("missing_trap_reminder", true);
      pluginGeneratedSerialDescriptor.addElement("missing_trap_reminder_seconds", true);
      pluginGeneratedSerialDescriptor.addElement("shout_timer", true);
      pluginGeneratedSerialDescriptor.addElement("shout_timer_seconds", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
