package si.seraph.mod.overlay;

import java.util.List;
import java.util.UUID;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.apache.logging.log4j.Logger;

import si.seraph.mod.Seraph;
import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.api.GuildResponseEnvelope;
import si.seraph.mod.api.HypixelData;
import si.seraph.mod.api.SeraphClientData;
import si.seraph.mod.api.SeraphPingData;
import si.seraph.mod.network.HypixelDataConverter;
import si.seraph.mod.network.PlayerUpdate;
import si.seraph.mod.network.SeraphData;
import si.seraph.mod.network.SeraphHypixelData;
import si.seraph.mod.network.SeraphWebSocketClient;
import si.seraph.mod.util.AsyncState;
import si.seraph.mod.util.Done;
import si.seraph.mod.util.Error;
import si.seraph.mod.util.FutureUtil;
import si.seraph.mod.util.KotlinInterop;
import si.seraph.mod.util.Loading;

public final class PlayerUpdateCallback implements Function2<PlayerUpdate, Throwable, Unit> {
   final String playerName;
   final UUID uuid;
   final boolean usesOwnApi;
   final PlayerData playerData;
   final Function1 callback;

   public PlayerUpdateCallback(String playerName, UUID uuid, boolean usesOwnApi, PlayerData playerData, Function1 callback) {
      this.playerName = playerName;
      this.uuid = uuid;
      this.usesOwnApi = usesOwnApi;
      this.playerData = playerData;
      this.callback = callback;
   }

