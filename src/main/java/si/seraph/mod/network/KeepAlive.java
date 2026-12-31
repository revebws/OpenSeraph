package si.seraph.mod.network;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Serializable
@SerialName("PING")
public final class KeepAlive implements OutgoingMessage {
   @NotNull
   public static final KeepAliveCompanion Companion = new KeepAliveCompanion(null);
   private final int version;
   private static final String TO_STRING_PREFIX = "KeepAlive(version=";

   public KeepAlive(int version) {
      this.version = version;
   }

   public KeepAlive(int version, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(((mask & 1) != 0) ? 1 : version);
   }

   @Override
   public int getVersion() {
      return this.version;
   }

   public static void versionAnnotations() {
   }

   public final int component1() {
      return this.version;
   }

   @NotNull
   public final KeepAlive copy(int version) {
      return new KeepAlive(version);
   }

   public static KeepAlive copyWithDefaults(KeepAlive keepAlive, int version, int mask, Object unused) {
      if ((mask & 1) != 0) {
         version = keepAlive.version;
      }

      return keepAlive.copy(version);
   }

   @NotNull
   @Override
   public String toString() {
      return TO_STRING_PREFIX + this.version + ')';
   }

   @Override
   public int hashCode() {
      return Integer.hashCode(this.version);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof KeepAlive)) {
         return false;
      } else {
         KeepAlive keepAlive = (KeepAlive)other;
         return this.version == keepAlive.version;
      }
   }

   @JvmStatic
   public static final void writeSelf(KeepAlive keepAlive, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || keepAlive.getVersion() != 1) {
         compositeEncoder.encodeIntElement(serialDescriptor, 0, keepAlive.getVersion());
      }
   }

   public KeepAlive(int mask, int version, SerializationConstructorMarker serializationConstructorMarker) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, KeepAliveSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.version = 1;
      } else {
         this.version = version;
      }
   }

   public KeepAlive() {
      this(0, 1, (DefaultConstructorMarker)null);
   }
}
