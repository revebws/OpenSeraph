package si.seraph.mod.overlay;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;

import com.mojang.authlib.GameProfile;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.minecraft.client.network.NetworkPlayerInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.api.CustomTagSchema;
import si.seraph.mod.api.GuildResponse;
import si.seraph.mod.api.GuildResponseEnvelope;
import si.seraph.mod.api.HypixelData;
import si.seraph.mod.api.SeraphBlacklistData;
import si.seraph.mod.api.SeraphClientData;
import si.seraph.mod.api.SeraphPingData;
import si.seraph.mod.command.NicknamedPlayer;
import si.seraph.mod.network.HypixelDataConverter;
import si.seraph.mod.network.PlayerUpdate;
import si.seraph.mod.network.SeraphData;
import si.seraph.mod.network.SeraphHypixelData;
import si.seraph.mod.settings.SettingsExtensions;
import si.seraph.mod.util.AsyncState;
import si.seraph.mod.util.AsyncStates;
import si.seraph.mod.util.Done;
import si.seraph.mod.util.Error;
import si.seraph.mod.util.Loading;

public final class PlayerData {
   @NotNull
   private final String name;
   @NotNull
   private AsyncState<UUID> uuid;
   @NotNull
   private AsyncState<? extends List<SeraphClientData>> seraphClientData;
   @NotNull
   private AsyncState<SeraphPingData> seraphPingData;
   @NotNull
   private AsyncState<? extends List<CustomTagSchema>> seraphTags;
   @NotNull
   private AsyncState<SeraphBlacklistData> blacklistData;
   @NotNull
   private AsyncState<HypixelData> hypixelData;
   @NotNull
   private AsyncState<GuildResponse> guildData;
   @Nullable
   private NicknamedPlayer nicknameData;
   @NotNull
   private final ConcurrentLinkedQueue<CustomTagSchema> customTags;
   @Nullable
   private final InGamePlayerData inGameData;
   private boolean autoblockFlagged;
   @Nullable
   private SeraphHypixelData seraphHypixelData;

   public PlayerData(
      @NotNull String name,
      @NotNull AsyncState<UUID> uuid,
      @NotNull AsyncState<? extends List<SeraphClientData>> seraphClientData,
      @NotNull AsyncState<SeraphPingData> seraphPingData,
      @NotNull AsyncState<? extends List<CustomTagSchema>> seraphTags,
      @NotNull AsyncState<SeraphBlacklistData> blacklistData,
      @NotNull AsyncState<HypixelData> hypixelData,
      @NotNull AsyncState<GuildResponse> guildData,
      @Nullable NicknamedPlayer nicknameData,
      @NotNull ConcurrentLinkedQueue<CustomTagSchema> customTags,
      @Nullable InGamePlayerData inGameData,
      boolean autoblockFlagged
   ) {
      this.name = name;
      this.uuid = uuid;
      this.seraphClientData = seraphClientData;
      this.seraphPingData = seraphPingData;
      this.seraphTags = seraphTags;
      this.blacklistData = blacklistData;
      this.hypixelData = hypixelData;
      this.guildData = guildData;
      this.nicknameData = nicknameData;
      this.customTags = customTags;
      this.inGameData = inGameData;
      this.autoblockFlagged = autoblockFlagged;
   }

   public PlayerData(
      String name,
      AsyncState asyncState,
      AsyncState seraphClientData,
      AsyncState seraphPingData,
      AsyncState seraphTags,
      AsyncState blacklistData,
      AsyncState hypixelData,
      AsyncState guildData,
      NicknamedPlayer nicknamedPlayer,
      ConcurrentLinkedQueue customTags,
      InGamePlayerData inGamePlayerData,
      boolean autoblockFlagged,
      int mask,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(
         name,
         ((mask & 2) != 0) ? Loading.INSTANCE : asyncState,
         ((mask & 4) != 0) ? Loading.INSTANCE : seraphClientData,
         ((mask & 8) != 0) ? Loading.INSTANCE : seraphPingData,
         ((mask & 16) != 0) ? Loading.INSTANCE : seraphTags,
         ((mask & 32) != 0) ? Loading.INSTANCE : blacklistData,
         ((mask & 64) != 0) ? Loading.INSTANCE : hypixelData,
         ((mask & 128) != 0) ? Loading.INSTANCE : guildData,
         ((mask & 256) != 0) ? null : nicknamedPlayer,
         ((mask & 512) != 0) ? new ConcurrentLinkedQueue() : customTags,
         ((mask & 1024) != 0) ? null : inGamePlayerData,
         ((mask & 2048) == 0 && autoblockFlagged)
      );
   }

