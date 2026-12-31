package si.seraph.mod.network;

import java.net.URI;
import java.nio.ByteBuffer;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import org.apache.logging.log4j.Logger;
import org.java_websocket.client.WebSocketClient;
import org.java_websocket.handshake.ServerHandshake;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.api.GuildResponseEnvelope;
import si.seraph.mod.api.SeraphBlacklistData;
import si.seraph.mod.api.SeraphPingData;
import si.seraph.mod.event.PluginMessageEvent;
import si.seraph.mod.overlay.OverlayColumn;
import si.seraph.mod.overlay.hud.OverlayGameMode;
import si.seraph.mod.settings.OverlayModeSettings;
import si.seraph.mod.settings.SettingsExtensions;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.KotlinInterop;
import si.seraph.mod.util.PaginationUtil;

public final class SeraphWebSocketClient extends WebSocketClient {
   private final ScheduledExecutorService scheduledExecutorService = Executors.newScheduledThreadPool(2, runnable -> {
      Thread thread = new Thread(runnable, "seraph-websocket");
      thread.setDaemon(true);
      return thread;
   });
   @NotNull
   private final LinkedBlockingQueue<OutgoingMessage> sendQueue = new LinkedBlockingQueue<>(200);
   @NotNull
   private final PlayerBatchSender playerBatchSender = new PlayerBatchSender(this.scheduledExecutorService, it -> {
      this.sendMessage(it);
      return Unit.INSTANCE;
   });
   @NotNull
   private final ConcurrentHashMap<UUID, Integer> refusalCounts = new ConcurrentHashMap<>();
   @NotNull
   private final AtomicInteger reconnectAttempts = new AtomicInteger();
   @NotNull
   private final AtomicBoolean reconnectScheduled = new AtomicBoolean();
   @NotNull
   private final AtomicBoolean retiredVersionReported = new AtomicBoolean();
   @Nullable
   private volatile ScheduledFuture<?> scheduledFuture;
   private volatile long lastKeepAliveAt;
   private volatile int protocolVersion = 1;
   private final Set<String> announcedVersions = Collections.newSetFromMap(new ConcurrentHashMap<>());
   @NotNull
   private final ConcurrentHashMap<Class<? extends IncomingMessage>, ConcurrentHashMap<UUID, IncomingMessage>> replyCache = new ConcurrentHashMap<>();
   @NotNull
   private final ConcurrentHashMap<Class<? extends IncomingMessage>, ConcurrentHashMap<UUID, CompletableFuture<?>>> pendingReplies = new ConcurrentHashMap<>();

   public SeraphWebSocketClient(@NotNull URI endpoint) {
      super(endpoint, WebSocketManager.newDraft());
      this.setConnectionLostTimeout(20);
      this.connect();
   }

   public SeraphWebSocketClient(@NotNull String token) {
      this(WebSocketManager.createUri(token));
   }

   @NotNull
   public final ConcurrentHashMap<Class<? extends IncomingMessage>, ConcurrentHashMap<UUID, IncomingMessage>> getReplyCache() {
      return this.replyCache;
   }

   @NotNull
   public final ConcurrentHashMap<Class<? extends IncomingMessage>, ConcurrentHashMap<UUID, CompletableFuture<?>>> getPendingReplies() {
      return this.pendingReplies;
   }

   public final <T extends IncomingMessage> CompletableFuture<T> fetch(UUID id) {
      Intrinsics.reifiedOperationMarker(4, "T");
      return this.fetch(id, (Class<T>)IncomingMessage.class);
   }

   @NotNull
   public final <T extends IncomingMessage> CompletableFuture<T> fetch(@NotNull UUID id, @NotNull Class<T> clazz) {
      ConcurrentMap cacheByType = this.replyCache;
      SeraphData seraphData;
      Object cached = cacheByType.get(clazz);
      Object typeCache;
      if (cached != null) {
         typeCache = cached;
      } else {
         ConcurrentHashMap createdCache = new ConcurrentHashMap();
         cached = cacheByType.putIfAbsent(clazz, createdCache);
         if (cached != null) {
            typeCache = cached;
         } else {
            typeCache = createdCache;
         }
      }

      ConcurrentHashMap cachedReplies = (ConcurrentHashMap)typeCache;
      ConcurrentMap pendingByType = this.pendingReplies;
      cached = pendingByType.get(clazz);
      Object typePending;
      if (cached != null) {
         typePending = cached;
      } else {
         ConcurrentHashMap createdPending = new ConcurrentHashMap();
         cached = pendingByType.putIfAbsent(clazz, createdPending);
         if (cached != null) {
            typePending = cached;
         } else {
            typePending = createdPending;
         }
      }

      ConcurrentHashMap pendingFutures = (ConcurrentHashMap)typePending;
      List options = this.getRequestedOptions();
      Object cachedEntry = cachedReplies.get(id);
      IncomingMessage incomingMessage = cachedEntry instanceof IncomingMessage ? (IncomingMessage)cachedEntry : null;

      if (incomingMessage != null) {
         if (!(incomingMessage instanceof PlayerUpdate)) {
            return CompletableFuture.completedFuture((T)incomingMessage);
         }

         boolean missingGuild;
         label81: {
            if (options.contains("GUILD")) {
               seraphData = ((PlayerUpdate)incomingMessage).getPayload();
               GuildResponseEnvelope guildResponseEnvelope = seraphData == null ? null : seraphData.getGuild();

               if (guildResponseEnvelope == null) {
                  missingGuild = true;
                  break label81;
               }
            }

            missingGuild = false;
         }

         boolean missingPlayer;
         label75: {
            if (options.contains("PLAYER")) {
               seraphData = ((PlayerUpdate)incomingMessage).getPayload();
               SeraphHypixelData seraphHypixelData = seraphData == null ? null : seraphData.getPlayer();

               if (seraphHypixelData == null) {
                  missingPlayer = true;
                  break label75;
               }
            }

            missingPlayer = false;
         }

         if (!missingGuild && !missingPlayer) {
            return CompletableFuture.completedFuture((T)incomingMessage);
         }

         IncomingMessage removedReply = (IncomingMessage)cachedReplies.remove(id);
      }

      cachedEntry = new CompletableFuture();
      boolean isNewRequest = false;
      Object existingEntry = pendingFutures.putIfAbsent(id, cachedEntry);
      CompletableFuture completableFuture = existingEntry instanceof CompletableFuture ? (CompletableFuture)existingEntry : null;

      CompletableFuture replyFuture;
      if (completableFuture != null) {
         replyFuture = completableFuture;
      } else {
         SeraphWebSocketClient seraphWebSocketClient = this;
         isNewRequest = true;
         CompletableFuture pending = (CompletableFuture)cachedEntry;
         seraphWebSocketClient.scheduledExecutorService.schedule(() -> {
            if (pendingFutures.remove(id, pending)) {
               pending.completeExceptionally(new TimeoutException("WebSocket reply timed out for " + id));
            }
         }, 15000L, TimeUnit.MILLISECONDS);
         replyFuture = (CompletableFuture)cachedEntry;
      }

      if (isNewRequest && Intrinsics.areEqual(clazz, PlayerUpdate.class)) {
         PlayerBatchSender.enqueue$default(this.playerBatchSender, id, false, options, 2, null);
      }

      return replyFuture;
   }

