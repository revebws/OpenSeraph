package si.seraph.mod.overlay;

import java.io.BufferedWriter;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import com.mojang.authlib.GameProfile;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.io.path.PathsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.BooleanRef;
import kotlin.text.Charsets;
import kotlin.uuid.Uuid;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import net.hypixel.data.type.GameType;
import net.hypixel.data.type.ServerType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.IChatComponent;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.api.ApiClient;
import si.seraph.mod.command.NicknamedPlayer;
import si.seraph.mod.event.ClientTickEvent;
import si.seraph.mod.event.HypixelLocationUpdateEvent;
import si.seraph.mod.event.ModifyNametagEvent;
import si.seraph.mod.event.PlayerListEntryEvent;
import si.seraph.mod.event.PluginMessageEvent;
import si.seraph.mod.event.RenderTabListEvent;
import si.seraph.mod.event.ScoreNametagColorOverrideEvent;
import si.seraph.mod.event.ServerDisconnectEvent;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.event.WorldUnloadEvent;
import si.seraph.mod.feature.http.LocalHttpServer;
import si.seraph.mod.feature.http.WebserverPlayerEntry;
import si.seraph.mod.feature.http.WebserverPlayerResponse;
import si.seraph.mod.overlay.hud.BedwarsSession;
import si.seraph.mod.overlay.hud.DuelsSession;
import si.seraph.mod.overlay.hud.DuelsStatsOverlay;
import si.seraph.mod.overlay.hud.LobbySession;
import si.seraph.mod.overlay.hud.OverlayGameMode;
import si.seraph.mod.overlay.hud.OverlaySession;
import si.seraph.mod.overlay.hud.SkywarsSession;
import si.seraph.mod.settings.SettingsExtensions;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.Done;
import si.seraph.mod.util.Error;
import si.seraph.mod.util.FunctionAdapter;
import si.seraph.mod.util.GameModeInfo;
import si.seraph.mod.util.JsonFileStore;
import si.seraph.mod.util.KotlinDefaults;
import si.seraph.mod.util.KotlinInterop;
import si.seraph.mod.util.SkinTextureDecoder;

public final class OverlayManager {
   @NotNull
   private final OverlayRenderer overlayRenderer = new OverlayRenderer();
   @NotNull
   private final PlayerDataLoader playerDataLoader = new PlayerDataLoader();
   public OverlaySession session;
   @NotNull
   private final ConcurrentHashMap<String, PlayerData> trackedPlayers = new ConcurrentHashMap<>();
   @NotNull
   private final ConcurrentHashMap<UUID, String> namesByUuid = new ConcurrentHashMap<>();
   @NotNull
   private final LinkedHashMap<String, PlayerData> manualPlayers = new LinkedHashMap<>();
   @NotNull
   private final ConcurrentHashMap<String, NicknamedPlayer> nicknames;
   @NotNull
   private final AtomicLong sessionGeneration;
   @NotNull
   private final Timer timer;
   @NotNull
   private final AtomicLong fetchCounter;
   @NotNull
   private final ConcurrentHashMap<String, Long> latestFetchIds;
   @NotNull
   private final HashSet<UUID> queriedUuids;
   private boolean overlayHidden;

   public OverlayManager() {
      Object nicknames;
      JsonFileStore jsonFileStore = JsonFileStore.INSTANCE;
      String fileName = "nicknames";
      Path path = jsonFileStore.getPath().resolve(fileName + ".json");
      LinkOption[] linkOptions = new LinkOption[0];
      if (!Files.exists(path, Arrays.copyOf(linkOptions, linkOptions.length))) {
         nicknames = KotlinInterop.constructResult(null);
      } else {
         Object loaded;
         try {
            loaded = PathsKt.readText(path, Charsets.UTF_8);
            Json json = jsonFileStore.getJson();
            json.getSerializersModule();
            loaded = KotlinInterop.constructResult(
               json.decodeFromString(
                  (DeserializationStrategy<? extends Map<String, ? extends NicknamedPlayer>>)(
                     new LinkedHashMapSerializer<>(StringSerializer.INSTANCE, NicknamedPlayer.Companion.serializer())
                  ),
                  (String)loaded
               )
            );
         } catch (Exception exception) {
            Logger logger = SeraphInitializer.getLogger();
            Object[] loadErrorArgs = new Object[]{path, exception};
            logger.error("Failed to load file {}", loadErrorArgs);
            loaded = KotlinInterop.constructResult(ResultKt.createFailure(exception));
         }

         nicknames = loaded;
      }

      Object result = nicknames;
      Map savedNicknames = (Map)(KotlinInterop.getOrNull(result));
      if (savedNicknames == null) {
         savedNicknames = new LinkedHashMap();
      }

      Map initialNicknames = savedNicknames;
      this.nicknames = new ConcurrentHashMap<>(initialNicknames);
      this.sessionGeneration = new AtomicLong(0L);
      this.timer = new Timer("stats-auto-refresh", true);
      this.fetchCounter = new AtomicLong(0L);
      this.latestFetchIds = new ConcurrentHashMap<>();
      this.queriedUuids = new HashSet<>();
      startSession$default(this, null, 1, null);
   }