   @NotNull
   public final String getName() {
      return this.name;
   }

   @NotNull
   public final AsyncState<UUID> getUuid() {
      return this.uuid;
   }

   public final void setUuid(@NotNull AsyncState<UUID> value) {
      this.uuid = value;
   }

   @NotNull
   public final AsyncState<List<SeraphClientData>> getSeraphClientData() {
      return (AsyncState<List<SeraphClientData>>)this.seraphClientData;
   }

   public final void setSeraphClientData(@NotNull AsyncState<? extends List<SeraphClientData>> value) {
      this.seraphClientData = value;
   }

   @NotNull
   public final AsyncState<SeraphPingData> getSeraphPingDataState() {
      return this.seraphPingData;
   }

   public final void setSeraphPingData(@NotNull AsyncState<SeraphPingData> value) {
      this.seraphPingData = value;
   }

   @NotNull
   public final AsyncState<List<CustomTagSchema>> getSeraphTagsState() {
      return (AsyncState<List<CustomTagSchema>>)this.seraphTags;
   }

   public final void setSeraphTags(@NotNull AsyncState<? extends List<CustomTagSchema>> value) {
      this.seraphTags = value;
   }

   @NotNull
   public final AsyncState<SeraphBlacklistData> getBlacklistState() {
      return this.blacklistData;
   }

   public final void setBlacklistData(@NotNull AsyncState<SeraphBlacklistData> value) {
      this.blacklistData = value;
   }

   @NotNull
   public final AsyncState<HypixelData> getHypixelData() {
      return this.hypixelData;
   }

   public final void setHypixelData(@NotNull AsyncState<HypixelData> value) {
      this.hypixelData = value;
   }

   @NotNull
   public final AsyncState<GuildResponse> getGuildData() {
      return this.guildData;
   }

   public final void setGuildData(@NotNull AsyncState<GuildResponse> value) {
      this.guildData = value;
   }

   @Nullable
   public final NicknamedPlayer getNicknameData() {
      return this.nicknameData;
   }

   public final void setNicknameData(@Nullable NicknamedPlayer nicknamedPlayer) {
      this.nicknameData = nicknamedPlayer;
   }

   @NotNull
   public final ConcurrentLinkedQueue<CustomTagSchema> getCustomTags() {
      return this.customTags;
   }

   @Nullable
   public final InGamePlayerData getInGamePlayerData() {
      return this.inGameData;
   }

   public final boolean isAutoblockFlagged() {
      return this.autoblockFlagged;
   }

   public final void setAutoblockFlagged(boolean autoblockFlagged) {
      this.autoblockFlagged = autoblockFlagged;
   }

   public final void applySeraphData(@NotNull SeraphData payload, boolean isPartial) {
      if (!SettingsExtensions.hasApiAccess(Seraph.INSTANCE.getSettingsView())) {
         SeraphHypixelData player = payload.getPlayer();
         if (player != null) {
            SeraphHypixelData seraphHypixelData = player;
            if (seraphHypixelData != this.seraphHypixelData) {
               this.seraphHypixelData = seraphHypixelData;
               this.hypixelData = new Done<>(new HypixelData(HypixelDataConverter.toPlayerJson(seraphHypixelData)));
            }
         }

         GuildResponseEnvelope guildResponseEnvelope = payload.getGuild();
         if (guildResponseEnvelope != null) {
            GuildResponse guild = guildResponseEnvelope.getGuild();
            if (guild != null) {
               GuildResponse guildResponse = guild;
               this.guildData = new Done<>(guildResponse);
            }
         }
      }

      List client = payload.getClient();
      if (client != null) {
         List value = client;
         this.seraphClientData = new Done<>(value);
      }

      SeraphPingData ping = payload.getPing();
      if (ping != null) {
         SeraphPingData seraphPingData = ping;
         this.seraphPingData = new Done<>(seraphPingData);
      }

      if (!isPartial) {
         if (this.seraphClientData instanceof Loading) {
            this.seraphClientData = new Done<>(CollectionsKt.emptyList());
         }

         if (this.seraphPingData instanceof Loading) {
            this.seraphPingData = new Done<>(null);
         }
      }
   }

