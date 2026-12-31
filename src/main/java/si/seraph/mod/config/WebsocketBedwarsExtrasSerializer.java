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
public final class WebsocketBedwarsExtrasSerializer implements GeneratedSerializer<WebsocketBedwarsExtras> {
   @NotNull
   public static final WebsocketBedwarsExtrasSerializer INSTANCE = new WebsocketBedwarsExtrasSerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private WebsocketBedwarsExtrasSerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull WebsocketBedwarsExtras value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebsocketBedwarsExtras.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebsocketBedwarsExtras deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      boolean bedwarsHitboxes = false;
      boolean hideHitboxForSelf = false;
      boolean useMiddleClickInBedwarsGuis = false;
      boolean tradeIndicator = false;
      boolean autoSafeList = false;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      if (compositeDecoder.decodeSequentially()) {
         bedwarsHitboxes = compositeDecoder.decodeBooleanElement(serialDescriptorx, 0);
         seenMask |= 1;
         hideHitboxForSelf = compositeDecoder.decodeBooleanElement(serialDescriptorx, 1);
         seenMask |= 2;
         useMiddleClickInBedwarsGuis = compositeDecoder.decodeBooleanElement(serialDescriptorx, 2);
         seenMask |= 4;
         tradeIndicator = compositeDecoder.decodeBooleanElement(serialDescriptorx, 3);
         seenMask |= 8;
         autoSafeList = compositeDecoder.decodeBooleanElement(serialDescriptorx, 4);
         seenMask |= 16;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  bedwarsHitboxes = compositeDecoder.decodeBooleanElement(serialDescriptorx, 0);
                  seenMask |= 1;
                  break;
               case 1:
                  hideHitboxForSelf = compositeDecoder.decodeBooleanElement(serialDescriptorx, 1);
                  seenMask |= 2;
                  break;
               case 2:
                  useMiddleClickInBedwarsGuis = compositeDecoder.decodeBooleanElement(serialDescriptorx, 2);
                  seenMask |= 4;
                  break;
               case 3:
                  tradeIndicator = compositeDecoder.decodeBooleanElement(serialDescriptorx, 3);
                  seenMask |= 8;
                  break;
               case 4:
                  autoSafeList = compositeDecoder.decodeBooleanElement(serialDescriptorx, 4);
                  seenMask |= 16;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebsocketBedwarsExtras(seenMask, bedwarsHitboxes, hideHitboxForSelf, useMiddleClickInBedwarsGuis, tradeIndicator, autoSafeList, null);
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
         BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE
      };
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V._a", INSTANCE, 5);
      pluginGeneratedSerialDescriptor.addElement("bedwars_hitboxes", true);
      pluginGeneratedSerialDescriptor.addElement("hide_hitbox_for_self", true);
      pluginGeneratedSerialDescriptor.addElement("use_middle_click_in_bedwars_guis", true);
      pluginGeneratedSerialDescriptor.addElement("trade_indicator", true);
      pluginGeneratedSerialDescriptor.addElement("auto_safe_list", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
