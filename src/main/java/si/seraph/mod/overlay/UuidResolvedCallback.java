package si.seraph.mod.overlay;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

import si.seraph.mod.Seraph;
import si.seraph.mod.api.ApiClient;
import si.seraph.mod.api.BlacklistDataSource;
import si.seraph.mod.api.GuildDataSource;
import si.seraph.mod.api.GuildResponseEnvelope;
import si.seraph.mod.api.HypixelData;
import si.seraph.mod.api.HypixelDataSource;
import si.seraph.mod.api.PlayerCache;
import si.seraph.mod.api.SeraphClientData;
import si.seraph.mod.api.SeraphPingData;
import si.seraph.mod.api.SeraphTagDataSource;
import si.seraph.mod.api.TagFetchCoordinator;
import si.seraph.mod.network.HypixelDataConverter;
import si.seraph.mod.network.PlayerUpdate;
import si.seraph.mod.network.SeraphData;
import si.seraph.mod.network.SeraphHypixelData;
import si.seraph.mod.network.SeraphWebSocketClient;
import si.seraph.mod.overlay.hud.OverlayGameMode;
import si.seraph.mod.settings.OverlayModeSettings;
import si.seraph.mod.settings.SettingsExtensions;
import si.seraph.mod.util.AsyncStates;
import si.seraph.mod.util.BiConsumerAdapter;
import si.seraph.mod.util.Done;
import si.seraph.mod.util.Error;
import si.seraph.mod.util.FutureUtil;
import si.seraph.mod.util.KotlinInterop;
import si.seraph.mod.util.Loading;

public final class UuidResolvedCallback implements Function2<UUID, Throwable, Unit> {
   final PlayerData playerData;
   final Function1 callback;
   final boolean blocking;
   final String playerName;

   public UuidResolvedCallback(PlayerData playerData, Function1 callback, boolean blocking, String playerName) {
      this.playerData = playerData;
      this.callback = callback;
      this.blocking = blocking;
      this.playerName = playerName;
   }

