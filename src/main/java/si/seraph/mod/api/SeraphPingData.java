package si.seraph.mod.api;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Serializable
public final class SeraphPingData {
   @NotNull
   public static final SeraphPingDataCompanion Companion = new SeraphPingDataCompanion(null);
   @NotNull
   private final Data data;

   public SeraphPingData(@NotNull Data data) {
      this.data = data;
   }

   @NotNull
   public final Data getData() {
      return this.data;
   }

   @NotNull
   public final Data component1() {
      return this.data;
   }

   @NotNull
   public final SeraphPingData copy(@NotNull Data data) {
      return new SeraphPingData(data);
   }

   @NotNull
   @Override
   public String toString() {
      return "SeraphPingData(data=" + this.data + ')';
   }

   @Override
   public int hashCode() {
      return this.data.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof SeraphPingData)) {
         return false;
      } else {
         SeraphPingData seraphPingData = (SeraphPingData)other;
         return Intrinsics.areEqual(this.data, seraphPingData.data);
      }
   }

   @JvmStatic
   public static final void writeSelf(SeraphPingData seraphPingData, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      compositeEncoder.encodeSerializableElement(serialDescriptor, 0, DataSerializer.INSTANCE, seraphPingData.data);
   }

   public SeraphPingData(int mask, Data data, SerializationConstructorMarker serializationConstructorMarker) {
      super();
      if (1 != (1 & mask)) {
         PluginExceptionsKt.throwMissingFieldException(mask, 1, SeraphPingDataSerializer.INSTANCE.getDescriptor());
      }

      this.data = data;
   }
}