   @NotNull
   public final OverlayRenderer getOverlayRenderer() {
      return this.overlayRenderer;
   }

   @NotNull
   public final PlayerDataLoader getPlayerDataLoader() {
      return this.playerDataLoader;
   }

   @NotNull
   public final OverlaySession getSession() {
      if (this.session != null) {
         return this.session;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("session");
         return null;
      }
   }

   public final void setSession(@NotNull OverlaySession value) {
      this.session = value;
   }

   @NotNull
   public final ConcurrentHashMap<String, PlayerData> getTrackedPlayers() {
      return this.trackedPlayers;
   }

   @NotNull
   public final ConcurrentHashMap<UUID, String> getNamesByUuid() {
      return this.namesByUuid;
   }

   @NotNull
   public final LinkedHashMap<String, PlayerData> getManualPlayers() {
      return this.manualPlayers;
   }

   @NotNull
   public final ConcurrentHashMap<String, NicknamedPlayer> getNicknames() {
      return this.nicknames;
   }

   @NotNull
   public final HashSet<UUID> getQueriedUuids() {
      return this.queriedUuids;
   }

   @NotNull
   public final OverlayGameMode getOverlayGameMode() {
      OverlayGameMode overlayGameMode = this.getSession().getOverlayGameMode();
      if (overlayGameMode == null) {
         overlayGameMode = OverlayGameMode.Bedwars;
      }

      return overlayGameMode;
   }

   public final boolean addManualPlayer(@NotNull String name, @NotNull UUID id) {
      Map players = this.manualPlayers;
      String playerKey = name.toLowerCase(Locale.ROOT);
      BooleanRef booleanRef = new BooleanRef();
      Function1 callback = new ManualPlayerFactory(booleanRef, this, name, id);
      players.computeIfAbsent(playerKey, new FunctionAdapter(callback));
      return booleanRef.element;
   }

   public final boolean isManualPlayer(@NotNull String name) {
      return this.manualPlayers.containsKey(name.toLowerCase(Locale.ROOT));
   }

   @Nullable
   public final PlayerData removeManualPlayer(@NotNull String name) {
      return this.manualPlayers.remove(name.toLowerCase(Locale.ROOT));
   }

