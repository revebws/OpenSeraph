package si.seraph.mod.api;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Serializable
public final class SeraphClientData {
   @NotNull
   public static final SeraphClientDataCompanion Companion = new SeraphClientDataCompanion(null);
   @NotNull
   private final SeraphClientType clientId;
   @NotNull
   private final ClientData data;
   @JvmField
   @NotNull
   private static final Lazy<KSerializer<Object>>[] childSerializerCache;

   public SeraphClientData(@NotNull SeraphClientType clientId, @NotNull ClientData data) {
      this.clientId = clientId;
      this.data = data;
   }

   @NotNull
   public final SeraphClientType getClientId() {
      return this.clientId;
   }

   @NotNull
   public final ClientData getData() {
      return this.data;
   }

   @NotNull
   public final SeraphClientType component1() {
      return this.clientId;
   }

   @NotNull
   public final ClientData component2() {
      return this.data;
   }

   @NotNull
   public final SeraphClientData copy(@NotNull SeraphClientType clientId, @NotNull ClientData data) {
      return new SeraphClientData(clientId, data);
   }

   @NotNull
   @Override
   public String toString() {
      return "SeraphClientData(clientId=" + this.clientId + ", data=" + this.data + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.clientId.hashCode();
      return hash * 31 + this.data.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof SeraphClientData)) {
         return false;
      } else {
         SeraphClientData seraphClientData = (SeraphClientData)other;
         return this.clientId == seraphClientData.clientId && Intrinsics.areEqual(this.data, seraphClientData.data);
      }
   }

   @JvmStatic
   public static final void writeSelf(SeraphClientData seraphClientData, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      Lazy[] serializers = childSerializerCache;
      compositeEncoder.encodeSerializableElement(
         serialDescriptor, 0, (SerializationStrategy<? super SeraphClientType>)serializers[0].getValue(), seraphClientData.clientId
      );
      compositeEncoder.encodeSerializableElement(serialDescriptor, 1, ClientDataSerializer.INSTANCE, seraphClientData.data);
   }

   public SeraphClientData(int mask, SeraphClientType clientId, ClientData data, SerializationConstructorMarker serializationConstructorMarker) {
      super();
      if (3 != (3 & mask)) {
         PluginExceptionsKt.throwMissingFieldException(mask, 3, SeraphClientDataSerializer.INSTANCE.getDescriptor());
      }

      this.clientId = clientId;
      this.data = data;
   }

   public static final Lazy[] getChildSerializerCache() {
      return childSerializerCache;
   }

   static {
      Lazy[] serializers = new Lazy[]{LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> SeraphClientType.Companion.serializer()), null};
      childSerializerCache = serializers;
   }
}
