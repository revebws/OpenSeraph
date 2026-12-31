package si.seraph.mod.api;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Serializable
public final class ClientData {
   @NotNull
   public static final ClientDataCompanion Companion = new ClientDataCompanion(null);
   private final boolean online;
   private static final String TO_STRING_PREFIX = "ClientData(online=";

   public ClientData(boolean online) {
      this.online = online;
   }

   public ClientData(boolean online, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this((mask & 1) == 0 && online);
   }

   public final boolean isOnline() {
      return this.online;
   }

   public final boolean component1() {
      return this.online;
   }

   @NotNull
   public final ClientData copy(boolean online) {
      return new ClientData(online);
   }

   public static ClientData copyWithDefaults(ClientData clientData, boolean online, int mask, Object unused) {
      if ((mask & 1) != 0) {
         online = clientData.online;
      }

      return clientData.copy(online);
   }

   @NotNull
   @Override
   public String toString() {
      return TO_STRING_PREFIX + this.online + ')';
   }

   @Override
   public int hashCode() {
      return Boolean.hashCode(this.online);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ClientData)) {
         return false;
      } else {
         ClientData clientData = (ClientData)other;
         return this.online == clientData.online;
      }
   }

   @JvmStatic
   public static final void writeSelf(ClientData clientData, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || clientData.online) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 0, clientData.online);
      }
   }

   public ClientData(int mask, boolean online, SerializationConstructorMarker serializationConstructorMarker) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, ClientDataSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.online = false;
      } else {
         this.online = online;
      }
   }

   public ClientData() {
      this(false, 1, null);
   }
}