   public final <T extends IncomingMessage> T getCached(UUID id) {
      ConcurrentHashMap cacheForType = this.getReplyCache();
      Intrinsics.reifiedOperationMarker(4, "T");
      cacheForType = (ConcurrentHashMap)cacheForType.get(IncomingMessage.class);
      IncomingMessage incomingMessage = cacheForType == null
         ? null
         : (IncomingMessage)cacheForType.get(id);

      Intrinsics.reifiedOperationMarker(2, "T");
      return (T)incomingMessage;
   }

   public final <T extends IncomingMessage> T removeCached(UUID id) {
      ConcurrentHashMap cacheForType = this.getReplyCache();
      Intrinsics.reifiedOperationMarker(4, "T");
      cacheForType = (ConcurrentHashMap)cacheForType.get(IncomingMessage.class);
      IncomingMessage incomingMessage = cacheForType == null
         ? null
         : (IncomingMessage)cacheForType.remove(id);

      Intrinsics.reifiedOperationMarker(2, "T");
      return (T)incomingMessage;
   }

   public final void requestPlayer(@NotNull UUID id, boolean dontReply) {
      this.playerBatchSender.enqueue(id, dontReply, this.getRequestedOptions());
   }

   public static void requestPlayer$default(SeraphWebSocketClient seraphWebSocketClient, UUID uuid, boolean dontReply, int mask, Object unused) {
      if ((mask & 2) != 0) {
         dontReply = false;
      }

      seraphWebSocketClient.requestPlayer(uuid, dontReply);
   }

   @Nullable
   public final PlayerUpdate getCachedPlayerUpdate(@NotNull UUID id) {
      ConcurrentHashMap playerUpdates = this.getReplyCache().get(PlayerUpdate.class);
      IncomingMessage incomingMessage = playerUpdates == null
         ? null
         : (IncomingMessage)playerUpdates.get(id);

      IncomingMessage playerUpdate = incomingMessage instanceof PlayerUpdate ? incomingMessage : null;

      return (PlayerUpdate)((PlayerUpdate)playerUpdate);
   }

   @Nullable
   public final PlayerUpdate removeCachedPlayerUpdate(@NotNull UUID id) {
      ConcurrentHashMap playerUpdates = this.getReplyCache().get(PlayerUpdate.class);
      IncomingMessage incomingMessage = playerUpdates == null
         ? null
         : (IncomingMessage)playerUpdates.remove(id);

      IncomingMessage playerUpdate = incomingMessage instanceof PlayerUpdate ? incomingMessage : null;

      return (PlayerUpdate)((PlayerUpdate)playerUpdate);
   }

   @NotNull
   public final List<String> getRequestedOptions() {
      List columnLabels;
      label37: {
         OverlayGameMode overlayGameMode = Seraph.INSTANCE.getOverlayManager().getSession().getOverlayGameMode();
         if (overlayGameMode != null) {
            OverlayModeSettings overlayModeSettings = overlayGameMode.getOverlayModeSettings();
            if (overlayModeSettings != null) {
               List columns = overlayModeSettings.getColumns();
               if (columns != null) {
                  Iterable iterable = columns;
                  ArrayList labels = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));

                  for (Object element : iterable) {
                     OverlayColumn overlayColumn = (OverlayColumn)element;
                     labels.add(overlayColumn.getLabel().toUpperCase(Locale.ROOT));
                  }

                  columnLabels = labels;
                  break label37;
               }
            }
         }

