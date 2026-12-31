package si.seraph.mod.api;

import kotlin.jvm.JvmStatic;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Serializable
public final class PingData {
   @NotNull
   public static final PingDataCompanion Companion = new PingDataCompanion(null);
   private final int min;
   private final int max;
   private final int avg;

   public PingData(int min, int max, int avg) {
      this.min = min;
      this.max = max;
      this.avg = avg;
   }

   public final int getMin() {
      return this.min;
   }

   public final int getMax() {
      return this.max;
   }

   public final int getAvg() {
      return this.avg;
   }

   public final int component1() {
      return this.min;
   }

   public final int component2() {
      return this.max;
   }

   public final int component3() {
      return this.avg;
   }

   @NotNull
   public final PingData copy(int min, int max, int avg) {
      return new PingData(min, max, avg);
   }

   public static PingData copyWithDefaults(PingData pingData, int min, int max, int avg, int mask, Object unused) {
      if ((mask & 1) != 0) {
         min = pingData.min;
      }

      if ((mask & 2) != 0) {
         max = pingData.max;
      }

      if ((mask & 4) != 0) {
         avg = pingData.avg;
      }

      return pingData.copy(min, max, avg);
   }

   @NotNull
   @Override
   public String toString() {
      return "PingData(min=" + this.min + ", max=" + this.max + ", avg=" + this.avg + ')';
   }

   @Override
   public int hashCode() {
      int hash = Integer.hashCode(this.min);
      hash = hash * 31 + Integer.hashCode(this.max);
      return hash * 31 + Integer.hashCode(this.avg);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof PingData)) {
         return false;
      } else {
         PingData pingData = (PingData)other;
         if (this.min != pingData.min) {
            return false;
         } else {
            return this.max == pingData.max && this.avg == pingData.avg;
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(PingData pingData, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      compositeEncoder.encodeIntElement(serialDescriptor, 0, pingData.min);
      compositeEncoder.encodeIntElement(serialDescriptor, 1, pingData.max);
      compositeEncoder.encodeIntElement(serialDescriptor, 2, pingData.avg);
   }

   public PingData(int mask, int min, int max, int avg, SerializationConstructorMarker serializationConstructorMarker) {
      super();
      if (7 != (7 & mask)) {
         PluginExceptionsKt.throwMissingFieldException(mask, 7, PingDataSerializer.INSTANCE.getDescriptor());
      }

      this.min = min;
      this.max = max;
      this.avg = avg;
   }
}
