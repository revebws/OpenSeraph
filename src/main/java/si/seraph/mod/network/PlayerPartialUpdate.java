package si.seraph.mod.network;

import java.util.UUID;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.util.UuidSerializer;

@Serializable
@SerialName("PARTIAL_PLAYER_UPDATE")
public final class PlayerPartialUpdate implements IncomingMessage {
   @NotNull
   public static final PlayerPartialUpdateCompanion Companion = new PlayerPartialUpdateCompanion(null);
   @NotNull
   private final UUID id;
   @Nullable
   private final SeraphData payload;
   @Nullable
   private final String error;
   private final int version;
   @JvmField
   @NotNull
   private static final Lazy<KSerializer<Object>>[] childSerializerCache;

   public PlayerPartialUpdate(@NotNull UUID id, @Nullable SeraphData payload, @Nullable String error, int version) {
      this.id = id;
      this.payload = payload;
      this.error = error;
      this.version = version;
   }

   public PlayerPartialUpdate(UUID uuid, SeraphData seraphData, String error, int version, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(uuid, ((mask & 2) != 0) ? null : seraphData, ((mask & 4) != 0) ? null : error, ((mask & 8) != 0) ? 1 : version);
   }

   @NotNull
   public final UUID getId() {
      return this.id;
   }

   public static void idAnnotations() {
   }

   @Nullable
   public final SeraphData getPayload() {
      return this.payload;
   }

   @Nullable
   public final String getError() {
      return this.error;
   }

   @Override
   public int getVersion() {
      return this.version;
   }

   @NotNull
   public final UUID component1() {
      return this.id;
   }

   @Nullable
   public final SeraphData component2() {
      return this.payload;
   }

   @Nullable
   public final String component3() {
      return this.error;
   }

   public final int component4() {
      return this.version;
   }

   @NotNull
   public final PlayerPartialUpdate copy(@NotNull UUID id, @Nullable SeraphData seraphData, @Nullable String error, int version) {
      return new PlayerPartialUpdate(id, seraphData, error, version);
   }

   public static PlayerPartialUpdate copyWithDefaults(PlayerPartialUpdate playerPartialUpdate, UUID uuid, SeraphData seraphData, String error, int version, int mask, Object unused) {
      if ((mask & 1) != 0) {
         uuid = playerPartialUpdate.id;
      }

      if ((mask & 2) != 0) {
         seraphData = playerPartialUpdate.payload;
      }

      if ((mask & 4) != 0) {
         error = playerPartialUpdate.error;
      }

      if ((mask & 8) != 0) {
         version = playerPartialUpdate.version;
      }

      return playerPartialUpdate.copy(uuid, seraphData, error, version);
   }

   @NotNull
   @Override
   public String toString() {
      return "PlayerPartialUpdate(id=" + this.id + ", payload=" + this.payload + ", error=" + this.error + ", version=" + this.version + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.id.hashCode();
      hash = hash * 31 + (this.payload == null ? 0 : this.payload.hashCode());
      hash = hash * 31 + (this.error == null ? 0 : this.error.hashCode());
      return hash * 31 + Integer.hashCode(this.version);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof PlayerPartialUpdate)) {
         return false;
      } else {
         PlayerPartialUpdate playerPartialUpdate = (PlayerPartialUpdate)other;
         if (!Intrinsics.areEqual(this.id, playerPartialUpdate.id)) {
            return false;
         } else if (!Intrinsics.areEqual(this.payload, playerPartialUpdate.payload)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.error, playerPartialUpdate.error) && this.version == playerPartialUpdate.version;
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(PlayerPartialUpdate playerPartialUpdate, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      Lazy[] serializers = childSerializerCache;
      compositeEncoder.encodeSerializableElement(serialDescriptor, 0, (SerializationStrategy<? super UUID>)serializers[0].getValue(), playerPartialUpdate.id);
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || playerPartialUpdate.payload != null) {
         compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 1, SeraphDataSerializer.INSTANCE, playerPartialUpdate.payload);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || playerPartialUpdate.error != null) {
         compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, playerPartialUpdate.error);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || playerPartialUpdate.getVersion() != 1) {
         compositeEncoder.encodeIntElement(serialDescriptor, 3, playerPartialUpdate.getVersion());
      }
   }

   public PlayerPartialUpdate(int mask, UUID id, SeraphData payload, String error, int version, SerializationConstructorMarker serializationConstructorMarker) {
      super();
      if (1 != (1 & mask)) {
         PluginExceptionsKt.throwMissingFieldException(mask, 1, PlayerPartialUpdateSerializer.INSTANCE.getDescriptor());
      }

      this.id = id;
      if ((mask & 2) == 0) {
         this.payload = null;
      } else {
         this.payload = payload;
      }

      if ((mask & 4) == 0) {
         this.error = null;
      } else {
         this.error = error;
      }

      if ((mask & 8) == 0) {
         this.version = 1;
      } else {
         this.version = version;
      }
   }

   public static final Lazy[] getChildSerializerCache() {
      return childSerializerCache;
   }

   static {
      Lazy[] serializers = new Lazy[]{LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> new UuidSerializer()), null, null, null};
      childSerializerCache = serializers;
   }
}