   public static void applySeraphData$default(PlayerData playerData, SeraphData seraphData, boolean isPartial, int mask, Object unused) {
      if ((mask & 2) != 0) {
         isPartial = true;
      }

      playerData.applySeraphData(seraphData, isPartial);
   }

   @NotNull
   public final Unit applyCachedSeraphData() {
      UUID resolvedUuid = this.getResolvedUuid();
      if (resolvedUuid != null) {
         UUID uUID = resolvedUuid;
         PlayerUpdate playerUpdate = Seraph.INSTANCE.getSeraphWebSocketClient().getCachedPlayerUpdate(uUID);
         if (playerUpdate != null) {
            SeraphData payload = playerUpdate.getPayload();
            if (payload != null) {
               SeraphData seraphData = payload;
               applySeraphData$default(this, seraphData, false, 2, null);
               return Unit.INSTANCE;
            }
         }

         return Unit.INSTANCE;
      } else {
         return Unit.INSTANCE;
      }
   }

   public final boolean isBlacklisted() {
      return AsyncStates.getOrNull(this.blacklistData) != null;
   }

   public final boolean isNicked() {
      AsyncState asyncState = this.uuid;
      boolean nicked;
      if (asyncState instanceof Error) {
         Throwable throwable = ((Error)asyncState).getError();
         if (!(throwable instanceof OverlayFetchException) && (!(throwable instanceof PlayerLookupException) || this.inGameData == null)) {
            nicked = false;
         } else {
            nicked = true;
         }
      } else {
         nicked = false;
      }

      return nicked;
   }

   @NotNull
   public final String getFormattedName() {
      StringBuilder nameBuilder = new StringBuilder();
      StringBuilder builder;
      GameModeData gameModeData;
      if (this.inGameData == null) {
         InGamePlayerData inGamePlayerData = this.inGameData;
         StringBuilder stringBuilder = nameBuilder;
         gameModeData = null;
         builder = stringBuilder;
      } else {
         gameModeData = this.inGameData.getMode();
         builder = nameBuilder;
      }

      StringBuilder resultBuilder;
      String nameSegment;
      if (!(gameModeData instanceof Bedwars)) {
         if (!(gameModeData instanceof Skywars)) {
            if (!(gameModeData instanceof Duels)) {
               if (gameModeData != null) {
                  throw new NoWhenBranchMatchedException();
               }

               StringBuilder plainBuilder;
               StringBuilder rankedBuilder;
               String rankPrefix;
               label44: {
                  StringBuilder rankBuilder = new StringBuilder();
                  HypixelData hypixelData = AsyncStates.getOrNull(this.hypixelData);
                  StringBuilder fallbackBuilder;
                  StringBuilder fallbackRankBuilder;
                  if (hypixelData == null) {
                     fallbackRankBuilder = rankBuilder;
                     fallbackBuilder = builder;
                  } else {
                     String hypixelRank = hypixelData.getRankPrefix();
                     if (hypixelRank != null) {
                        rankPrefix = hypixelRank;
                        rankedBuilder = rankBuilder;
                        plainBuilder = builder;
                        break label44;
                     }

                     fallbackRankBuilder = rankBuilder;
                     fallbackBuilder = builder;
                  }

                  rankPrefix = "§7";
                  rankedBuilder = fallbackRankBuilder;
                  plainBuilder = fallbackBuilder;
               }

               nameSegment = rankedBuilder.append(rankPrefix).append(this.getDisplayName()).toString();
               resultBuilder = plainBuilder;
            } else {
               String teamPrefix = ((Duels)gameModeData).getTeamPrefix();
               StringBuilder duelsBuilder;
               String duelsPrefix;
               if (teamPrefix != null) {
                  duelsPrefix = teamPrefix;
                  duelsBuilder = builder;
               } else {
                  duelsPrefix = "";
                  duelsBuilder = builder;
               }

               nameSegment = duelsPrefix + this.getDisplayName();
               resultBuilder = duelsBuilder;
            }
         } else {
            String teamPrefix = ((Skywars)gameModeData).getTeamPrefix();
            StringBuilder skywarsBuilder;
            String skywarsPrefix;
            if (teamPrefix != null) {
               skywarsPrefix = teamPrefix;
               skywarsBuilder = builder;
            } else {
               skywarsPrefix = "";
               skywarsBuilder = builder;
            }

            nameSegment = skywarsPrefix + this.getDisplayName();
            resultBuilder = skywarsBuilder;
         }
      } else {
         nameSegment = ((Bedwars)gameModeData).getTeam().getTabPrefix() + this.getDisplayName();
         resultBuilder = builder;
      }

      return resultBuilder.append(nameSegment).append(PlayerDataExtensions.getNametagIcons(this)).toString();
   }

