package si.seraph.mod.network;

import java.util.List;
import java.util.UUID;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt;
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
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.util.UuidSerializer;

@Serializable
@SerialName("FETCH_PLAYER")
public final class PlayerFetch implements OutgoingMessage {
   @NotNull
   public static final PlayerFetchCompanion Companion = new PlayerFetchCompanion(null);
   @NotNull
   private final UUID id;
   private final boolean dontReply;
   @NotNull
   private final List<String> options;
   private final int version;
   @JvmField
   @NotNull
   private static final Lazy<KSerializer<Object>>[] childSerializerCache;

   public PlayerFetch(@NotNull UUID id, boolean dontReply, @NotNull List<String> options, int version) {
      this.id = id;
      this.dontReply = dontReply;
      this.options = options;
      this.version = version;
   }

   public PlayerFetch(UUID uuid, boolean dontReply, List options, int version, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(uuid, (mask & 2) == 0 && dontReply, ((mask & 4) != 0) ? CollectionsKt.emptyList() : options, ((mask & 8) != 0) ? 1 : version);
   }

   @NotNull
   public final UUID getId() {
      return this.id;
   }

   public static void idAnnotations() {
   }

   public final boolean isDontReply() {
      return this.dontReply;
   }

   public static void dontReplyAnnotations() {
   }

   @NotNull
   public final List<String> getOptions() {
      return this.options;
   }

   public static void optionsAnnotations() {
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

   public final boolean component2() {
      return this.dontReply;
   }

   @NotNull
   public final List<String> component3() {
      return this.options;
   }

   public final int component4() {
      return this.version;
   }

   @NotNull
   public final PlayerFetch copy(@NotNull UUID id, boolean dontReply, @NotNull List<String> options, int version) {
      return new PlayerFetch(id, dontReply, options, version);
   }

   public static PlayerFetch copyWithDefaults(PlayerFetch playerFetch, UUID uuid, boolean dontReply, List options, int version, int mask, Object unused) {
      if ((mask & 1) != 0) {
         uuid = playerFetch.id;
      }

      if ((mask & 2) != 0) {
         dontReply = playerFetch.dontReply;
      }

      if ((mask & 4) != 0) {
         options = playerFetch.options;
      }

      if ((mask & 8) != 0) {
         version = playerFetch.version;
      }

      return playerFetch.copy(uuid, dontReply, options, version);
   }

   @NotNull
   @Override
   public String toString() {
      return "PlayerFetch(id=" + this.id + ", dontReply=" + this.dontReply + ", options=" + this.options + ", version=" + this.version + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.id.hashCode();
      hash = hash * 31 + Boolean.hashCode(this.dontReply);
      hash = hash * 31 + this.options.hashCode();
      return hash * 31 + Integer.hashCode(this.version);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof PlayerFetch)) {
         return false;
      } else {
         PlayerFetch playerFetch = (PlayerFetch)other;
         if (!Intrinsics.areEqual(this.id, playerFetch.id)) {
            return false;
         } else if (this.dontReply != playerFetch.dontReply) {
            return false;
         } else {
            return Intrinsics.areEqual(this.options, playerFetch.options) && this.version == playerFetch.version;
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(PlayerFetch playerFetch, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      Lazy[] serializers = childSerializerCache;
      compositeEncoder.encodeSerializableElement(serialDescriptor, 0, (SerializationStrategy<? super UUID>)serializers[0].getValue(), playerFetch.id);
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || playerFetch.dontReply) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 1, playerFetch.dontReply);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || !Intrinsics.areEqual(playerFetch.options, CollectionsKt.emptyList())) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 2, (SerializationStrategy<? super List<String>>)serializers[2].getValue(), playerFetch.options);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || playerFetch.getVersion() != 1) {
         compositeEncoder.encodeIntElement(serialDescriptor, 3, playerFetch.getVersion());
      }
   }

   public PlayerFetch(int mask, UUID id, boolean dontReply, List options, int version, SerializationConstructorMarker serializationConstructorMarker) {
      super();
      if (1 != (1 & mask)) {
         PluginExceptionsKt.throwMissingFieldException(mask, 1, PlayerFetchSerializer.INSTANCE.getDescriptor());
      }

      this.id = id;
      if ((mask & 2) == 0) {
         this.dontReply = false;
      } else {
         this.dontReply = dontReply;
      }

      if ((mask & 4) == 0) {
         this.options = CollectionsKt.emptyList();
      } else {
         this.options = options;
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
      Lazy[] serializers = new Lazy[]{
         LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> new UuidSerializer()),
         null,
         LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> new ArrayListSerializer<>(StringSerializer.INSTANCE)),
         null
      };
      childSerializerCache = serializers;
   }
}
