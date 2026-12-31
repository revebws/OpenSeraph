package si.seraph.mod.network;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.api.GuildResponseEnvelope;
import si.seraph.mod.api.GuildResponseEnvelopeSerializer;
import si.seraph.mod.api.SeraphBlacklistData;
import si.seraph.mod.api.SeraphBlacklistDataSerializer;
import si.seraph.mod.api.SeraphClientData;
import si.seraph.mod.api.SeraphClientDataSerializer;
import si.seraph.mod.api.SeraphPingData;
import si.seraph.mod.api.SeraphPingDataSerializer;
import si.seraph.mod.util.OffsetDateTimeSerializer;

@Serializable
public final class SeraphData {
   @NotNull
   public static final SeraphDataCompanion Companion = new SeraphDataCompanion(null);
   @Nullable
   private final SeraphPingData ping;
   @Nullable
   private final List<SeraphClientData> client;
   @Nullable
   private final SeraphHypixelData player;
   @Nullable
   private final GuildResponseEnvelope guild;
   @Nullable
   private final SeraphBlacklistData blacklist;
   @Nullable
   private final OffsetDateTime updatedAt;
   @JvmField
   @NotNull
   private static final Lazy<KSerializer<Object>>[] childSerializerCache;

   public SeraphData(
      @Nullable SeraphPingData ping,
      @Nullable List<SeraphClientData> client,
      @Nullable SeraphHypixelData player,
      @Nullable GuildResponseEnvelope guild,
      @Nullable SeraphBlacklistData blacklist,
      @Nullable OffsetDateTime updatedAt
   ) {
      this.ping = ping;
      this.client = client;
      this.player = player;
      this.guild = guild;
      this.blacklist = blacklist;
      this.updatedAt = updatedAt;
   }

   public SeraphData(
      SeraphPingData seraphPingData,
      List client,
      SeraphHypixelData seraphHypixelData,
      GuildResponseEnvelope guildResponseEnvelope,
      SeraphBlacklistData seraphBlacklistData,
      OffsetDateTime offsetDateTime,
      int mask,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(
         ((mask & 1) != 0) ? null : seraphPingData,
         ((mask & 2) != 0) ? new ArrayList() : client,
         ((mask & 4) != 0) ? null : seraphHypixelData,
         ((mask & 8) != 0) ? null : guildResponseEnvelope,
         ((mask & 16) != 0) ? null : seraphBlacklistData,
         ((mask & 32) != 0) ? null : offsetDateTime
      );
   }

   @Nullable
   public final SeraphPingData getPing() {
      return this.ping;
   }

   @Nullable
   public final List<SeraphClientData> getClient() {
      return this.client;
   }

   @Nullable
   public final SeraphHypixelData getPlayer() {
      return this.player;
   }

   @Nullable
   public final GuildResponseEnvelope getGuild() {
      return this.guild;
   }

   @Nullable
   public final SeraphBlacklistData getBlacklist() {
      return this.blacklist;
   }

   @Nullable
   public final OffsetDateTime getUpdatedAt() {
      return this.updatedAt;
   }

   @Nullable
   public final SeraphPingData component1() {
      return this.ping;
   }

   @Nullable
   public final List<SeraphClientData> component2() {
      return this.client;
   }

   @Nullable
   public final SeraphHypixelData component3() {
      return this.player;
   }

   @Nullable
   public final GuildResponseEnvelope component4() {
      return this.guild;
   }

   @Nullable
   public final SeraphBlacklistData component5() {
      return this.blacklist;
   }

   @Nullable
   public final OffsetDateTime component6() {
      return this.updatedAt;
   }

   @NotNull
   public final SeraphData copy(
      @Nullable SeraphPingData seraphPingData,
      @Nullable List<SeraphClientData> client,
      @Nullable SeraphHypixelData seraphHypixelData,
      @Nullable GuildResponseEnvelope guildResponseEnvelope,
      @Nullable SeraphBlacklistData seraphBlacklistData,
      @Nullable OffsetDateTime offsetDateTime
   ) {
      return new SeraphData(seraphPingData, client, seraphHypixelData, guildResponseEnvelope, seraphBlacklistData, offsetDateTime);
   }