         columnLabels = null;
      }

      List options = columnLabels != null ? columnLabels : CollectionsKt.emptyList();

      return SettingsExtensions.hasApiAccess(Seraph.INSTANCE.getSettingsView())
         ? CollectionsKt.minus(options, WebSocketManager.getDefaultOptions())
         : CollectionsKt.plus(options, WebSocketManager.getDefaultOptions());
   }

   @Override
   public void onOpen(@NotNull ServerHandshake handshake) {
      SeraphInitializer.getLogger().info("Websocket connected");
      this.reconnectAttempts.set(0);
      this.protocolVersion = 1;
      SeraphWebSocketClient seraphWebSocketClient = this;

      Object result;
      try {
         result = seraphWebSocketClient;
         result = KotlinInterop.constructResult(((SeraphWebSocketClient)result).sendMessage(new UpdateSubscribe(null, null, null, 0, 15, null)));
      } catch (Throwable throwable) {
         result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
      }

      Throwable subscribeFailure = KotlinInterop.exceptionOrNullResult(result);
      if (subscribeFailure != null) {
         SeraphInitializer.getLogger().warn("Failed to subscribe to update announcements", subscribeFailure);
      }

      this.startKeepAlive();
      this.flushSendQueue();
      this.replayPendingRequests();
   }

   private final void startKeepAlive() {
      this.stopKeepAlive();
      this.lastKeepAliveAt = 0L;
      this.scheduledFuture = this.scheduledExecutorService.scheduleWithFixedDelay(() -> {
         SeraphWebSocketClient seraphWebSocketClient = this;

         Object result;
         try {
            seraphWebSocketClient.sendKeepAlive();
            result = KotlinInterop.constructResult(Unit.INSTANCE);
         } catch (Throwable throwable) {
            result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
         }

         Throwable failure = KotlinInterop.exceptionOrNullResult(result);
         if (failure != null) {
            SeraphInitializer.getLogger().warn("Keepalive failed", failure);
         }
      }, 20000L, 20000L, TimeUnit.MILLISECONDS);
   }

   private final void stopKeepAlive() {
      if (this.scheduledFuture == null) {
         ScheduledFuture scheduledFuture = this.scheduledFuture;
      } else {
         this.scheduledFuture.cancel(false);
      }

      this.scheduledFuture = null;
   }

   private final void sendKeepAlive() {
      if (this.isOpen()) {
         long lastAck = this.lastKeepAliveAt;
         if (lastAck != 0L && System.currentTimeMillis() - lastAck > 70000L) {
            Logger logger = SeraphInitializer.getLogger();
            Object[] logArguments = new Object[]{70000L};
            logger.warn("No keepalive answer for over {}ms, reconnecting", logArguments);
            this.stopKeepAlive();
            SeraphWebSocketClient self = this;

            SeraphWebSocketClient seraphWebSocketClient;
            Object result;
            try {
               seraphWebSocketClient = self;
               seraphWebSocketClient.closeConnection(1000, "keepalive timed out");
               result = KotlinInterop.constructResult(Unit.INSTANCE);
            } catch (Throwable throwable) {
               result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
            }

            Throwable failure = KotlinInterop.exceptionOrNullResult(result);
            if (failure != null) {
               Throwable closeError = failure;
               SeraphInitializer.getLogger().warn("Could not close a stale websocket", closeError);
            }
         } else {
            this.sendMessage(new KeepAlive(0, 1, (DefaultConstructorMarker)null));
         }
      }
   }

   private final void handleServerError(ServerError serverError) {
      String error = serverError.getError();
      String reason = error != null ? error : "no reason given";

      error = serverError.getAction();
      String requestName = error != null ? error : "an unnamed request";

      if (StringsKt.contains(reason, "unknown action", true) && this.scheduledFuture != null && this.isKeepAliveRefusal(serverError)) {
         SeraphInitializer.getLogger().info("The stats server does not know the keepalive, so this connection will not send it");
         this.stopKeepAlive();
      } else {
         Logger logger = SeraphInitializer.getLogger();
         Object[] logArguments = new Object[]{requestName, reason};
         logger.warn("The stats server refused {}: {}", logArguments);
      }
   }

   private final boolean isKeepAliveRefusal(ServerError serverError) {
      if (!Intrinsics.areEqual(serverError.getAction(), "PING")) {
         CharSequence action = serverError.getAction();
         boolean isUnnamed = !(action != null && !StringsKt.isBlank(action));

         if (!isUnnamed || this.lastKeepAliveAt != 0L) {
            return false;
         }
      }

      return true;
   }

   private final boolean retryRefusedRequest(UUID uuid, String action) {
      ConcurrentHashMap counts = this.refusalCounts;
      Integer increment = 1;
      Function2<Integer, Integer, Integer> addCounts = (seen, one) -> seen + one;
      Integer refusalCount = (Integer)(counts.merge(uuid, increment, (previous, added) -> addCounts.invoke((Integer)previous, (Integer)added)));
      int attempts;
      if (refusalCount == null) {
         attempts = 1;
      } else {
         attempts = refusalCount;
      }

      if (attempts > 3) {
         this.refusalCounts.remove(uuid);
         Logger logger = SeraphInitializer.getLogger();
         Object[] giveUpArguments = new Object[]{action, uuid, attempts - 1};
         logger.warn("Giving up on {} for {}, the stats server refused it {} times", giveUpArguments);
         return false;
      } else {
         long retryDelay = 1500L * attempts;
         Logger logger = SeraphInitializer.getLogger();
         Object[] retryArguments = new Object[]{action, uuid, retryDelay};
         logger.info("The stats server refused {} for {}, asking again in {}ms", retryArguments);
         SeraphWebSocketClient seraphWebSocketClient = this;

         Object result;
         try {
            result = seraphWebSocketClient;
            ((SeraphWebSocketClient)result).scheduledExecutorService
               .schedule(() -> PlayerBatchSender.enqueue$default(seraphWebSocketClient.playerBatchSender, uuid, false, seraphWebSocketClient.getRequestedOptions(), 2, null), retryDelay, TimeUnit.MILLISECONDS);
            result = KotlinInterop.constructResult(true);
         } catch (Throwable throwable) {
            result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
         }

         Throwable failure = KotlinInterop.exceptionOrNullResult(result);
         Object scheduled;
         if (failure != null) {
            Throwable throwable = failure;
            this.refusalCounts.remove(uuid);
            Logger retryLogger = SeraphInitializer.getLogger();
            Object[] failureArguments = new Object[]{uuid, throwable};
            retryLogger.warn("Could not schedule a retry for {}", failureArguments);
            scheduled = false;
         } else {
            scheduled = result;
         }

         return (Boolean)scheduled;
      }
   }

   private final void handleKeepAliveAck(KeepAliveAck keepAliveAck) {
      this.lastKeepAliveAt = System.currentTimeMillis();
      this.upgradeProtocolVersion(keepAliveAck.getNewestVersion());
      int oldestVersion = keepAliveAck.getOldestVersion();
      if (oldestVersion > 0 && oldestVersion > 1) {
         if (this.retiredVersionReported.compareAndSet(false, true)) {
            if (oldestVersion > 3) {
               Logger logger = SeraphInitializer.getLogger();
               Object[] unsupportedArguments = new Object[]{1, 3};
               logger.error("The server no longer serves payload version {} and this build only reads up to {}; update Seraph", unsupportedArguments);
               ChatUtil.getMinecraft()
                  .addScheduledTask(() -> ChatUtil.sendMessage("§cThis build is too old for the stats server. Restart to update, or reinstall Seraph."));
            } else {
               Logger logger = SeraphInitializer.getLogger();
               Object[] retiredArguments = new Object[]{1, oldestVersion};
               logger.info("The server has retired payload version {} and is sending version {} instead", retiredArguments);
            }
         }
      }
   }

   private final void upgradeProtocolVersion(int serverVersion) {
      int usableVersion = RangesKt.coerceAtMost(serverVersion, 3);
      if (usableVersion > this.protocolVersion) {
         this.protocolVersion = usableVersion;
         Logger logger = SeraphInitializer.getLogger();
         Object[] logArguments = new Object[]{usableVersion};
         logger.info("The stats server speaks payload version {}, so this connection will use it", logArguments);
      }
   }

   private final void flushSendQueue() {
      while (this.isOpen()) {
         OutgoingMessage queued = this.sendQueue.poll();
         if (queued != null) {
            OutgoingMessage outgoingMessage = queued;
            if (this.sendMessage(outgoingMessage)) {
               continue;
            }

            return;
         }

         return;
      }
   }

   private final void replayPendingRequests() {
      Map pendingByType = this.pendingReplies;

      for (Entry typeEntry : (Iterable<Entry>)pendingByType.entrySet()) {
         Class messageClass = (Class)typeEntry.getKey();
         Map typePending = (ConcurrentHashMap)typeEntry.getValue();
         LinkedHashMap outstanding = new LinkedHashMap();

         for (Entry entry1 : (Iterable<Entry>)typePending.entrySet()) {
            CompletableFuture completableFuture = (CompletableFuture)entry1.getValue();
            if (!completableFuture.isDone()) {
               outstanding.put(entry1.getKey(), entry1.getValue());
            }
         }

         Set setx = outstanding.keySet();
         if (!setx.isEmpty()) {
            if (Intrinsics.areEqual(messageClass, PlayerUpdate.class)) {
               List options = this.getRequestedOptions();

               for (Object element : setx) {
                  UUID uUID = (UUID)element;
                  PlayerBatchSender.enqueue$default(this.playerBatchSender, uUID, false, options, 2, null);
               }
            } else if (Intrinsics.areEqual(messageClass, ReportUpdate.class)) {
               this.requestReports(setx);
            }

            Logger logger = SeraphInitializer.getLogger();
            Object[] logArguments = new Object[]{setx.size(), messageClass.getSimpleName()};
            logger.info("Replayed {} outstanding {} requests", logArguments);
         }
      }
   }

   private final void requestReports(Set<UUID> playerIds) {
      for (Object chunk : CollectionsKt.chunked(playerIds, 128)) {
         List ids = (List)chunk;
         if (ids.size() == 1) {
            boolean sentSingle = this.sendMessage(new ReportFetch((UUID)CollectionsKt.first(ids), null, 0, 6, null));
         } else {
            boolean sentBatch = this.sendMessage(new ReportsFetch(ids, null, 0, 6, null));
         }
      }
   }

   @Override
   public void onMessage(@NotNull ByteBuffer bytes) {
      this.onMessage(Charsets.UTF_8.decode(bytes).toString());
   }

   @Override
   public void onMessage(@NotNull String message) {
      Object result;
      try {
         Json json = WebSocketManager.getJson();
         json.getSerializersModule();
         result = KotlinInterop.constructResult(json.decodeFromString(IncomingMessage.Companion.serializer(), message));
      } catch (Throwable throwable) {
         result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
      }

      if (KotlinInterop.exceptionOrNullResult(result) != null) {
         Logger logger = SeraphInitializer.getLogger();
         Object[] ignoredArguments = new Object[]{message};
         logger.info("Ignoring a websocket packet this build does not understand: {}", ignoredArguments);
      } else {
         IncomingMessage incomingMessage = (IncomingMessage)result;

         try {
            if (incomingMessage instanceof PlayerUpdate) {
               if (WebSocketManager.isFailureReply(incomingMessage)) {
                  boolean willRetry = this.retryRefusedRequest(((PlayerUpdate)incomingMessage).getId(), "FETCH_PLAYER");
                  if (willRetry && ((PlayerUpdate)incomingMessage).getPayload() == null) {
                     return;
                  }
               } else {
                  this.refusalCounts.remove(((PlayerUpdate)incomingMessage).getId());
               }

               result = this.withCachedHypixelData((PlayerUpdate)incomingMessage);
               this.completeReply(((PlayerUpdate)result).getId(), (PlayerUpdate)result);
               SeraphData payload = ((PlayerUpdate)result).getPayload();
               if (payload != null) {
                  SeraphData seraphData = payload;
                  this.postPlayerData(((PlayerUpdate)result).getId(), seraphData, false);
               }
            } else if (incomingMessage instanceof PlayerPartialUpdate) {
               SeraphData mergedData = this.applyPartialUpdate((PlayerPartialUpdate)incomingMessage);
               if (mergedData != null) {
                  SeraphData seraphData = mergedData;
                  this.postPlayerData(((PlayerPartialUpdate)incomingMessage).getId(), seraphData, true);
               }
            } else if (incomingMessage instanceof ReportUpdate) {
               if (((ReportUpdate)incomingMessage).getError() != null) {
                  Logger logger = SeraphInitializer.getLogger();
                  Object[] reportArguments = new Object[]{((ReportUpdate)incomingMessage).getId(), ((ReportUpdate)incomingMessage).getError()};
                  logger.warn("The stats server could not report on {}: {}", reportArguments);
               }

               this.completeReply(((ReportUpdate)incomingMessage).getId(), incomingMessage);
            } else if (incomingMessage instanceof ReportsUpdate) {
               this.handleReportsUpdate((ReportsUpdate)incomingMessage);
            } else if (incomingMessage instanceof UpdateAvailable) {
               this.announceUpdate(((UpdateAvailable)incomingMessage).getUpdate());
            } else if (incomingMessage instanceof KeepAliveAck) {
               this.handleKeepAliveAck((KeepAliveAck)incomingMessage);
            } else {
               if (!(incomingMessage instanceof ServerError)) {
                  throw new NoWhenBranchMatchedException();
               }

               this.handleServerError((ServerError)incomingMessage);
            }
         } catch (Throwable throwable) {
            Logger logger = SeraphInitializer.getLogger();
            Object[] errorArguments = new Object[]{incomingMessage.getClass().getName(), throwable};
            logger.error("Error handling {} packet", errorArguments);
         }
      }
   }

   private final void handleReportsUpdate(ReportsUpdate reportsUpdate) {
      if (WebSocketManager.isFailureReply(reportsUpdate)) {
         Logger logger = SeraphInitializer.getLogger();
         Object[] lobbyArguments = new Object[]{reportsUpdate.getPayloads().size(), reportsUpdate.getError()};
         logger.warn("The stats server could not report on a lobby of {}: {}", lobbyArguments);
      } else {
         Map payloads = reportsUpdate.getPayloads();

         for (Entry entry : (Iterable<Entry>)payloads.entrySet()) {
            String idText = (String)entry.getKey();
            SeraphData seraphData = (SeraphData)entry.getValue();

            Object result;
            try {
               result = KotlinInterop.constructResult(UUID.fromString(idText));
            } catch (Throwable throwable) {
               result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
            }

            if (KotlinInterop.exceptionOrNullResult(result) != null) {
               Logger logger = SeraphInitializer.getLogger();
               Object[] idArguments = new Object[]{idText};
               logger.warn("Ignoring a batched report for an unreadable id {}", idArguments);
            } else {
               UUID uUID = (UUID)result;
               this.completeReply(uUID, new ReportUpdate(uUID, seraphData, null, false, reportsUpdate.getVersion(), 12, null));
            }
         }
      }
   }

   private final PlayerUpdate withCachedHypixelData(PlayerUpdate playerUpdate) {
      SeraphData payload = playerUpdate.getPayload();
      if (payload != null) {
         SeraphData seraphData = payload;
         if (seraphData.getPlayer() != null) {
            return playerUpdate;
         } else {
            PlayerUpdate cachedUpdate = this.getCachedPlayerUpdate(playerUpdate.getId());
            if (cachedUpdate != null) {
               payload = cachedUpdate.getPayload();
               if (payload != null) {
                  SeraphHypixelData player = payload.getPlayer();
                  if (player != null) {
                     SeraphHypixelData seraphHypixelData = player;
                     return PlayerUpdate.copyWithDefaults(
                        playerUpdate,
                        null,
                        SeraphData.copy$default(seraphData, null, null, seraphHypixelData, null, null, null, 59, null),
                        null,
                        false,
                        0,
                        29,
                        null
                     );
                  }
               }
            }

            return playerUpdate;
         }
      } else {
         return playerUpdate;
      }
   }

   private final SeraphData applyPartialUpdate(PlayerPartialUpdate playerPartialUpdate) {
      if (playerPartialUpdate.getPayload() == null) {
         return null;
      } else {
         Class<PlayerUpdate> messageClass = PlayerUpdate.class;
         ConcurrentMap cacheByType = this.replyCache;
         SeraphData seraphData;
         Object cached = cacheByType.get(messageClass);
         Object typeCache;
         if (cached != null) {
            typeCache = cached;
         } else {
            ConcurrentHashMap createdCache = new ConcurrentHashMap();
            cached = cacheByType.putIfAbsent(messageClass, createdCache);
            if (cached != null) {
               typeCache = cached;
            } else {
               typeCache = createdCache;
            }
         }

         ConcurrentHashMap playerUpdates = (ConcurrentHashMap)typeCache;
         PlayerUpdate playerUpdate = (PlayerUpdate)playerUpdates.get(playerPartialUpdate.getId());
         PlayerUpdate previousUpdate = playerUpdate instanceof PlayerUpdate ? playerUpdate : null;

         label54: {
            playerUpdate = this.mergePartialUpdate(previousUpdate, playerPartialUpdate);
            if (previousUpdate == null) {
               seraphData = playerUpdate.getPayload();
               SeraphHypixelData seraphHypixelData = seraphData == null ? null : seraphData.getPlayer();

               if (seraphHypixelData == null) {
                  break label54;
               }
            }

            playerUpdates.put(playerPartialUpdate.getId(), playerUpdate);
         }

         seraphData = playerUpdate.getPayload();
         SeraphHypixelData player = seraphData == null ? null : seraphData.getPlayer();

         if (player != null) {
            ConcurrentHashMap pendingUpdates = this.pendingReplies.get(messageClass);
            CompletableFuture completableFuture = pendingUpdates == null
               ? null
               : (CompletableFuture)pendingUpdates.remove(playerPartialUpdate.getId());

            CompletableFuture pendingFuture = completableFuture instanceof CompletableFuture ? completableFuture : null;

            if (pendingFuture != null) {
               pendingFuture.complete(playerUpdate);
            }
         }

         return playerUpdate.getPayload();
      }
   }

   private final PlayerUpdate mergePartialUpdate(PlayerUpdate playerUpdate, PlayerPartialUpdate playerPartialUpdate) {
      SeraphData payload = playerUpdate == null ? null : playerUpdate.getPayload();

      SeraphData partialData = playerPartialUpdate.getPayload();
      if (partialData == null) {
         UUID playerPartialUpdateId = playerPartialUpdate.getId();
         String error = playerPartialUpdate.getError();
         UUID uUID;
         SeraphData seraphData;
         String errorText;
         if (error != null) {
            errorText = error;
            seraphData = payload;
            uUID = playerPartialUpdateId;
         } else if (playerUpdate == null) {
            UUID playerId = playerPartialUpdateId;
            errorText = null;
            seraphData = payload;
            uUID = playerId;
         } else {
            errorText = playerUpdate.getError();
            seraphData = payload;
            uUID = playerPartialUpdateId;
         }

         Object defaultConstructorMarker = null;
         byte defaultsMask = 24;
         byte version = 0;
         boolean retryable = false;
         return new PlayerUpdate(uUID, seraphData, errorText, retryable, version, defaultsMask, (DefaultConstructorMarker)defaultConstructorMarker);
      } else {
         SeraphData newData = partialData;
         if (payload == null) {
            return new PlayerUpdate(playerPartialUpdate.getId(), newData, playerPartialUpdate.getError(), false, 0, 24, null);
         } else {
            UUID playerPartialUpdateId = playerPartialUpdate.getId();
            SeraphPingData newPing = newData.getPing();
            UUID uUID;
            SeraphPingData seraphPingData;
            if (newPing != null) {
               seraphPingData = newPing;
               uUID = playerPartialUpdateId;
            } else {
               seraphPingData = payload.getPing();
               uUID = playerPartialUpdateId;
            }

            UUID idAfterClient;
            SeraphPingData pingAfterClient;
            List mergedClient;
            label71: {
               List client = newData.getClient();
               UUID fallbackId;
               SeraphPingData fallbackPing;
               if (client == null) {
                  fallbackPing = seraphPingData;
                  fallbackId = uUID;
               } else {
                  List newClient = client;
                  boolean hasClient = !newClient.isEmpty();

                  UUID currentId;
                  SeraphPingData currentPing;
                  List nonEmptyClient;
                  if (!hasClient) {
                     nonEmptyClient = null;
                     currentPing = seraphPingData;
                     currentId = uUID;
                  } else {
                     nonEmptyClient = newClient;
                     currentPing = seraphPingData;
                     currentId = uUID;
                  }

                  if (nonEmptyClient != null) {
                     mergedClient = nonEmptyClient;
                     pingAfterClient = currentPing;
                     idAfterClient = currentId;
                     break label71;
                  }

                  fallbackPing = currentPing;
                  fallbackId = currentId;
               }

               mergedClient = payload.getClient();
               pingAfterClient = fallbackPing;
               idAfterClient = fallbackId;
            }

            SeraphHypixelData player = newData.getPlayer();
            UUID idAfterPlayer;
            SeraphPingData pingAfterPlayer;
            List clientAfterPlayer;
            SeraphHypixelData seraphHypixelData;
            if (player != null) {
               seraphHypixelData = player;
               clientAfterPlayer = mergedClient;
               pingAfterPlayer = pingAfterClient;
               idAfterPlayer = idAfterClient;
            } else {
               seraphHypixelData = payload.getPlayer();
               clientAfterPlayer = mergedClient;
               pingAfterPlayer = pingAfterClient;
               idAfterPlayer = idAfterClient;
            }

            GuildResponseEnvelope guildResponseEnvelope = newData.getGuild();
            UUID idAfterGuild;
            SeraphPingData pingAfterGuild;
            List clientAfterGuild;
            SeraphHypixelData playerAfterGuild;
            GuildResponseEnvelope guildAfterGuild;
            if (guildResponseEnvelope != null) {
               guildAfterGuild = guildResponseEnvelope;
               playerAfterGuild = seraphHypixelData;
               clientAfterGuild = clientAfterPlayer;
               pingAfterGuild = pingAfterPlayer;
               idAfterGuild = idAfterPlayer;
            } else {
               guildAfterGuild = payload.getGuild();
               playerAfterGuild = seraphHypixelData;
               clientAfterGuild = clientAfterPlayer;
               pingAfterGuild = pingAfterPlayer;
               idAfterGuild = idAfterPlayer;
            }

            SeraphBlacklistData newBlacklist = newData.getBlacklist();
            UUID idAfterBlacklist;
            SeraphPingData pingAfterBlacklist;
            List clientAfterBlacklist;
            SeraphHypixelData playerAfterBlacklist;
            GuildResponseEnvelope guildAfterBlacklist;
            SeraphBlacklistData seraphBlacklistData;
            if (newBlacklist != null) {
               seraphBlacklistData = newBlacklist;
               guildAfterBlacklist = guildAfterGuild;
               playerAfterBlacklist = playerAfterGuild;
               clientAfterBlacklist = clientAfterGuild;
               pingAfterBlacklist = pingAfterGuild;
               idAfterBlacklist = idAfterGuild;
            } else {
               seraphBlacklistData = payload.getBlacklist();
               guildAfterBlacklist = guildAfterGuild;
               playerAfterBlacklist = playerAfterGuild;
               clientAfterBlacklist = clientAfterGuild;
               pingAfterBlacklist = pingAfterGuild;
               idAfterBlacklist = idAfterGuild;
            }

            OffsetDateTime updatedAt = newData.getUpdatedAt();
            UUID uuid;
            SeraphPingData ping;
            List finalClient;
            SeraphHypixelData finalPlayer;
            GuildResponseEnvelope finalGuild;
            SeraphBlacklistData blacklist;
            OffsetDateTime offsetDateTime;
            if (updatedAt != null) {
               offsetDateTime = updatedAt;
               blacklist = seraphBlacklistData;
               finalGuild = guildAfterBlacklist;
               finalPlayer = playerAfterBlacklist;
               finalClient = clientAfterBlacklist;
               ping = pingAfterBlacklist;
               uuid = idAfterBlacklist;
            } else {
               offsetDateTime = payload.getUpdatedAt();
               blacklist = seraphBlacklistData;
               finalGuild = guildAfterBlacklist;
               finalPlayer = playerAfterBlacklist;
               finalClient = clientAfterBlacklist;
               ping = pingAfterBlacklist;
               uuid = idAfterBlacklist;
            }

            SeraphData combinedData = new SeraphData(ping, finalClient, finalPlayer, finalGuild, blacklist, offsetDateTime);
            String error = playerPartialUpdate.getError();
            Object defaultConstructorMarker = null;
            byte defaultsMask = 24;
            byte version = 0;
            boolean retryable = false;
            String errorText = error;
            SeraphData seraphData = combinedData;
            return new PlayerUpdate(uuid, seraphData, errorText, retryable, version, defaultsMask, (DefaultConstructorMarker)defaultConstructorMarker);
         }
      }
   }

   private final void announceUpdate(UpdateMetadata updateMetadata) {
      if (updateMetadata != null && !StringsKt.isBlank(updateMetadata.getVersion())) {
         if (this.announcedVersions.add(updateMetadata.getVersion())) {
            ChatUtil.getMinecraft().addScheduledTask(() -> {
               Object changelogText = null;
               StringBuilder stringBuilder = new StringBuilder();
               StringBuilder announcement;
               String heading;
               if (!updateMetadata.isMandatory()) {
                  heading = "An update is available: ";
                  announcement = stringBuilder;
               } else {
                  heading = "A required update is available: ";
                  announcement = stringBuilder;
               }

               announcement.append(heading);
               stringBuilder.append(updateMetadata.getVersion());
               stringBuilder.append(" - restart your client to apply it");
               String message = stringBuilder.toString();
               String url = updateMetadata.getUrl();
               CharSequence urlText = url;
               if (!(urlText != null && !StringsKt.isBlank(urlText))) {
                  ChatUtil.sendMessage(message);
               } else {
                  ChatUtil.sendComponent(PaginationUtil.linkifyToken(message + " - " + url, url, url));
               }

               changelogText = updateMetadata.getChangelog();
               if (changelogText != null) {
                  String changelog = (String)changelogText;
                  String visibleChangelog = (!StringsKt.isBlank(changelog)) ? changelog : null;

                  if (visibleChangelog != null) {
                     ChatUtil.sendMessage(visibleChangelog);
                  }
               }
            });
         }
      }
   }

   private final void postPlayerData(UUID uuid, SeraphData seraphData, boolean partial) {
      Seraph.INSTANCE.getEventBus().post(new PluginMessageEvent(uuid, seraphData, partial));
   }

   private final <T extends IncomingMessage> void completeReply(UUID uuid, T message) {
      Class messageClass = message.getClass();
      if (!WebSocketManager.isFailureReply(message)) {
         ConcurrentMap cacheByType = this.replyCache;
         Object existing = cacheByType.get(messageClass);
         Object typeCache;
         if (existing != null) {
            typeCache = existing;
         } else {
            ConcurrentHashMap createdCache = new ConcurrentHashMap();
            existing = cacheByType.putIfAbsent(messageClass, createdCache);
            if (existing != null) {
               typeCache = existing;
            } else {
               typeCache = createdCache;
            }
         }

         ((Map)typeCache).put(uuid, message);
      }

      ConcurrentHashMap typePending = this.pendingReplies.get(messageClass);
      CompletableFuture completableFuture = typePending == null
         ? null
         : (CompletableFuture)typePending.remove(uuid);

      CompletableFuture pendingFuture = completableFuture instanceof CompletableFuture ? completableFuture : null;

      if (pendingFuture != null) {
         pendingFuture.complete(message);
      }
   }

   @Override
   public void onClose(int code, @Nullable String reason, boolean remote) {
      Logger closeLogger = SeraphInitializer.getLogger();
      Object[] logArguments = new Object[]{code, null};
      Logger logger;
      String logFormat;
      Object[] targetArguments;
      byte reasonIndex;
      String reasonText;
      if (reason != null) {
         reasonText = reason;
         reasonIndex = 1;
         targetArguments = logArguments;
         logFormat = "Websocket closed with code {} ({})";
         logger = closeLogger;
      } else {
         reasonText = "no reason given";
         reasonIndex = 1;
         targetArguments = logArguments;
         logFormat = "Websocket closed with code {} ({})";
         logger = closeLogger;
      }

      targetArguments[reasonIndex] = reasonText;
      logger.warn(logFormat, logArguments);
      this.stopKeepAlive();
      this.scheduleReconnect();
   }

   @Override
   public void onError(@NotNull Exception exception) {
      SeraphInitializer.getLogger().error("Websocket Error", exception);
   }

   private final void scheduleReconnect() {
      if (this.reconnectScheduled.compareAndSet(false, true)) {
         int attempt = this.reconnectAttempts.incrementAndGet();
         long backoff = RangesKt.coerceAtMost(1000L << RangesKt.coerceAtMost(attempt - 1, 6), 60000L);
         long delay = backoff / 2 + ThreadLocalRandom.current().nextLong(backoff / 2 + 1L);
         Logger logger = SeraphInitializer.getLogger();
         Object[] logArguments = new Object[]{delay, attempt};
         logger.info("Reconnecting in {}ms (attempt {})", logArguments);
         this.scheduledExecutorService.schedule(() -> {
            this.reconnectScheduled.set(false);
            SeraphWebSocketClient seraphWebSocketClient = this;

            Object result;
            try {
               seraphWebSocketClient.uri = WebSocketManager.buildUri$default(null, 1, null);
               seraphWebSocketClient.reconnect();
               result = KotlinInterop.constructResult(Unit.INSTANCE);
            } catch (Throwable throwable) {
               result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
            }

            Throwable failure = KotlinInterop.exceptionOrNullResult(result);
            if (failure != null) {
               SeraphInitializer.getLogger().warn("Failed to start a websocket reconnect", failure);
               this.scheduleReconnect();
            }
         }, delay, TimeUnit.MILLISECONDS);
      }
   }

   public final boolean sendMessage(@NotNull OutgoingMessage message) {
      if (!this.isOpen()) {
         if (!this.sendQueue.offer(message)) {
            SeraphInitializer.getLogger().warn("Dropped a websocket packet, the send queue is full");
         }

         return false;
      } else {
         SeraphWebSocketClient seraphWebSocketClient = this;

         SeraphWebSocketClient self;
         Object result;
         try {
            self = seraphWebSocketClient;
            Json json = WebSocketManager.getJson();
            JsonObject jsonObject = self.toJson(message);
            json.getSerializersModule();
            String payload = json.encodeToString(JsonObject.Companion.serializer(), jsonObject);
            if (self.protocolVersion >= 3) {
               self.send(payload.getBytes(Charsets.UTF_8));
            } else {
               self.send(payload);
            }

            result = KotlinInterop.constructResult(true);
         } catch (Throwable throwable) {
            result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
         }

         Throwable failure = KotlinInterop.exceptionOrNullResult(result);
         Object sent;
         if (failure != null) {
            Throwable throwable = failure;
            SeraphInitializer.getLogger().warn("Failed to send a websocket packet", throwable);
            this.sendQueue.offer(message);
            sent = false;
         } else {
            sent = result;
         }

         return (Boolean)sent;
      }
   }

   private final JsonObject toJson(OutgoingMessage outgoingMessage) {
      Json json = WebSocketManager.getJson();
      json.getSerializersModule();
      JsonObject jsonObject = JsonElementKt.getJsonObject(json.encodeToJsonElement(OutgoingMessage.Companion.serializer(), outgoingMessage));
      return this.protocolVersion == 1 ? jsonObject : new JsonObject(MapsKt.plus(jsonObject, TuplesKt.to("version", JsonElementKt.JsonPrimitive(this.protocolVersion))));
   }

   public final void clearCaches() {
      this.replyCache.clear();
      this.refusalCounts.clear();
      this.playerBatchSender.clear();
   }
}
