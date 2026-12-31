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
@SerialName("FETCH_PLAYERS")
public final class PlayersFetch implements OutgoingMessage {
   @NotNull
   public static final PlayersFetchCompanion Companion = new PlayersFetchCompanion(null);
   @NotNull
   private final List<UUID> ids;
   private final boolean dontReply;
   @NotNull
   private final List<String> options;
   private final int version;
   @JvmField
   @NotNull
   private static final Lazy<KSerializer<Object>>[] childSerializerCache;

   public PlayersFetch(@NotNull List<UUID> ids, boolean dontReply, @NotNull List<String> options, int version) {
      this.ids = ids;
      this.dontReply = dontReply;
      this.options = options;
      this.version = version;
   }

   public PlayersFetch(List ids, boolean dontReply, List options, int version, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(ids, (mask & 2) == 0 && dontReply, ((mask & 4) != 0) ? CollectionsKt.emptyList() : options, ((mask & 8) != 0) ? 1 : version);
   }

   @NotNull
   public final List<UUID> getIds() {
      return this.ids;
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
   public final List<UUID> component1() {
      return this.ids;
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
   public final PlayersFetch copy(@NotNull List<UUID> ids, boolean dontReply, @NotNull List<String> options, int version) {
      return new PlayersFetch(ids, dontReply, options, version);
   }

   public static PlayersFetch copyWithDefaults(PlayersFetch playersFetch, List ids, boolean dontReply, List options, int version, int mask, Object unused) {
      if ((mask & 1) != 0) {
         ids = playersFetch.ids;
      }

      if ((mask & 2) != 0) {
         dontReply = playersFetch.dontReply;
      }

      if ((mask & 4) != 0) {
         options = playersFetch.options;
      }

      if ((mask & 8) != 0) {
         version = playersFetch.version;
      }

      return playersFetch.copy(ids, dontReply, options, version);
   }

   @NotNull
   @Override
   public String toString() {
      return "PlayersFetch(ids=" + this.ids + ", dontReply=" + this.dontReply + ", options=" + this.options + ", version=" + this.version + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.ids.hashCode();
      hash = hash * 31 + Boolean.hashCode(this.dontReply);
      hash = hash * 31 + this.options.hashCode();
      return hash * 31 + Integer.hashCode(this.version);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof PlayersFetch)) {
         return false;
      } else {
         PlayersFetch playersFetch = (PlayersFetch)other;
         if (!Intrinsics.areEqual(this.ids, playersFetch.ids)) {
            return false;
         } else if (this.dontReply != playersFetch.dontReply) {
            return false;
         } else {
            return Intrinsics.areEqual(this.options, playersFetch.options) && this.version == playersFetch.version;
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(PlayersFetch playersFetch, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      Lazy[] serializers = childSerializerCache;
      compositeEncoder.encodeSerializableElement(serialDescriptor, 0, (SerializationStrategy<? super List<UUID>>)serializers[0].getValue(), playersFetch.ids);
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || playersFetch.dontReply) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 1, playersFetch.dontReply);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || !Intrinsics.areEqual(playersFetch.options, CollectionsKt.emptyList())) {
         compositeEncoder.encodeSerializableElement(
            serialDescriptor, 2, (SerializationStrategy<? super List<String>>)serializers[2].getValue(), playersFetch.options
         );
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || playersFetch.getVersion() != 1) {
         compositeEncoder.encodeIntElement(serialDescriptor, 3, playersFetch.getVersion());
      }
   }

   public PlayersFetch(int mask, List ids, boolean dontReply, List options, int version, SerializationConstructorMarker serializationConstructorMarker) {
      super();
      if (1 != (1 & mask)) {
         PluginExceptionsKt.throwMissingFieldException(mask, 1, PlayersFetchSerializer.INSTANCE.getDescriptor());
      }

      this.ids = ids;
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
         LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> new ArrayListSerializer<>(new UuidSerializer())),
         null,
         LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> new ArrayListSerializer<>(StringSerializer.INSTANCE)),
         null
      };
      childSerializerCache = serializers;
   }
}