   public static SeraphData copy$default(
      SeraphData seraphData,
      SeraphPingData seraphPingData,
      List client,
      SeraphHypixelData seraphHypixelData,
      GuildResponseEnvelope guildResponseEnvelope,
      SeraphBlacklistData seraphBlacklistData,
      OffsetDateTime offsetDateTime,
      int mask,
      Object unused
   ) {
      if ((mask & 1) != 0) {
         seraphPingData = seraphData.ping;
      }

      if ((mask & 2) != 0) {
         client = seraphData.client;
      }

      if ((mask & 4) != 0) {
         seraphHypixelData = seraphData.player;
      }

      if ((mask & 8) != 0) {
         guildResponseEnvelope = seraphData.guild;
      }

      if ((mask & 16) != 0) {
         seraphBlacklistData = seraphData.blacklist;
      }

      if ((mask & 32) != 0) {
         offsetDateTime = seraphData.updatedAt;
      }

      return seraphData.copy(seraphPingData, client, seraphHypixelData, guildResponseEnvelope, seraphBlacklistData, offsetDateTime);
   }

   @NotNull
   @Override
   public String toString() {
      return "SeraphData(ping="
         + this.ping
         + ", client="
         + this.client
         + ", player="
         + this.player
         + ", guild="
         + this.guild
         + ", blacklist="
         + this.blacklist
         + ", updatedAt="
         + this.updatedAt
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.ping == null ? 0 : this.ping.hashCode();
      hash = hash * 31 + (this.client == null ? 0 : this.client.hashCode());
      hash = hash * 31 + (this.player == null ? 0 : this.player.hashCode());
      hash = hash * 31 + (this.guild == null ? 0 : this.guild.hashCode());
      hash = hash * 31 + (this.blacklist == null ? 0 : this.blacklist.hashCode());
      return hash * 31 + (this.updatedAt == null ? 0 : this.updatedAt.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof SeraphData)) {
         return false;
      } else {
         SeraphData seraphData = (SeraphData)other;
         if (!Intrinsics.areEqual(this.ping, seraphData.ping)) {
            return false;
         } else if (!Intrinsics.areEqual(this.client, seraphData.client)) {
            return false;
         } else if (!Intrinsics.areEqual(this.player, seraphData.player)) {
            return false;
         } else if (!Intrinsics.areEqual(this.guild, seraphData.guild)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.blacklist, seraphData.blacklist) && Intrinsics.areEqual(this.updatedAt, seraphData.updatedAt);
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(SeraphData seraphData, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      Lazy[] serializers = childSerializerCache;
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || seraphData.ping != null) {
         compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 0, SeraphPingDataSerializer.INSTANCE, seraphData.ping);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || !Intrinsics.areEqual(seraphData.client, new ArrayList())) {
         compositeEncoder.encodeNullableSerializableElement(
            serialDescriptor, 1, (SerializationStrategy<? super List<SeraphClientData>>)serializers[1].getValue(), seraphData.client
         );
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || seraphData.player != null) {
         compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 2, SeraphHypixelDataSerializer.INSTANCE, seraphData.player);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || seraphData.guild != null) {
         compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 3, GuildResponseEnvelopeSerializer.INSTANCE, seraphData.guild);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 4) || seraphData.blacklist != null) {
         compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 4, SeraphBlacklistDataSerializer.INSTANCE, seraphData.blacklist);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 5) || seraphData.updatedAt != null) {
         compositeEncoder.encodeNullableSerializableElement(
            serialDescriptor, 5, (SerializationStrategy<? super OffsetDateTime>)serializers[5].getValue(), seraphData.updatedAt
         );
      }
   }

   public SeraphData(
      int mask,
      SeraphPingData ping,
      List client,
      SeraphHypixelData player,
      GuildResponseEnvelope guild,
      SeraphBlacklistData blacklist,
      OffsetDateTime updatedAt,
      SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, SeraphDataSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.ping = null;
      } else {
         this.ping = ping;
      }

      if ((mask & 2) == 0) {
         this.client = new ArrayList<>();
      } else {
         this.client = client;
      }

      if ((mask & 4) == 0) {
         this.player = null;
      } else {
         this.player = player;
      }

      if ((mask & 8) == 0) {
         this.guild = null;
      } else {
         this.guild = guild;
      }

      if ((mask & 16) == 0) {
         this.blacklist = null;
      } else {
         this.blacklist = blacklist;
      }

      if ((mask & 32) == 0) {
         this.updatedAt = null;
      } else {
         this.updatedAt = updatedAt;
      }
   }

   public SeraphData() {
      this(null, null, null, null, null, null, 63, null);
   }

   public static final Lazy[] getChildSerializerCache() {
      return childSerializerCache;
   }

   static {
      Lazy[] serializers = new Lazy[]{
         null,
         LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> new ArrayListSerializer<>(SeraphClientDataSerializer.INSTANCE)),
         null,
         null,
         null,
         LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> new OffsetDateTimeSerializer())
      };
      childSerializerCache = serializers;
   }
}