   @NotNull
   public final List<String> getManualPlayerNames() {
      Iterable iterable = this.manualPlayers.values();
      ArrayList names = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));

      for (Object entry : iterable) {
         PlayerData playerData = (PlayerData)entry;
         names.add(playerData.getName());
      }

      return names;
   }

   public final int clearManualPlayers() {
      int removedCount = this.manualPlayers.size();
      this.manualPlayers.clear();
      return removedCount;
   }

   public final boolean isLobbyNpcUuid(@Nullable UUID uuid) {
      return uuid != null && GameModeInfo.isInLobby$default(Seraph.INSTANCE.getGameModeInfo(), null, 1, null) && (uuid.version() == 2 || uuid.version() == 3);
   }

   public final void addPlayer(@NotNull String name, @Nullable InGamePlayerData inGamePlayerData) {
      if (!KotlinDefaults.contains(name, '§', false, 2, null)) {
         UUID uuid;
         label73: {
            if (inGamePlayerData != null) {
               NetworkPlayerInfo info = inGamePlayerData.getInfo();
               if (info != null) {
                  GameProfile gameProfile = info.getGameProfile();
                  if (gameProfile != null) {
                     uuid = gameProfile.getId();
                     break label73;
                  }
               }
            }

            uuid = null;
         }

         if (!this.isLobbyNpcUuid(uuid)) {
            String playerKey = name.toLowerCase(Locale.ROOT);
            PlayerData playerData = this.trackedPlayers.get(playerKey);
            if (playerData == null) {
               PlayerData newPlayer = new PlayerData(name, null, null, null, null, null, null, null, null, null, inGamePlayerData, false, 3070, null);
               if (inGamePlayerData != null) {
                  NetworkPlayerInfo networkPlayerInfo = inGamePlayerData.getInfo();
                  if (networkPlayerInfo != null) {
                     GameProfile gameProfile = networkPlayerInfo.getGameProfile();
                     if (gameProfile != null) {
                        UUID gameProfileId = gameProfile.getId();
                        if (gameProfileId != null) {
                           UUID uUID = gameProfileId;
                           this.namesByUuid.put(uUID, playerKey);
                        }
                     }
                  }
               }

               if (this.trackedPlayers.putIfAbsent(playerKey, newPlayer) == null) {
                  long generation = this.sessionGeneration.get();
                  long newFetchId = this.fetchCounter.incrementAndGet();
                  this.latestFetchIds.put(playerKey, newFetchId);
                  ChatUtil.supplyAsync(Seraph.INSTANCE, () -> {
                     fetchPlayer$default(this, playerKey, name, inGamePlayerData, generation, newFetchId, 0, 32, null);
                     return Unit.INSTANCE;
                  });
               }
            } else if (playerData.getInGamePlayerData() == null && inGamePlayerData != null) {
               UUID profileId = inGamePlayerData.getInfo().getGameProfile().getId();
               if (profileId != null) {
                  UUID uUID = profileId;
                  this.namesByUuid.put(uUID, playerKey);
               }

               long lateGeneration = this.sessionGeneration.get();
               long lateFetchId = this.fetchCounter.incrementAndGet();
               this.latestFetchIds.put(playerKey, lateFetchId);
               ChatUtil.supplyAsync(Seraph.INSTANCE, () -> {
                  fetchPlayer$default(this, playerKey, name, inGamePlayerData, lateGeneration, lateFetchId, 0, 32, null);
                  return Unit.INSTANCE;
               });
            } else {
               if (playerData.getInGamePlayerData() != null
                  && inGamePlayerData != null
                  && !Intrinsics.areEqual(playerData.getInGamePlayerData(), inGamePlayerData)
                  && (
                     playerData.getInGamePlayerData().getMode() != null
                           && inGamePlayerData.getMode() != null
                           && !Intrinsics.areEqual(playerData.getInGamePlayerData().getMode(), inGamePlayerData.getMode())
                        || !PlayerDataExtensions.isInTabList(playerData)
                  )) {
                  long refetchGeneration = this.sessionGeneration.get();
                  long refetchId = this.fetchCounter.incrementAndGet();
                  this.latestFetchIds.put(playerKey, refetchId);
                  ChatUtil.supplyAsync(Seraph.INSTANCE, () -> {
                     fetchPlayer$default(this, playerKey, name, inGamePlayerData, refetchGeneration, refetchId, 0, 32, null);
                     return Unit.INSTANCE;
                  });
               }
            }
         }
      }
   }

   private final void fetchPlayer(String playerKey, String name, InGamePlayerData inGamePlayerData, long sessionGeneration, long fetchId, int attempt) {
      ResolvedIdentity resolvedIdentity = this.resolveIdentity(name, inGamePlayerData != null ? inGamePlayerData.getInfo() : null);
      PlayerData playerData = PlayerDataLoader.load$default(
         this.playerDataLoader, resolvedIdentity.getName(), resolvedIdentity.getId(), inGamePlayerData, resolvedIdentity.getNicknamedPlayer(), false, ready -> {
            this.scheduleRetry(playerKey, name, inGamePlayerData, sessionGeneration, fetchId, (PlayerData)ready, attempt);
            return Unit.INSTANCE;
         }, 16, null
      );
      if (this.sessionGeneration.get() == sessionGeneration) {
         Long latestFetchId = this.latestFetchIds.get(playerKey);
         if (latestFetchId != null && latestFetchId == fetchId) {
            this.trackedPlayers.put(playerKey, playerData);
         }
      }
   }

   static void fetchPlayer$default(OverlayManager overlayManager, String playerKey, String name, InGamePlayerData inGamePlayerData, long sessionGeneration, long fetchId, int attempt, int mask, Object unused) {
      if ((mask & 32) != 0) {
         attempt = 0;
      }

      overlayManager.fetchPlayer(playerKey, name, inGamePlayerData, sessionGeneration, fetchId, attempt);
   }

   private final void scheduleRetry(String playerKey, String playerName, InGamePlayerData inGamePlayerData, long sessionGeneration, long fetchId, PlayerData playerData, int attempt) {
      if (attempt < Seraph.INSTANCE.getSettingsView().getAutoRefreshAttempts()) {
         if (playerData.getHypixelData() instanceof Error) {
            if (playerData.getUuid() instanceof Done) {
               Timer timerx = this.timer;
               long retryDelay = 3000L * (attempt + 1);
               TimerTask timerTask = new AutoRefreshTask(this, sessionGeneration, playerKey, playerData, playerName, inGamePlayerData, attempt);
               timerx.schedule(timerTask, retryDelay);
            }
         }
      }
   }

   @Nullable
   public final PlayerData removePlayer(@NotNull String name) {
      return this.trackedPlayers.remove(name.toLowerCase(Locale.ROOT));
   }

   public final boolean hasPlayer(@NotNull String name) {
      return this.trackedPlayers.containsKey(name.toLowerCase(Locale.ROOT));
   }

   public final void clearPlayers() {
      this.trackedPlayers.clear();
   }

   public final void addNickname(@NotNull String nickname, @NotNull UUID playerId, @NotNull String playerName, boolean permanent) {
      Logger logger = null;
      this.nicknames.put(nickname.toLowerCase(Locale.ROOT), new NicknamedPlayer(playerId, playerName, nickname, permanent));
      if (permanent) {
         JsonFileStore jsonFileStore = JsonFileStore.INSTANCE;
         String fileName = "nicknames";
         Map allNicknames = MapsKt.toMap(this.nicknames);
         Map permanentNicknames = new LinkedHashMap();

         for (Entry entry : (Iterable<Entry>)allNicknames.entrySet()) {
            if (((NicknamedPlayer)entry.getValue()).isPermanent()) {
               permanentNicknames.put(entry.getKey(), entry.getValue());
            }
         }

         allNicknames = permanentNicknames;
         Path path = jsonFileStore.getPath().resolve(fileName + ".json");

         try {
            short unusedShort = 26525;
            OpenOption[] openOptions = new OpenOption[0];
            OutputStream outputStream = Files.newOutputStream(path, Arrays.copyOf(openOptions, openOptions.length));
            Charset charset = Charsets.UTF_8;
            Writer writer = new OutputStreamWriter(outputStream, charset);
            short bufferSize = 8192;
            BufferedWriter bufferedWriter = writer instanceof BufferedWriter ? (BufferedWriter)writer : new BufferedWriter(writer, bufferSize);
            Throwable closeCause = null;

            try {
               BufferedWriter openWriter = bufferedWriter;
               Json json = JsonFileStore.INSTANCE.getJson();
               json.getSerializersModule();
               openWriter.write(
                  json.encodeToString(
                     (SerializationStrategy)(
                        new LinkedHashMapSerializer<>(
                           BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE),
                           BuiltinSerializersKt.getNullable(NicknamedPlayer.Companion.serializer())
                        )
                     ),
                     allNicknames
                  )
               );
            } catch (Throwable throwable) {
               closeCause = throwable;
               throw throwable;
            } finally {
               CloseableKt.closeFinally(bufferedWriter, closeCause);
            }

            KotlinInterop.constructResult(Unit.INSTANCE);
         } catch (Exception exception) {
            logger = SeraphInitializer.getLogger();
            Object[] saveErrorArgs = new Object[]{path, exception};
            logger.error("Failed to save file {}", saveErrorArgs);
            KotlinInterop.constructResult(ResultKt.createFailure(exception));
         }
      }
   }

   public final boolean hasNickname(@NotNull String name) {
      return this.nicknames.containsKey(name.toLowerCase(Locale.ROOT));
   }

   public final void removeNickname(@NotNull String name) {
      this.nicknames.remove(name.toLowerCase(Locale.ROOT));
   }

   @Nullable
   public final NicknamedPlayer getNickname(@NotNull String name) {
      return this.nicknames.get(name.toLowerCase(Locale.ROOT));
   }

   public final void clearNicknames() {
      this.nicknames.clear();
   }

   public final boolean flagAutoblock(@NotNull String name) {
      PlayerData trackedPlayer = this.trackedPlayers.get(name.toLowerCase(Locale.ROOT));
      if (trackedPlayer != null) {
         PlayerData playerData = trackedPlayer;
         playerData.setAutoblockFlagged(true);
         trackedPlayer = playerData;
      } else {
         trackedPlayer = null;
      }

      return trackedPlayer != null;
   }

   public final void startSession(@NotNull Function0<? extends OverlaySession> newSession) {
      this.sessionGeneration.incrementAndGet();
      if (this.session != null) {
         this.trackedPlayers.clear();
         this.namesByUuid.clear();
         this.manualPlayers.clear();
         this.latestFetchIds.clear();
         Seraph.INSTANCE.getEventBus().unregister(this.getSession());
      }

      this.setSession((OverlaySession)newSession.invoke());
      SkinTextureDecoder.INSTANCE.clearCache();
      this.cacheTabListNames();
      Seraph.INSTANCE.getEventBus().register(this.getSession());
   }

   public static void startSession$default(OverlayManager overlayManager, Function0 callback, int mask, Object unused) {
      if ((mask & 1) != 0) {
         callback = LobbySessionConstructorRef.INSTANCE;
      }

      overlayManager.startSession(callback);
   }

   private final void cacheTabListNames() {
      for (NetworkPlayerInfo networkPlayerInfo : ChatUtil.getPlayerInfos(ChatUtil.getMinecraft())) {
         GameProfile profile = networkPlayerInfo.getGameProfile();
         if (profile != null) {
            GameProfile gameProfile = profile;
            UUID gameProfileId = gameProfile.getId();
            if (gameProfileId != null) {
               UUID uUID = gameProfileId;
               String gameProfileName = gameProfile.getName();
               if (gameProfileName != null) {
                  String profileName = gameProfileName;
                  this.namesByUuid.put(uUID, profileName.toLowerCase(Locale.ROOT));
               }
            }
         }
      }
   }

   @Subscribe
   public final void onLocationUpdate(@NotNull HypixelLocationUpdateEvent event) {
      if (Seraph.INSTANCE.getGameModeInfo().getLobbyName() != null && !Seraph.INSTANCE.getSettingsView().isOverlayInLobbies()) {
         this.startSession(
            () -> {
               ServerType serverType = Seraph.INSTANCE.getGameModeInfo().getServerType();
               OverlayGameMode overlayGameMode = serverType == GameType.BEDWARS
                  ? OverlayGameMode.Bedwars
                  : (serverType == GameType.SKYWARS ? OverlayGameMode.Skywars : (serverType == GameType.DUELS ? OverlayGameMode.Duels : null));
               return new LobbySession(overlayGameMode);
            }
         );
      } else {
         this.startSession(
            () -> {
               ServerType serverType = Seraph.INSTANCE.getGameModeInfo().getServerType();
               return (OverlaySession)(serverType == GameType.BEDWARS
                  ? new BedwarsSession(Seraph.INSTANCE.getGameModeInfo().getMode())
                  : (
                     serverType == GameType.DUELS
                        ? new DuelsSession(Seraph.INSTANCE.getGameModeInfo().getMode())
                        : (serverType == GameType.SKYWARS ? new SkywarsSession() : (serverType == GameType.REPLAY ? new DuelsStatsOverlay() : new LobbySession(null, 1, null)))
                  ));
            }
         );
      }
   }

   @Subscribe
   public final void onServerDisconnect(@NotNull ServerDisconnectEvent event) {
      startSession$default(this, null, 1, null);
   }

   @Subscribe
   public final void onWorldUnload(@NotNull WorldUnloadEvent event) {
      this.queriedUuids.clear();
   }

   @Subscribe
   public final void onModifyNametag(@NotNull ModifyNametagEvent event) {
      if (this.isStatsOverlayVisible()) {
         if (event.getPlayer().getGameProfile().getId().version() == 3 || event.getPlayer().getGameProfile().getId().version() == 2) {
            return;
         }

         PlayerData trackedPlayer = this.trackedPlayers.get(event.getPlayer().getGameProfile().getName().toLowerCase(Locale.ROOT));
         if (trackedPlayer == null) {
            return;
         }

         PlayerData playerData = trackedPlayer;
         event.setSuffix(event.getSuffix() + PlayerDataExtensions.getNametagIcons(playerData));
      }
   }

   @Subscribe
   public final void onScoreNametagColorOverride(@NotNull ScoreNametagColorOverrideEvent event) {
      if (this.isStatsOverlayVisible()) {
         event.setColor(SettingsExtensions.colorFor(this.getOverlayGameMode().getOverlayModeSettings().getColors().getHealthColors(), event.getScore()));
      }
   }

   @Subscribe
   public final void onClientTick(@NotNull ClientTickEvent event) {
      if (this.getOverlayGameMode().getOverlayModeSettings().isEnabled()) {
         OverlayPlayerCollector overlayPlayerCollector = new OverlayPlayerCollector(this);
         this.getSession().collectPlayers(overlayPlayerCollector);
         LocalHttpServer httpServer = LocalHttpServer.INSTANCE;
         Minecraft minecraft = ChatUtil.getMinecraft();
         List playerEntries;
         if (minecraft != null && minecraft.theWorld != null && minecraft.theWorld.playerEntities != null) {
            Iterable playerEntities = minecraft.theWorld.playerEntities;
            LocalHttpServer localHttpServer = httpServer;
            ArrayList realPlayers = new ArrayList();

            for (Object entity : playerEntities) {
               EntityPlayer entityPlayer = (EntityPlayer)entity;
               if (entityPlayer.getUniqueID().version() == 4) {
                  realPlayers.add(entity);
               }
            }

            ArrayList iterable = realPlayers;
            ArrayList entries = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));

            for (Object realPlayer : iterable) {
               EntityPlayer entityPlayer = (EntityPlayer)realPlayer;
               Uuid kotlinUuid = Uuid.Companion
                  .fromLongs(entityPlayer.getUniqueID().getMostSignificantBits(), entityPlayer.getUniqueID().getLeastSignificantBits());
               String entityPlayerName = entityPlayer.getName();
               IChatComponent iChatComponent = entityPlayer.getDisplayName();
               String unformattedText = iChatComponent != null ? iChatComponent.getUnformattedText() : null;
               String name = entityPlayerName;
               Uuid uuid = kotlinUuid;
               entries.add(new WebserverPlayerEntry(uuid, name, unformattedText));
            }

            playerEntries = entries;
            httpServer = localHttpServer;
         } else {
            playerEntries = CollectionsKt.emptyList();
         }

         List players = playerEntries;
         httpServer.setWebserverPlayerResponse(new WebserverPlayerResponse(players));

         for (Object listEntry : ChatUtil.getPlayerInfos(ChatUtil.getMinecraft())) {
            NetworkPlayerInfo networkPlayerInfo = (NetworkPlayerInfo)listEntry;
            UUID uUID = networkPlayerInfo.getGameProfile().getId();
            if (this.queriedUuids.add(uUID) && uUID.version() == 4) {
               Seraph.INSTANCE.getSeraphWebSocketClient().requestPlayer(uUID, true);
            }
         }
      }
   }

   public final boolean isOverlayHidden() {
      return this.overlayHidden;
   }

   public final void setOverlayHidden(boolean overlayHidden) {
      this.overlayHidden = overlayHidden;
   }

   public final boolean isStatsOverlayVisible() {
      return !this.overlayHidden
         && this.getOverlayGameMode().getOverlayModeSettings().isEnabled()
         && (!this.trackedPlayers.isEmpty() || this.getSession().isActive());
   }

   public final boolean shouldRenderOverlay() {
      return this.isStatsOverlayVisible() || !this.overlayHidden && !this.manualPlayers.isEmpty();
   }

   @Subscribe
   public final void onRenderTabList(@NotNull RenderTabListEvent event) {
      if (this.shouldRenderOverlay()) {
         event.setCancelled(true);
         ModeOverlay modeOverlay = this.getSession().decorateOverlay(this.getOverlayGameMode().getModeOverlay());
         this.overlayRenderer
            .render(
               event.getWidth(),
               this.getDisplayedPlayers(),
               this.getOverlayGameMode().getOverlayModeSettings().isCompactMode(),
               modeOverlay,
               this.getOverlayGameMode()
            );
      }
   }

   @Subscribe
   public final void onPluginMessage(@NotNull PluginMessageEvent event) {
      String playerKey = this.namesByUuid.get(event.getId());
      PlayerData matchedPlayer;
      if (playerKey != null) {
         String key = playerKey;
         matchedPlayer = this.trackedPlayers.get(key);
      } else {
         matchedPlayer = null;
      }

      PlayerData playerData = matchedPlayer;
      if (playerData != null) {
         playerData.applySeraphData(event.getPayload(), event.isPartial());
      }

      for (PlayerData manualPlayer : CollectionsKt.toList(this.manualPlayers.values())) {
         if (Intrinsics.areEqual(manualPlayer.getResolvedUuid(), event.getId())) {
            manualPlayer.applySeraphData(event.getPayload(), event.isPartial());
         }
      }

      if (playerData == null) {
         for (PlayerData otherPlayer : this.trackedPlayers.values()) {
            if (Intrinsics.areEqual(otherPlayer.getResolvedUuid(), event.getId())) {
               otherPlayer.applySeraphData(event.getPayload(), event.isPartial());
            }
         }
      }
   }

   @Subscribe
   public final void onPlayerListEntry(@NotNull PlayerListEntryEvent event) {
      boolean inOverlayLobby = GameModeInfo.isInLobby$default(Seraph.INSTANCE.getGameModeInfo(), null, 1, null) && Seraph.INSTANCE.getSettingsView().isOverlayInLobbies();
      if ((Seraph.INSTANCE.getGameModeInfo().isInGame() || inOverlayLobby) && Seraph.INSTANCE.getGameModeInfo().isOnPvpServer()) {
         switch (PlayerListActionSwitchMap.actionOrdinals[event.getAction().ordinal()]) {
            case 1:
               String addedName = event.getName();
               if (addedName == null) {
                  return;
               }

               String name = addedName;
               if (this.isLobbyNpcUuid(event.getId())) {
                  return;
               }

               this.addPlayer(name, null);
               this.namesByUuid.put(event.getId(), name.toLowerCase(Locale.ROOT));
               break;
            case 2:
               String removedKey = this.namesByUuid.remove(event.getId());
               if (removedKey == null) {
                  removedKey = event.getName();
                  removedKey = removedKey != null ? removedKey.toLowerCase(Locale.ROOT) : null;
                  if (removedKey == null) {
                     label49: {
                        NetHandlerPlayClient netHandlerPlayClient = ChatUtil.getMinecraft().getNetHandler();
                        if (netHandlerPlayClient != null) {
                           NetworkPlayerInfo networkPlayerInfo = netHandlerPlayClient.getPlayerInfo(event.getId());
                           if (networkPlayerInfo != null) {
                              GameProfile gameProfile = networkPlayerInfo.getGameProfile();
                              if (gameProfile != null) {
                                 removedKey = gameProfile.getName();
                                 if (removedKey != null) {
                                    removedKey = removedKey.toLowerCase(Locale.ROOT);
                                    break label49;
                                 }
                              }
                           }
                        }

                        removedKey = null;
                     }

                     if (removedKey == null) {
                        return;
                     }
                  }
               }

               String nameToRemove = removedKey;
               this.removePlayer(nameToRemove);
         }
      }
   }

   private final List<PlayerData> getDisplayedPlayers() {
      if (!this.getOverlayGameMode().getOverlayModeSettings().isEnabled()) {
         return CollectionsKt.toList(this.manualPlayers.values());
      } else {
         ConcurrentHashMap playersLock = this.trackedPlayers;
         ArrayList snapshot;
         synchronized (playersLock) {
            Iterable iterable = this.trackedPlayers.values();
            ArrayList shownPlayers = new ArrayList(this.trackedPlayers.size());
            OverlaySession session = this.getSession();

            for (Object candidate : iterable) {
               PlayerData playerData = (PlayerData)candidate;
               if (session.shouldDisplay(playerData)) {
                  shownPlayers.add(candidate);
               }
            }

            ArrayList filtered = shownPlayers;
            snapshot = filtered;
         }

         ArrayList sortedPlayers = snapshot;
         Comparator modeComparator = this.getOverlayGameMode().getComparator();
         if (modeComparator != null) {
            Comparator comparator = modeComparator;
            CollectionsKt.sortWith(sortedPlayers, comparator);
         }

         return CollectionsKt.plus(sortedPlayers, this.manualPlayers.values());
      }
   }

   private final ResolvedIdentity resolveIdentity(String name, NetworkPlayerInfo networkPlayerInfo) {
      if (networkPlayerInfo == null) {
         return new ResolvedIdentity(name, LookupPlayerId.INSTANCE, null);
      } else {
         UUID uUID = ChatUtil.getSessionUuid();
         if (uUID != null && Intrinsics.areEqual(networkPlayerInfo.getGameProfile().getId(), uUID)) {
            return new ResolvedIdentity(ChatUtil.getMinecraft().getSession().getUsername(), new Trusted(uUID), null);
         } else if (networkPlayerInfo.getGameProfile().getId().version() == 4) {
            return new ResolvedIdentity(name, new Trusted(networkPlayerInfo.getGameProfile().getId()), null);
         } else {
            if (this.hasNickname(networkPlayerInfo.getGameProfile().getName())) {
               NicknamedPlayer nicknamedPlayer = this.getNickname(networkPlayerInfo.getGameProfile().getName());
               if (nicknamedPlayer != null) {
                  NicknamedPlayer nickEntry = this.getNickname(networkPlayerInfo.getGameProfile().getName());
                  Pair nickMapping;
                  if (nickEntry != null) {
                     NicknamedPlayer nick = nickEntry;
                     nickMapping = TuplesKt.to(nick.getPlayerName(), new Trusted(nick.getPlayerId()));
                  } else {
                     nickMapping = null;
                  }

                  Pair mapping = nickMapping;
                  if (mapping != null) {
                     return new ResolvedIdentity(name, new NickResolved(nicknamedPlayer.getPlayerId()), nicknamedPlayer);
                  }
               }
            }

            if (networkPlayerInfo.getGameProfile().getId().version() != 1 && networkPlayerInfo.getGameProfile().getId().version() != 2) {
               return new ResolvedIdentity(name, LookupPlayerId.INSTANCE, null);
            } else if (Seraph.INSTANCE.getGameModeInfo().isPlaying(GameType.WALLS3)) {
               return new ResolvedIdentity(name, LookupPlayerId.INSTANCE, null);
            } else {
               Pair skinResult = SkinTextureDecoder.INSTANCE.resolveNick(networkPlayerInfo.getGameProfile());
               boolean isSkinNicked = (Boolean)skinResult.component1();
               String nameOrId = (String)skinResult.component2();
               if (nameOrId != null && this.getOverlayGameMode() == OverlayGameMode.Skywars) {
                  Pair nameLookup = ApiClient.INSTANCE.resolveProfile(name);
                  return nameLookup != null
                     ? new ResolvedIdentity(name, new Trusted((UUID)nameLookup.getSecond()), null)
                     : new ResolvedIdentity(name, NickedPlayerId.INSTANCE, null);
               } else if (nameOrId != null) {
                  Pair skinLookup = ApiClient.INSTANCE.resolveProfile(nameOrId);
                  return skinLookup != null
                     ? new ResolvedIdentity(
                        name,
                        new NickResolved((UUID)skinLookup.getSecond()),
                        new NicknamedPlayer((UUID)skinLookup.getSecond(), (String)skinLookup.getFirst(), name, false, 8, null)
                     )
                     : new ResolvedIdentity(name, NickedPlayerId.INSTANCE, null);
               } else {
                  return isSkinNicked ? new ResolvedIdentity(name, NickedPlayerId.INSTANCE, null) : new ResolvedIdentity(name, LookupPlayerId.INSTANCE, null);
               }
            }
         }
      }
   }

   public static final AtomicLong accessSessionGeneration(OverlayManager overlayManager) {
      return overlayManager.sessionGeneration;
   }

   public static final AtomicLong accessFetchCounter(OverlayManager overlayManager) {
      return overlayManager.fetchCounter;
   }

   public static final void accessFetchPlayer(OverlayManager overlayManager, String playerKey, String name, InGamePlayerData inGamePlayerData, long sessionGeneration, long fetchId, int attempt) {
      overlayManager.fetchPlayer(playerKey, name, inGamePlayerData, sessionGeneration, fetchId, attempt);
   }

   public static final ConcurrentHashMap accessLatestFetchIds(OverlayManager overlayManager) {
      return overlayManager.latestFetchIds;
   }
}
