package si.seraph.mod.overlay;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.apache.logging.log4j.Logger;

import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.api.GuildResponse;
import si.seraph.mod.util.AsyncStates;
import si.seraph.mod.util.FutureUtil;
import si.seraph.mod.util.KotlinInterop;

public final class GuildDataCallback implements Function2<GuildResponse, Throwable, Unit> {
   final PlayerData playerData;
   final String playerName;

   public GuildDataCallback(PlayerData playerData, String playerName) {
      this.playerData = playerData;
      this.playerName = playerName;
   }

   public final Unit invoke(GuildResponse value, Throwable throwable) {
      if (throwable != null) {
         Object result = KotlinInterop.constructResult(ResultKt.createFailure(FutureUtil.unwrapCompletion(throwable)));
         this.playerData.setGuildData(AsyncStates.fromResult(result));
         if (KotlinInterop.isSuccessResult(result)) {
            GuildResponse guildResponse = (GuildResponse)result;
            if (guildResponse != null) {
               String failureCause = guildResponse.getError();
               if (failureCause != null) {
                  String cause = failureCause;
                  Logger logger = SeraphInitializer.getLogger();
                  Object[] causeLogArgs = new Object[]{this.playerName, cause};
                  logger.warn("Could not fetch guild data for {}: {}", causeLogArgs);
               }
            }
         }

         Throwable failure = KotlinInterop.exceptionOrNullResult(result);
         if (failure != null) {
            Throwable error = failure;
            Logger logger = SeraphInitializer.getLogger();
            Object[] errorLogArgs = new Object[]{this.playerName, error};
            logger.warn("Could not fetch guild data for {}", errorLogArgs);
         }
      } else {
         Object result = KotlinInterop.constructResult(value);
         this.playerData.setGuildData(AsyncStates.fromResult(result));
         if (KotlinInterop.isSuccessResult(result)) {
            GuildResponse guildResponse = (GuildResponse)result;
            if (guildResponse != null) {
               String successCause = guildResponse.getError();
               if (successCause != null) {
                  String reason = successCause;
                  Logger logger = SeraphInitializer.getLogger();
                  Object[] reasonLogArgs = new Object[]{this.playerName, reason};
                  logger.warn("Could not fetch guild data for {}: {}", reasonLogArgs);
               }
            }
         }

         Throwable resultFailure = KotlinInterop.exceptionOrNullResult(result);
         if (resultFailure != null) {
            Throwable resultError = resultFailure;
            Logger logger = SeraphInitializer.getLogger();
            Object[] resultErrorArgs = new Object[]{this.playerName, resultError};
            logger.warn("Could not fetch guild data for {}", resultErrorArgs);
         }
      }
      return Unit.INSTANCE;
   }
}