   @NotNull
   public final String getDisplayName() {
      if (this.nicknameData == null) {
         NicknamedPlayer nicknamedPlayer = this.nicknameData;
      } else {
         String playerName = this.nicknameData.getPlayerName();
         if (playerName != null) {
            String realName = playerName;
            String differingName = (!StringsKt.equals(realName, this.name, true)) ? realName : null;

            if (differingName != null) {
               String name = Seraph.INSTANCE.getSettingsView().isShowNicknameNextToRealUser()
                  ? this.name + " (" + differingName + ')'
                  : this.name;

               if (name != null) {
                  return name;
               }
            }
         }
      }

      return this.name;
   }

   @Nullable
   public final UUID getTabUuid() {
      if (this.inGameData == null) {
         InGamePlayerData inGamePlayerData = this.inGameData;
      } else {
         NetworkPlayerInfo networkPlayerInfo = this.inGameData.getInfo();
         if (networkPlayerInfo != null) {
            GameProfile gameProfile = networkPlayerInfo.getGameProfile();
            if (gameProfile != null) {
               return gameProfile.getId();
            }
         }
      }

      return null;
   }

   @Nullable
   public final String getTabName() {
      if (this.inGameData == null) {
         InGamePlayerData inGamePlayerData = this.inGameData;
      } else {
         NetworkPlayerInfo networkPlayerInfo = this.inGameData.getInfo();
         if (networkPlayerInfo != null) {
            GameProfile gameProfile = networkPlayerInfo.getGameProfile();
            if (gameProfile != null) {
               return gameProfile.getName();
            }
         }
      }

      return null;
   }

   @Nullable
   public final UUID getResolvedUuid() {
      UUID uUID = AsyncStates.getOrNull(this.uuid);
      return uUID != null ? uUID : this.getTabUuid();
   }

   @NotNull
   public final String component1() {
      return this.name;
   }

   @NotNull
   public final AsyncState<UUID> component2() {
      return this.uuid;
   }

   @NotNull
   public final AsyncState<List<SeraphClientData>> component3() {
      return (AsyncState<List<SeraphClientData>>)this.seraphClientData;
   }

   @NotNull
   public final AsyncState<SeraphPingData> getSeraphPingData() {
      return this.seraphPingData;
   }

   @NotNull
   public final AsyncState<List<CustomTagSchema>> getSeraphTags() {
      return (AsyncState<List<CustomTagSchema>>)this.seraphTags;
   }

   @NotNull
   public final AsyncState<SeraphBlacklistData> getBlacklistData() {
      return this.blacklistData;
   }

   @NotNull
   public final AsyncState<HypixelData> component7() {
      return this.hypixelData;
   }

   @NotNull
   public final AsyncState<GuildResponse> component8() {
      return this.guildData;
   }

   @Nullable
   public final NicknamedPlayer component9() {
      return this.nicknameData;
   }

   @NotNull
   public final ConcurrentLinkedQueue<CustomTagSchema> component10() {
      return this.customTags;
   }

   @Nullable
   public final InGamePlayerData getInGameData() {
      return this.inGameData;
   }

   public final boolean component12() {
      return this.autoblockFlagged;
   }

