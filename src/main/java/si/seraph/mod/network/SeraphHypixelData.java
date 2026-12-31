package si.seraph.mod.network;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Serializable
public final class SeraphHypixelData {
   @NotNull
   public static final SeraphHypixelDataCompanion Companion = new SeraphHypixelDataCompanion(null);
   @Nullable
   private final HypixelPlayer player;
   private final boolean success;

   public SeraphHypixelData(@Nullable HypixelPlayer player, boolean success) {
      this.player = player;
      this.success = success;
   }

   public SeraphHypixelData(HypixelPlayer hypixelPlayer, boolean success, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(((mask & 1) != 0) ? null : hypixelPlayer, (mask & 2) == 0 && success);
   }

   @Nullable
   public final HypixelPlayer getPlayer() {
      return this.player;
   }

   public final boolean isSuccess() {
      return this.success;
   }

   @Nullable
   public final HypixelPlayer component1() {
      return this.player;
   }

   public final boolean component2() {
      return this.success;
   }

   @NotNull
   public final SeraphHypixelData copy(@Nullable HypixelPlayer hypixelPlayer, boolean success) {
      return new SeraphHypixelData(hypixelPlayer, success);
   }

   @NotNull
   @Override
   public String toString() {
      return "SeraphHypixelData(player=" + this.player + ", success=" + this.success + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.player == null ? 0 : this.player.hashCode();
      return hash * 31 + Boolean.hashCode(this.success);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof SeraphHypixelData)) {
         return false;
      } else {
         SeraphHypixelData seraphHypixelData = (SeraphHypixelData)other;
         return Intrinsics.areEqual(this.player, seraphHypixelData.player) && this.success == seraphHypixelData.success;
      }
   }

   @JvmStatic
   public static final void writeSelf(SeraphHypixelData seraphHypixelData, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || seraphHypixelData.player != null) {
         compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 0, HypixelPlayerSerializer.INSTANCE, seraphHypixelData.player);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || seraphHypixelData.success) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 1, seraphHypixelData.success);
      }
   }

   public SeraphHypixelData(int mask, HypixelPlayer player, boolean success, SerializationConstructorMarker serializationConstructorMarker) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, SeraphHypixelDataSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.player = null;
      } else {
         this.player = player;
      }

      if ((mask & 2) == 0) {
         this.success = false;
      } else {
         this.success = success;
      }
   }

   public SeraphHypixelData() {
      this(null, false, 3, null);
   }
}
