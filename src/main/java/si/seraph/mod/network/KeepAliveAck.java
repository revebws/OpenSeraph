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
@SerialName("PONG")
public final class KeepAliveAck implements IncomingMessage {
   @NotNull
   public static final KeepAliveAckCompanion Companion = new KeepAliveAckCompanion(null);
   private final long time;
   private final int oldestVersion;
   private final int newestVersion;
   private final int version;

   public KeepAliveAck(long time, int oldestVersion, int newestVersion, int version) {
      this.time = time;
      this.oldestVersion = oldestVersion;
      this.newestVersion = newestVersion;
      this.version = version;
   }

   public KeepAliveAck(long time, int oldestVersion, int newestVersion, int version, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(((mask & 1) != 0) ? 0L : time, ((mask & 2) != 0) ? 0 : oldestVersion, ((mask & 4) != 0) ? 0 : newestVersion, ((mask & 8) != 0) ? 1 : version);
   }

   public final long getTime() {
      return this.time;
   }

   public final int getOldestVersion() {
      return this.oldestVersion;
   }

   public static void oldestVersionAnnotations() {
   }

   public final int getNewestVersion() {
      return this.newestVersion;
   }

   public static void newestVersionAnnotations() {
   }

   @Override
   public int getVersion() {
      return this.version;
   }

   public final long component1() {
      return this.time;
   }

   public final int component2() {
      return this.oldestVersion;
   }

   public final int component3() {
      return this.newestVersion;
   }

   public final int component4() {
      return this.version;
   }

   @NotNull
   public final KeepAliveAck copy(long time, int oldestVersion, int newestVersion, int version) {
      return new KeepAliveAck(time, oldestVersion, newestVersion, version);
   }

   public static KeepAliveAck copyWithDefaults(KeepAliveAck keepAliveAck, long time, int oldestVersion, int newestVersion, int version, int mask, Object unused) {
      if ((mask & 1) != 0) {
         time = keepAliveAck.time;
      }

      if ((mask & 2) != 0) {
         oldestVersion = keepAliveAck.oldestVersion;
      }

      if ((mask & 4) != 0) {
         newestVersion = keepAliveAck.newestVersion;
      }

      if ((mask & 8) != 0) {
         version = keepAliveAck.version;
      }

      return keepAliveAck.copy(time, oldestVersion, newestVersion, version);
   }

   @NotNull
   @Override
   public String toString() {
      return "KeepAliveAck(time="
         + this.time
         + ", oldestVersion="
         + this.oldestVersion
         + ", newestVersion="
         + this.newestVersion
         + ", version="
         + this.version
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = Long.hashCode(this.time);
      hash = hash * 31 + Integer.hashCode(this.oldestVersion);
      hash = hash * 31 + Integer.hashCode(this.newestVersion);
      return hash * 31 + Integer.hashCode(this.version);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof KeepAliveAck)) {
         return false;
      } else {
         KeepAliveAck keepAliveAck = (KeepAliveAck)other;
         if (this.time != keepAliveAck.time) {
            return false;
         } else if (this.oldestVersion != keepAliveAck.oldestVersion) {
            return false;
         } else {
            return this.newestVersion == keepAliveAck.newestVersion && this.version == keepAliveAck.version;
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(KeepAliveAck keepAliveAck, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || keepAliveAck.time != 0L) {
         compositeEncoder.encodeLongElement(serialDescriptor, 0, keepAliveAck.time);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || keepAliveAck.oldestVersion != 0) {
         compositeEncoder.encodeIntElement(serialDescriptor, 1, keepAliveAck.oldestVersion);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || keepAliveAck.newestVersion != 0) {
         compositeEncoder.encodeIntElement(serialDescriptor, 2, keepAliveAck.newestVersion);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || keepAliveAck.getVersion() != 1) {
         compositeEncoder.encodeIntElement(serialDescriptor, 3, keepAliveAck.getVersion());
      }
   }

   public KeepAliveAck(int mask, long time, int oldestVersion, int newestVersion, int version, SerializationConstructorMarker serializationConstructorMarker) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, KeepAliveAckSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.time = 0L;
      } else {
         this.time = time;
      }

      if ((mask & 2) == 0) {
         this.oldestVersion = 0;
      } else {
         this.oldestVersion = oldestVersion;
      }

      if ((mask & 4) == 0) {
         this.newestVersion = 0;
      } else {
         this.newestVersion = newestVersion;
      }

      if ((mask & 8) == 0) {
         this.version = 1;
      } else {
         this.version = version;
      }
   }

   public KeepAliveAck() {
      this(0L, 0, 0, 0, 15, null);
   }
}