   public final Unit invoke(UUID value, Throwable throwable) {
      if (throwable != null) {
         Object result = KotlinInterop.constructResult(ResultKt.createFailure(FutureUtil.unwrapCompletion(throwable)));
         this.playerData.setUuid(AsyncStates.fromResult(result));
         Throwable failure = KotlinInterop.exceptionOrNullResult(result);
         if (failure != null) {
            Throwable failureError = failure;
            Error error = new Error(failureError);
            this.playerData.setSeraphClientData(error);
            this.playerData.setSeraphPingData(error);
            this.playerData.setSeraphTags(error);
            this.playerData.setBlacklistData(error);
            this.playerData.setHypixelData(error);
            this.playerData.setGuildData(error);
            if (this.callback != null) {
               this.callback.invoke(this.playerData);
               Unit unit = Unit.INSTANCE;
            } else {
               Object noCallbackOnFailure = null;
            }
         }

         if (KotlinInterop.isSuccessResult(result)) {
            List requestedColumns;
            UUID uUID;
            label639: {
               uUID = (UUID)result;
               this.playerData.setSeraphClientData(Loading.INSTANCE);
               this.playerData.setSeraphPingData(Loading.INSTANCE);
               this.playerData.setHypixelData(Loading.INSTANCE);
               this.playerData.setGuildData(Loading.INSTANCE);
               OverlayGameMode overlayGameMode = Seraph.INSTANCE.getOverlayManager().getSession().getOverlayGameMode();
               if (overlayGameMode != null) {
                  OverlayModeSettings overlayModeSettings = overlayGameMode.getOverlayModeSettings();
                  if (overlayModeSettings != null) {
                     List columns = overlayModeSettings.getColumns();
                     if (columns != null) {
                        Iterable iterable = columns;
                        ArrayList columnLabels = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));

                        for (Object columnEntry : iterable) {
                           OverlayColumn overlayColumn = (OverlayColumn)columnEntry;
                           columnLabels.add(overlayColumn.getLabel().toUpperCase(Locale.ROOT));
                        }

                        List mutableLabels = CollectionsKt.toMutableList(columnLabels);
                        if (mutableLabels != null) {
                           requestedColumns = mutableLabels;
                           break label639;
                        }
                     }
                  }
               }

               requestedColumns = new ArrayList();
            }

            boolean usesOwnApi = SettingsExtensions.hasApiAccess(Seraph.INSTANCE.getSettingsView());
            if (!usesOwnApi && Seraph.INSTANCE.getSettingsView().isUseSeraphPlayerCache()) {
               Boolean addedPlayer = requestedColumns.add("PLAYER");
            } else {
               CompletableFuture completableFuture = PlayerCache.INSTANCE.get(uUID, HypixelDataSource.INSTANCE);
               Function2 callback = new HypixelDataCallback(this.playerData, usesOwnApi, this.blocking, this.callback, this.playerName);
               CompletableFuture hypixelFuture = completableFuture.whenCompleteAsync(new BiConsumerAdapter(callback), Seraph.INSTANCE.getExecutorService());
            }

            if (!this.blocking) {
               if (usesOwnApi) {
                  SeraphWebSocketClient.requestPlayer$default(Seraph.INSTANCE.getSeraphWebSocketClient(), uUID, false, 2, null);
                  Unit unit = Unit.INSTANCE;
               } else {
                  SeraphWebSocketClient seraphWebSocketClient = Seraph.INSTANCE.getSeraphWebSocketClient();
                  CompletableFuture completableFuture = seraphWebSocketClient.fetch(uUID, PlayerUpdate.class);
                  Function2 callback = new PlayerUpdateCallback(this.playerName, uUID, usesOwnApi, this.playerData, this.callback);
                  CompletableFuture updateFuture = completableFuture.whenCompleteAsync(new BiConsumerAdapter(callback), Seraph.INSTANCE.getExecutorService());
               }
            } else {
               try {
                  SeraphData seraphData;
                  PlayerUpdate playerUpdate = ApiClient.INSTANCE.fetchPlayerUpdate(uUID);
                  seraphData = playerUpdate.getPayload();
                  label601:
                  if (!usesOwnApi) {
                     SeraphHypixelData seraphHypixelData;
                     label613: {
                        if (seraphData != null) {
                           SeraphHypixelData player = seraphData.getPlayer();
                           if (player != null) {
                              SeraphHypixelData playerPayload = player;
                              if (playerPayload.getPlayer() != null) {
                                 seraphHypixelData = playerPayload;
                              } else {
                                 seraphHypixelData = null;
                              }
                              break label613;
                           }
                        }

                        seraphHypixelData = null;
                     }

                     if (seraphHypixelData != null) {
                        this.playerData.setHypixelData(new Done<>(new HypixelData(HypixelDataConverter.toPlayerJson(seraphHypixelData))));
                     } else if (playerUpdate.getError() != null) {
                        this.playerData.setHypixelData(new Error(new Exception(playerUpdate.getError())));
                     } else {
                        this.playerData.setHypixelData(new Done<>(null));
                     }

                     if (seraphData != null) {
                        GuildResponseEnvelope guildResponseEnvelope = seraphData.getGuild();
                        if (guildResponseEnvelope != null) {
                           GuildResponseEnvelope guildEnvelope = guildResponseEnvelope;
                           this.playerData.setGuildData(new Done<>(guildEnvelope.getGuild()));
                           Unit unit = Unit.INSTANCE;
                           break label601;
                        }
                     }

                     Object noGuild = null;
                  }

                  label598: {
                     if (seraphData != null) {
                        List client = seraphData.getClient();
                        if (client != null) {
                           List clients = client;
                           this.playerData.setSeraphClientData(new Done<List<SeraphClientData>>(clients));
                           Unit unit = Unit.INSTANCE;
                           break label598;
                        }
                     }

                     Object noClient = null;
                  }

                  label592: {
                     if (seraphData != null) {
                        SeraphPingData ping = seraphData.getPing();
                        if (ping != null) {
                           SeraphPingData seraphPingData = ping;
                           this.playerData.setSeraphPingData(new Done<>(seraphPingData));
                           Unit unit = Unit.INSTANCE;
                           break label592;
                        }
                     }

                     Object noPing = null;
                  }

                  this.playerData.applyCachedSeraphData();
               } catch (Exception exception) {
                  Error fetchError = new Error(exception);
                  if (!usesOwnApi) {
                     this.playerData.setHypixelData(fetchError);
                     this.playerData.setGuildData(fetchError);
                  }

                  this.playerData.setSeraphClientData(fetchError);
                  this.playerData.setSeraphPingData(fetchError);
               } finally {
                  if (this.callback != null) {
                     this.callback.invoke(this.playerData);
                     Unit unit = Unit.INSTANCE;
                  } else {
                     Object noCallbackAfterFetch = null;
                  }
               }

               Unit completed = Unit.INSTANCE;
            }

            CompletableFuture lookupFuture = PlayerCache.INSTANCE.get(uUID, BlacklistDataSource.INSTANCE);
            Function2 lookupCallback = new BlacklistDataCallback(this.playerData);
            lookupFuture.whenCompleteAsync(new BiConsumerAdapter(lookupCallback), Seraph.INSTANCE.getExecutorService());
            lookupFuture = PlayerCache.INSTANCE.get(uUID, SeraphTagDataSource.INSTANCE);
            lookupCallback = new SeraphTagsCallback(this.playerData);
            lookupFuture.whenCompleteAsync(new BiConsumerAdapter(lookupCallback), Seraph.INSTANCE.getExecutorService());
            if (requestedColumns.contains("GUILD")) {
               lookupFuture = PlayerCache.INSTANCE.get(uUID, GuildDataSource.INSTANCE);
               lookupCallback = new GuildDataCallback(this.playerData, this.playerName);
               lookupFuture.whenCompleteAsync(new BiConsumerAdapter(lookupCallback), Seraph.INSTANCE.getExecutorService());
            }

            lookupFuture = PlayerCache.INSTANCE.get(uUID, TagFetchCoordinator.INSTANCE);
            lookupCallback = new CustomTagsCallback(this.playerData);
            lookupFuture.whenCompleteAsync(new BiConsumerAdapter(lookupCallback), Seraph.INSTANCE.getExecutorService());
         }
      } else {
         Object result = KotlinInterop.constructResult(value);
         this.playerData.setUuid(AsyncStates.fromResult(result));
         Throwable resultFailure = KotlinInterop.exceptionOrNullResult(result);
         if (resultFailure != null) {
            Throwable error = resultFailure;
            Error lookupError = new Error(error);
            this.playerData.setSeraphClientData(lookupError);
            this.playerData.setSeraphPingData(lookupError);
            this.playerData.setSeraphTags(lookupError);
            this.playerData.setBlacklistData(lookupError);
            this.playerData.setHypixelData(lookupError);
            this.playerData.setGuildData(lookupError);
            if (this.callback != null) {
               this.callback.invoke(this.playerData);
               Unit unit = Unit.INSTANCE;
            } else {
               Object noCallbackOnResult = null;
            }
         }

         if (KotlinInterop.isSuccessResult(result)) {
            List wantedColumns;
            UUID uuid;
            label700: {
               uuid = (UUID)result;
               this.playerData.setSeraphClientData(Loading.INSTANCE);
               this.playerData.setSeraphPingData(Loading.INSTANCE);
               this.playerData.setHypixelData(Loading.INSTANCE);
               this.playerData.setGuildData(Loading.INSTANCE);
               OverlayGameMode overlayGameMode = Seraph.INSTANCE.getOverlayManager().getSession().getOverlayGameMode();
               if (overlayGameMode != null) {
                  OverlayModeSettings overlayModeSettings = overlayGameMode.getOverlayModeSettings();
                  if (overlayModeSettings != null) {
                     List columns = overlayModeSettings.getColumns();
                     if (columns != null) {
                        Iterable iterable = columns;
                        ArrayList wantedLabels = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));

                        for (Object wantedColumnEntry : iterable) {
                           OverlayColumn wantedColumn = (OverlayColumn)wantedColumnEntry;
                           wantedLabels.add(wantedColumn.getLabel().toUpperCase(Locale.ROOT));
                        }

                        List mutableWantedLabels = CollectionsKt.toMutableList(wantedLabels);
                        if (mutableWantedLabels != null) {
                           wantedColumns = mutableWantedLabels;
                           break label700;
                        }
                     }
                  }
               }

               wantedColumns = new ArrayList();
            }

            boolean fetchesDirectly = SettingsExtensions.hasApiAccess(Seraph.INSTANCE.getSettingsView());
            if (!fetchesDirectly && Seraph.INSTANCE.getSettingsView().isUseSeraphPlayerCache()) {
               Boolean addedPlayerColumn = wantedColumns.add("PLAYER");
            } else {
               CompletableFuture completableFuture = PlayerCache.INSTANCE.get(uuid, HypixelDataSource.INSTANCE);
               Function2 callback = new HypixelDataCallback(this.playerData, fetchesDirectly, this.blocking, this.callback, this.playerName);
               CompletableFuture statsFuture = completableFuture.whenCompleteAsync(new BiConsumerAdapter(callback), Seraph.INSTANCE.getExecutorService());
            }

            if (!this.blocking) {
               if (fetchesDirectly) {
                  SeraphWebSocketClient.requestPlayer$default(Seraph.INSTANCE.getSeraphWebSocketClient(), uuid, false, 2, null);
                  Unit unit = Unit.INSTANCE;
               } else {
                  SeraphWebSocketClient seraphWebSocketClient = Seraph.INSTANCE.getSeraphWebSocketClient();
                  CompletableFuture completableFuture = seraphWebSocketClient.fetch(uuid, PlayerUpdate.class);
                  Function2 callback = new PlayerUpdateCallback(this.playerName, uuid, fetchesDirectly, this.playerData, this.callback);
                  CompletableFuture seraphFuture = completableFuture.whenCompleteAsync(new BiConsumerAdapter(callback), Seraph.INSTANCE.getExecutorService());
               }
            } else {
               try {
                  SeraphData seraphData;
                  PlayerUpdate playerUpdate = ApiClient.INSTANCE.fetchPlayerUpdate(uuid);
                  seraphData = playerUpdate.getPayload();
                  label662:
                  if (!fetchesDirectly) {
                     SeraphHypixelData seraphHypixelData;
                     label674: {
                        if (seraphData != null) {
                           SeraphHypixelData player = seraphData.getPlayer();
                           if (player != null) {
                              SeraphHypixelData playerStats = player;
                              if (playerStats.getPlayer() != null) {
                                 seraphHypixelData = playerStats;
                              } else {
                                 seraphHypixelData = null;
                              }
                              break label674;
                           }
                        }

                        seraphHypixelData = null;
                     }

                     if (seraphHypixelData != null) {
                        this.playerData.setHypixelData(new Done<>(new HypixelData(HypixelDataConverter.toPlayerJson(seraphHypixelData))));
                     } else if (playerUpdate.getError() != null) {
                        this.playerData.setHypixelData(new Error(new Exception(playerUpdate.getError())));
                     } else {
                        this.playerData.setHypixelData(new Done<>(null));
                     }

                     if (seraphData != null) {
                        GuildResponseEnvelope guildResponseEnvelope = seraphData.getGuild();
                        if (guildResponseEnvelope != null) {
                           GuildResponseEnvelope guildEnvelope = guildResponseEnvelope;
                           this.playerData.setGuildData(new Done<>(guildEnvelope.getGuild()));
                           Unit unit = Unit.INSTANCE;
                           break label662;
                        }
                     }

                     Object noGuildData = null;
                  }

                  label659: {
                     if (seraphData != null) {
                        List client = seraphData.getClient();
                        if (client != null) {
                           List clientList = client;
                           this.playerData.setSeraphClientData(new Done<List<SeraphClientData>>(clientList));
                           Unit unit = Unit.INSTANCE;
                           break label659;
                        }
                     }

                     Object noClientData = null;
                  }

                  label653: {
                     if (seraphData != null) {
                        SeraphPingData ping = seraphData.getPing();
                        if (ping != null) {
                           SeraphPingData seraphPingData = ping;
                           this.playerData.setSeraphPingData(new Done<>(seraphPingData));
                           Unit unit = Unit.INSTANCE;
                           break label653;
                        }
                     }

                     Object noPingData = null;
                  }

                  this.playerData.applyCachedSeraphData();
               } catch (Exception error) {
                  Error requestError = new Error(error);
                  if (!fetchesDirectly) {
                     this.playerData.setHypixelData(requestError);
                     this.playerData.setGuildData(requestError);
                  }

                  this.playerData.setSeraphClientData(requestError);
                  this.playerData.setSeraphPingData(requestError);
               } finally {
                  if (this.callback != null) {
                     this.callback.invoke(this.playerData);
                     Unit unit = Unit.INSTANCE;
                  } else {
                     Object noCallbackAfterRequest = null;
                  }
               }

               Unit finished = Unit.INSTANCE;
            }

            CompletableFuture dataFuture = PlayerCache.INSTANCE.get(uuid, BlacklistDataSource.INSTANCE);
            Function2 dataCallback = new BlacklistDataCallback(this.playerData);
            dataFuture.whenCompleteAsync(new BiConsumerAdapter(dataCallback), Seraph.INSTANCE.getExecutorService());
            dataFuture = PlayerCache.INSTANCE.get(uuid, SeraphTagDataSource.INSTANCE);
            dataCallback = new SeraphTagsCallback(this.playerData);
            dataFuture.whenCompleteAsync(new BiConsumerAdapter(dataCallback), Seraph.INSTANCE.getExecutorService());
            if (wantedColumns.contains("GUILD")) {
               dataFuture = PlayerCache.INSTANCE.get(uuid, GuildDataSource.INSTANCE);
               dataCallback = new GuildDataCallback(this.playerData, this.playerName);
               dataFuture.whenCompleteAsync(new BiConsumerAdapter(dataCallback), Seraph.INSTANCE.getExecutorService());
            }

            dataFuture = PlayerCache.INSTANCE.get(uuid, TagFetchCoordinator.INSTANCE);
            dataCallback = new CustomTagsCallback(this.playerData);
            dataFuture.whenCompleteAsync(new BiConsumerAdapter(dataCallback), Seraph.INSTANCE.getExecutorService());
         }
      }
      return Unit.INSTANCE;
   }
}