   @NotNull
   public final PlayerData copy(
      @NotNull String name,
      @NotNull AsyncState<UUID> uuid,
      @NotNull AsyncState<? extends List<SeraphClientData>> seraphClientData,
      @NotNull AsyncState<SeraphPingData> seraphPingData,
      @NotNull AsyncState<? extends List<CustomTagSchema>> seraphTags,
      @NotNull AsyncState<SeraphBlacklistData> blacklistData,
      @NotNull AsyncState<HypixelData> hypixelData,
      @NotNull AsyncState<GuildResponse> guildData,
      @Nullable NicknamedPlayer nicknamedPlayer,
      @NotNull ConcurrentLinkedQueue<CustomTagSchema> customTags,
      @Nullable InGamePlayerData inGamePlayerData,
      boolean autoblockFlagged
   ) {
      return new PlayerData(
         name, uuid, seraphClientData, seraphPingData, seraphTags, blacklistData, hypixelData, guildData, nicknamedPlayer, customTags, inGamePlayerData, autoblockFlagged
      );
   }

   @NotNull
   @Override
   public String toString() {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("PlayerData(name=")
         .append(this.name)
         .append(", uuid=")
         .append(this.uuid)
         .append(", seraphClientData=")
         .append(this.seraphClientData)
         .append(", seraphPingData=")
         .append(this.seraphPingData)
         .append(", seraphTags=")
         .append(this.seraphTags)
         .append(", blacklistData=")
         .append(this.blacklistData)
         .append(", hypixelData=")
         .append(this.hypixelData)
         .append(", guildData=")
         .append(this.guildData)
         .append(", nicknameData=")
         .append(this.nicknameData)
         .append(", customTags=")
         .append(this.customTags)
         .append(", inGameData=")
         .append(this.inGameData)
         .append(", autoblockFlagged=");
      stringBuilder.append(this.autoblockFlagged).append(')');
      return stringBuilder.toString();
   }

   @Override
   public int hashCode() {
      int hash = this.name.hashCode();
      hash = hash * 31 + this.uuid.hashCode();
      hash = hash * 31 + this.seraphClientData.hashCode();
      hash = hash * 31 + this.seraphPingData.hashCode();
      hash = hash * 31 + this.seraphTags.hashCode();
      hash = hash * 31 + this.blacklistData.hashCode();
      hash = hash * 31 + this.hypixelData.hashCode();
      hash = hash * 31 + this.guildData.hashCode();
      int nameProduct = hash * 31;
      int uuidHash;
      int clientDataHash;
      if (this.nicknameData != null) {
         int uuidProduct = nameProduct;
         clientDataHash = this.nicknameData.hashCode();
         uuidHash = uuidProduct;
      } else {
         clientDataHash = 0;
         uuidHash = nameProduct;
      }

      hash = uuidHash + clientDataHash;
      hash = hash * 31 + this.customTags.hashCode();
      nameProduct = hash * 31;
      int pingHash;
      int tagsHash;
      if (this.inGameData != null) {
         int spareProduct = nameProduct;
         tagsHash = this.inGameData.hashCode();
         pingHash = spareProduct;
      } else {
         tagsHash = 0;
         pingHash = nameProduct;
      }

      hash = pingHash + tagsHash;
      return hash * 31 + Boolean.hashCode(this.autoblockFlagged);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof PlayerData)) {
         return false;
      } else {
         PlayerData playerData = (PlayerData)other;
         if (!Intrinsics.areEqual(this.name, playerData.name)) {
            return false;
         } else if (!Intrinsics.areEqual(this.uuid, playerData.uuid)) {
            return false;
         } else if (!Intrinsics.areEqual(this.seraphClientData, playerData.seraphClientData)) {
            return false;
         } else if (!Intrinsics.areEqual(this.seraphPingData, playerData.seraphPingData)) {
            return false;
         } else if (!Intrinsics.areEqual(this.seraphTags, playerData.seraphTags)) {
            return false;
         } else if (!Intrinsics.areEqual(this.blacklistData, playerData.blacklistData)) {
            return false;
         } else if (!Intrinsics.areEqual(this.hypixelData, playerData.hypixelData)) {
            return false;
         } else if (!Intrinsics.areEqual(this.guildData, playerData.guildData)) {
            return false;
         } else if (!Intrinsics.areEqual(this.nicknameData, playerData.nicknameData)) {
            return false;
         } else if (!Intrinsics.areEqual(this.customTags, playerData.customTags)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.inGameData, playerData.inGameData) && this.autoblockFlagged == playerData.autoblockFlagged;
         }
      }
   }
}
