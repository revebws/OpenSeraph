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
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;

@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class WebsocketColumnsGroupSerializer<T> implements GeneratedSerializer<WebsocketColumnsGroup<T>> {
   @NotNull
   private final SerialDescriptor serialDescriptor;
   private final KSerializer<?> typeSerial;

   public final void serialize(@NotNull Encoder encoder, @NotNull WebsocketColumnsGroup<T> value) {
      SerialDescriptor serialDescriptorx = this.serialDescriptor;
      CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptorx);
      WebsocketColumnsGroup.writeSelf(value, compositeEncoder, serialDescriptorx, this.typeSerial);
      compositeEncoder.endStructure(serialDescriptorx);
   }

   @NotNull
   public final WebsocketColumnsGroup<T> deserialize(@NotNull Decoder decoder) {
      SerialDescriptor serialDescriptorx = this.serialDescriptor;
      boolean reading = true;
      int seenMask = 0;
      List columnsFormat = null;
      Object colors = null;
      CompositeDecoder compositeDecoder = decoder.beginStructure(serialDescriptorx);
      Lazy[] childSerializerCache = WebsocketColumnsGroup.getChildSerializerCache();
      if (compositeDecoder.decodeSequentially()) {
         columnsFormat = compositeDecoder.decodeSerializableElement(serialDescriptorx, 0, (DeserializationStrategy<? extends List>)childSerializerCache[0].getValue(), columnsFormat);
         seenMask |= 1;
         colors = compositeDecoder.decodeSerializableElement(serialDescriptorx, 1, (DeserializationStrategy<? extends T>)this.typeSerial, (T)colors);
         seenMask |= 2;
      } else {
         while (reading) {
            int index = compositeDecoder.decodeElementIndex(serialDescriptorx);
            switch (index) {
               case -1:
                  reading = false;
                  break;
               case 0:
                  columnsFormat = compositeDecoder.decodeSerializableElement(serialDescriptorx, 0, (DeserializationStrategy<? extends List>)childSerializerCache[0].getValue(), columnsFormat);
                  seenMask |= 1;
                  break;
               case 1:
                  colors = compositeDecoder.decodeSerializableElement(serialDescriptorx, 1, (DeserializationStrategy<? extends T>)this.typeSerial, (T)colors);
                  seenMask |= 2;
                  break;
               default:
                  throw new UnknownFieldException(index);
            }
         }
      }

      compositeDecoder.endStructure(serialDescriptorx);
      return new WebsocketColumnsGroup<>(seenMask, columnsFormat, colors, null);
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return this.serialDescriptor;
   }

   @NotNull
   @Override
   public final KSerializer<?>[] childSerializers() {
      Lazy[] childSerializerCache = WebsocketColumnsGroup.getChildSerializerCache();
      return new KSerializer[]{(KSerializer)childSerializerCache[0].getValue(), this.typeSerial};
   }

   @NotNull
   @Override
   public final KSerializer<?>[] typeParametersSerializers() {
      return new KSerializer[]{this.typeSerial};
   }

   public WebsocketColumnsGroupSerializer(@NotNull KSerializer<T> typeSerial) {
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V.N", this, 2);
      pluginGeneratedSerialDescriptor.addElement("columns_format", true);
      pluginGeneratedSerialDescriptor.addElement("colors", false);
      this.serialDescriptor = pluginGeneratedSerialDescriptor;
      this.typeSerial = typeSerial;
   }

   private final KSerializer getTypeSerial() {
      return this.typeSerial;
   }
}
