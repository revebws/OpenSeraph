package si.seraph.mod.config;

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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class WebsocketModeSpecificOverlaySerializer implements GeneratedSerializer<WebsocketModeSpecificOverlay> {
   @NotNull
   public static final WebsocketModeSpecificOverlaySerializer INSTANCE = new WebsocketModeSpecificOverlaySerializer();
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   private WebsocketModeSpecificOverlaySerializer() {
   }

   public final void serialize(@NotNull Encoder encoder, @NotNull WebsocketModeSpecificOverlay value) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebsocketModeSpecificOverlay.writeSelf(value, compositeEncoder, serialDescriptorx);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebsocketModeSpecificOverlay deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      boolean enabled = false;
      List highlightRules = null;
      boolean compactMode = false;
      int compactModeStat = 0;
      boolean tablistOverride = false;
      WebsocketTabList websocketTabList = null;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      Lazy[] childSerializerCache = WebsocketModeSpecificOverlay.getChildSerializerCache();
      if (compositeDecoder.decodeSequentially()) {
         enabled = compositeDecoder.decodeBooleanElement(serialDescriptorx, 0);
         seenMask |= 1;
         highlightRules = compositeDecoder.decodeSerializableElement(serialDescriptorx, 1, (DeserializationStrategy<? extends List>)childSerializerCache[1].getValue(), highlightRules);
         seenMask |= 2;
         compactMode = compositeDecoder.decodeBooleanElement(serialDescriptorx, 2);
         seenMask |= 4;
         compactModeStat = compositeDecoder.decodeIntElement(serialDescriptorx, 3);
         seenMask |= 8;
         tablistOverride = compositeDecoder.decodeBooleanElement(serialDescriptorx, 4);
         seenMask |= 16;
         websocketTabList = compositeDecoder.decodeSerializableElement(serialDescriptorx, 5, HudConfigGrouping.INSTANCE, websocketTabList);
         seenMask |= 32;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  enabled = compositeDecoder.decodeBooleanElement(serialDescriptorx, 0);
                  seenMask |= 1;
                  break;
               case 1:
                  highlightRules = compositeDecoder.decodeSerializableElement(serialDescriptorx, 1, (DeserializationStrategy<? extends List>)childSerializerCache[1].getValue(), highlightRules);
                  seenMask |= 2;
                  break;
               case 2:
                  compactMode = compositeDecoder.decodeBooleanElement(serialDescriptorx, 2);
                  seenMask |= 4;
                  break;
               case 3:
                  compactModeStat = compositeDecoder.decodeIntElement(serialDescriptorx, 3);
                  seenMask |= 8;
                  break;
               case 4:
                  tablistOverride = compositeDecoder.decodeBooleanElement(serialDescriptorx, 4);
                  seenMask |= 16;
                  break;
               case 5:
                  websocketTabList = compositeDecoder.decodeSerializableElement(serialDescriptorx, 5, HudConfigGrouping.INSTANCE, websocketTabList);
                  seenMask |= 32;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebsocketModeSpecificOverlay(seenMask, enabled, highlightRules, compactMode, compactModeStat, tablistOverride, websocketTabList, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      Lazy[] childSerializerCache = WebsocketModeSpecificOverlay.getChildSerializerCache();
      return new KSerializer[]{
         BooleanSerializer.INSTANCE,
         (KSerializer)childSerializerCache[1].getValue(),
         BooleanSerializer.INSTANCE,
         IntSerializer.INSTANCE,
         BooleanSerializer.INSTANCE,
         HudConfigGrouping.INSTANCE
      };
   }

   static {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V.ci", INSTANCE, 6);
      pluginGeneratedSerialDescriptor.addElement("enabled", true);
      pluginGeneratedSerialDescriptor.addElement("highlight_rules", true);
      pluginGeneratedSerialDescriptor.addElement("compact_mode", true);
      pluginGeneratedSerialDescriptor.addElement("compact_mode_stat", true);
      pluginGeneratedSerialDescriptor.addElement("tablist_override", true);
      pluginGeneratedSerialDescriptor.addElement("tablist", true);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
