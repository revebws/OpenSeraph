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
public final class Data {
   @NotNull
   public static final DataCompanion Companion = new DataCompanion(null);
   @NotNull
   private final PingData today;

   public Data(@NotNull PingData today) {
      this.today = today;
   }

   @NotNull
   public final PingData getToday() {
      return this.today;
   }

   @NotNull
   public final PingData component1() {
      return this.today;
   }

   @NotNull
   public final Data copy(@NotNull PingData today) {
      return new Data(today);
   }

   public static Data copyWithDefaults(Data data, PingData pingData, int mask, Object unused) {
      if ((mask & 1) != 0) {
         pingData = data.today;
      }

      return data.copy(pingData);
   }

   @NotNull
   @Override
   public String toString() {
      return "Data(today=" + this.today + ')';
   }

   @Override
   public int hashCode() {
      return this.today.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Data)) {
         return false;
      } else {
         Data data = (Data)other;
         return Intrinsics.areEqual(this.today, data.today);
      }
   }

   @JvmStatic
   public static final void writeSelf(Data data, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      compositeEncoder.encodeSerializableElement(serialDescriptor, 0, PingDataSerializer.INSTANCE, data.today);
   }

   public Data(int mask, PingData today, SerializationConstructorMarker serializationConstructorMarker) {
      super();
      if (1 != (1 & mask)) {
         PluginExceptionsKt.throwMissingFieldException(mask, 1, DataSerializer.INSTANCE.getDescriptor());
      }

      this.today = today;
   }
}
