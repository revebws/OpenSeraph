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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.util.BuildInfoLoader;
import si.seraph.mod.util.UuidSerializer;

@Serializable
@SerialName("SUBSCRIBE_UPDATES")
public final class UpdateSubscribe implements OutgoingMessage {
   @NotNull
   public static final UpdateSubscribeCompanion Companion = new UpdateSubscribeCompanion(null);
   @NotNull
   private final UUID id;
   @NotNull
   private final String clientVersion;
   @NotNull
   private final String clientChannel;
   private final int version;
   @JvmField
   @NotNull
   private static final Lazy<KSerializer<Object>>[] childSerializerCache;

   public UpdateSubscribe(@NotNull UUID id, @NotNull String clientVersion, @NotNull String clientChannel, int version) {
      this.id = id;
      this.clientVersion = clientVersion;
      this.clientChannel = clientChannel;
      this.version = version;
   }

   public UpdateSubscribe(UUID uuid, String clientVersion, String clientChannel, int version, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(
         ((mask & 1) != 0) ? new UUID(0L, 0L) : uuid,
         ((mask & 2) != 0) ? BuildInfoLoader.getBuildInfo().getFullVersion() : clientVersion,
         ((mask & 4) != 0) ? BuildInfoLoader.getBuildInfo().getReleaseChannel() : clientChannel,
         ((mask & 8) != 0) ? 1 : version
      );
   }

   @NotNull
   public final UUID getId() {
      return this.id;
   }

   public static void idAnnotations() {
   }

   @NotNull
   public final String getClientVersion() {
      return this.clientVersion;
   }

   public static void clientVersionAnnotations() {
   }

   @NotNull
   public final String getClientChannel() {
      return this.clientChannel;
   }

   public static void clientChannelAnnotations() {
   }

   @Override
   public int getVersion() {
      return this.version;
   }

   public static void versionAnnotations() {
   }

   @NotNull
   public final UUID component1() {
      return this.id;
   }

   @NotNull
   public final String component2() {
      return this.clientVersion;
   }

   @NotNull
   public final String component3() {
      return this.clientChannel;
   }

   public final int component4() {
      return this.version;
   }

   @NotNull
   public final UpdateSubscribe copy(@NotNull UUID id, @NotNull String clientVersion, @NotNull String clientChannel, int version) {
      return new UpdateSubscribe(id, clientVersion, clientChannel, version);
   }

   public static UpdateSubscribe copyWithDefaults(UpdateSubscribe updateSubscribe, UUID uuid, String clientVersion, String clientChannel, int version, int mask, Object unused) {
      if ((mask & 1) != 0) {
         uuid = updateSubscribe.id;
      }

      if ((mask & 2) != 0) {
         clientVersion = updateSubscribe.clientVersion;
      }

      if ((mask & 4) != 0) {
         clientChannel = updateSubscribe.clientChannel;
      }

      if ((mask & 8) != 0) {
         version = updateSubscribe.version;
      }

      return updateSubscribe.copy(uuid, clientVersion, clientChannel, version);
   }

   @NotNull
   @Override
   public String toString() {
      return "UpdateSubscribe(id="
         + this.id
         + ", clientVersion="
         + this.clientVersion
         + ", clientChannel="
         + this.clientChannel
         + ", version="
         + this.version
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.id.hashCode();
      hash = hash * 31 + this.clientVersion.hashCode();
      hash = hash * 31 + this.clientChannel.hashCode();
      return hash * 31 + Integer.hashCode(this.version);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof UpdateSubscribe)) {
         return false;
      } else {
         UpdateSubscribe updateSubscribe = (UpdateSubscribe)other;
         if (!Intrinsics.areEqual(this.id, updateSubscribe.id)) {
            return false;
         } else if (!Intrinsics.areEqual(this.clientVersion, updateSubscribe.clientVersion)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.clientChannel, updateSubscribe.clientChannel) && this.version == updateSubscribe.version;
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(UpdateSubscribe updateSubscribe, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      Lazy[] serializers = childSerializerCache;
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || !Intrinsics.areEqual(updateSubscribe.id, new UUID(0L, 0L))) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 0, (SerializationStrategy<? super UUID>)serializers[0].getValue(), updateSubscribe.id);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || !Intrinsics.areEqual(updateSubscribe.clientVersion, BuildInfoLoader.getBuildInfo().getFullVersion())) {
         compositeEncoder.encodeStringElement(serialDescriptor, 1, updateSubscribe.clientVersion);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || !Intrinsics.areEqual(updateSubscribe.clientChannel, BuildInfoLoader.getBuildInfo().getReleaseChannel())) {
         compositeEncoder.encodeStringElement(serialDescriptor, 2, updateSubscribe.clientChannel);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || updateSubscribe.getVersion() != 1) {
         compositeEncoder.encodeIntElement(serialDescriptor, 3, updateSubscribe.getVersion());
      }
   }

   public UpdateSubscribe(
      int mask, UUID id, String clientVersion, String clientChannel, int version, SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, UpdateSubscribeSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.id = new UUID(0L, 0L);
      } else {
         this.id = id;
      }

      if ((mask & 2) == 0) {
         this.clientVersion = BuildInfoLoader.getBuildInfo().getFullVersion();
      } else {
         this.clientVersion = clientVersion;
      }

      if ((mask & 4) == 0) {
         this.clientChannel = BuildInfoLoader.getBuildInfo().getReleaseChannel();
      } else {
         this.clientChannel = clientChannel;
      }

      if ((mask & 8) == 0) {
         this.version = 1;
      } else {
         this.version = version;
      }
   }

   public UpdateSubscribe() {
      this(null, null, null, 0, 15, null);
   }

   public static final Lazy[] getChildSerializerCache() {
      return childSerializerCache;
   }

   static {
      Lazy[] serializers = new Lazy[]{LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> new UuidSerializer()), null, null, null};
      childSerializerCache = serializers;
   }
}