   public final Unit invoke(PlayerUpdate value, Throwable throwable) {
      if (throwable != null) {
         Object result = KotlinInterop.constructResult(ResultKt.createFailure(FutureUtil.unwrapCompletion(throwable)));
         if (KotlinInterop.isFailureResult(result)) {
            Logger logger = SeraphInitializer.getLogger();
            Object[] logArgs = new Object[]{this.playerName, KotlinInterop.exceptionOrNullResult(result)};
            logger.warn("The stats server did not answer for {}, asking again", logArgs);
            SeraphWebSocketClient.requestPlayer$default(Seraph.INSTANCE.getSeraphWebSocketClient(), this.uuid, false, 2, null);
            Throwable failure = KotlinInterop.exceptionOrNullResult(result);
            Throwable requestError;
            if (failure != null) {
               requestError = failure;
            } else {
               Object response = KotlinInterop.getOrNull(result);

               String errorMessage;
               label147: {
                  PlayerUpdate playerUpdate = (PlayerUpdate)response;
                  if ((PlayerUpdate)response != null) {
                     String responseError = playerUpdate.getError();
                     if (responseError != null) {
                        errorMessage = responseError;
                        break label147;
                     }
                  }

                  errorMessage = "Unknown error";
               }

               requestError = new Exception(errorMessage);
            }

            Error error = new Error(requestError);
            if (!this.usesOwnApi) {
               this.playerData.setHypixelData(error);
               this.playerData.setGuildData(error);
            }

            this.playerData.setSeraphClientData(error);
            this.playerData.setSeraphPingData(error);
            if (this.callback != null) {
               this.callback.invoke(this.playerData);
            }
         } else {
            Object payloadResult = KotlinInterop.getOrNull(result);

            PlayerUpdate maybeUpdate = (PlayerUpdate)payloadResult;
            if ((PlayerUpdate)payloadResult != null) {
               PlayerUpdate playerUpdate = maybeUpdate;
               SeraphData seraphData = playerUpdate.getPayload();
               if (!this.usesOwnApi) {
                  SeraphHypixelData seraphHypixelData = seraphData == null ? null : seraphData.getPlayer();

                  if (seraphHypixelData != null) {
                     this.playerData.setHypixelData(new Done<>(new HypixelData(HypixelDataConverter.toPlayerJson(seraphHypixelData))));
                  } else if (this.playerData.getHypixelData() instanceof Loading) {
                     PlayerData playerData = this.playerData;
                     PlayerData target;
                     AsyncState asyncState;
                     if (playerUpdate.getError() == null) {
                        PlayerData sameTarget = playerData;
                        asyncState = new Done(null);
                        target = sameTarget;
                     } else {
                        asyncState = new Error(new Exception(playerUpdate.getError()));
                        target = playerData;
                     }

                     target.setHypixelData(asyncState);
                  }

                  if (seraphData != null) {
                     GuildResponseEnvelope guildResponseEnvelope = seraphData.getGuild();
                     if (guildResponseEnvelope != null) {
                        GuildResponseEnvelope guildEnvelope = guildResponseEnvelope;
                        this.playerData.setGuildData(new Done<>(guildEnvelope.getGuild()));
                     }
                  }
               }

               if (seraphData != null) {
                  List client = seraphData.getClient();
                  if (client != null) {
                     List clients = client;
                     this.playerData.setSeraphClientData(new Done<List<SeraphClientData>>(clients));
                  }
               }

               if (seraphData != null) {
                  SeraphPingData ping = seraphData.getPing();
                  if (ping != null) {
                     SeraphPingData seraphPingData = ping;
                     this.playerData.setSeraphPingData(new Done<>(seraphPingData));
                  }
               }

               this.playerData.applyCachedSeraphData();
               if (this.callback != null) {
                  this.callback.invoke(this.playerData);
               }
            }
         }
      } else {
         Object result = KotlinInterop.constructResult(value);
         if (KotlinInterop.isFailureResult(result)) {
            Logger logger = SeraphInitializer.getLogger();
            Object[] retryLogArgs = new Object[]{this.playerName, KotlinInterop.exceptionOrNullResult(result)};
            logger.warn("The stats server did not answer for {}, asking again", retryLogArgs);
            SeraphWebSocketClient.requestPlayer$default(Seraph.INSTANCE.getSeraphWebSocketClient(), this.uuid, false, 2, null);
            Throwable resultFailure = KotlinInterop.exceptionOrNullResult(result);
            Throwable error;
            if (resultFailure != null) {
               error = resultFailure;
            } else {
               Object failedResponse = KotlinInterop.getOrNull(result);

               String failureMessage;
               label182: {
                  PlayerUpdate playerUpdate = (PlayerUpdate)failedResponse;
                  if ((PlayerUpdate)failedResponse != null) {
                     String updateError = playerUpdate.getError();
                     if (updateError != null) {
                        failureMessage = updateError;
                        break label182;
                     }
                  }

                  failureMessage = "Unknown error";
               }

               error = new Exception(failureMessage);
            }

            Error errorState = new Error(error);
            if (!this.usesOwnApi) {
               this.playerData.setHypixelData(errorState);
               this.playerData.setGuildData(errorState);
            }

            this.playerData.setSeraphClientData(errorState);
            this.playerData.setSeraphPingData(errorState);
            if (this.callback != null) {
               this.callback.invoke(this.playerData);
            }
         } else {
            Object successPayload = KotlinInterop.getOrNull(result);

            PlayerUpdate playerUpdate = (PlayerUpdate)successPayload;
            if ((PlayerUpdate)successPayload != null) {
               PlayerUpdate update = playerUpdate;
               SeraphData payload = update.getPayload();
               if (!this.usesOwnApi) {
                  SeraphHypixelData seraphHypixelData = payload == null ? null : payload.getPlayer();

                  if (seraphHypixelData != null) {
                     this.playerData.setHypixelData(new Done<>(new HypixelData(HypixelDataConverter.toPlayerJson(seraphHypixelData))));
                  } else if (this.playerData.getHypixelData() instanceof Loading) {
                     PlayerData playerData = this.playerData;
                     PlayerData updateTarget;
                     AsyncState hypixelState;
                     if (update.getError() == null) {
                        PlayerData originalTarget = playerData;
                        hypixelState = new Done(null);
                        updateTarget = originalTarget;
                     } else {
                        hypixelState = new Error(new Exception(update.getError()));
                        updateTarget = playerData;
                     }

                     updateTarget.setHypixelData(hypixelState);
                  }

                  if (payload != null) {
                     GuildResponseEnvelope guildResponseEnvelope = payload.getGuild();
                     if (guildResponseEnvelope != null) {
                        GuildResponseEnvelope guildEnvelope = guildResponseEnvelope;
                        this.playerData.setGuildData(new Done<>(guildEnvelope.getGuild()));
                     }
                  }
               }

               if (payload != null) {
                  List client = payload.getClient();
                  if (client != null) {
                     List clientList = client;
                     this.playerData.setSeraphClientData(new Done<List<SeraphClientData>>(clientList));
                  }
               }

               if (payload != null) {
                  SeraphPingData ping = payload.getPing();
                  if (ping != null) {
                     SeraphPingData seraphPingData = ping;
                     this.playerData.setSeraphPingData(new Done<>(seraphPingData));
                  }
               }

               this.playerData.applyCachedSeraphData();
               if (this.callback != null) {
                  this.callback.invoke(this.playerData);
               }
            }
         }
      }
      return Unit.INSTANCE;
   }
}
