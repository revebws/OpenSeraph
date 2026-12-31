package si.seraph.mod.overlay;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.apache.logging.log4j.Logger;

import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.api.HypixelData;
import si.seraph.mod.util.AsyncStates;
import si.seraph.mod.util.FutureUtil;
import si.seraph.mod.util.KotlinInterop;

public final class HypixelDataCallback implements Function2<HypixelData, Throwable, Unit> {
   final PlayerData playerData;
   final boolean usesOwnApi;
   final boolean blocking;
   final Function1 callback;
   final String playerName;

   public HypixelDataCallback(PlayerData playerData, boolean usesOwnApi, boolean blocking, Function1 callback, String playerName) {
      this.playerData = playerData;
      this.usesOwnApi = usesOwnApi;
      this.blocking = blocking;
      this.callback = callback;
      this.playerName = playerName;
   }

   public final Unit invoke(HypixelData value, Throwable throwable) {
      if (throwable != null) {
         Object result = KotlinInterop.constructResult(ResultKt.createFailure(FutureUtil.unwrapCompletion(throwable)));
         this.playerData.setHypixelData(AsyncStates.fromResult(result));
         if (KotlinInterop.isSuccessResult(result)) {
            HypixelData hypixelData = (HypixelData)result;
            if (hypixelData != null) {
               String failureCause = hypixelData.getError();
               if (failureCause != null) {
                  String cause = failureCause;
                  Logger logger = SeraphInitializer.getLogger();
                  Object[] causeLogArgs = new Object[]{this.playerName, cause};
                  logger.warn("Could not fetch hypixel data for {}: {}", causeLogArgs);
               }
            }
         }

         Throwable failure = KotlinInterop.exceptionOrNullResult(result);
         if (failure != null) {
            Throwable error = failure;
            Logger logger = SeraphInitializer.getLogger();
            Object[] errorLogArgs = new Object[]{this.playerName, error};
            logger.warn("Could not fetch hypixel data for {}", errorLogArgs);
         }

         if (this.usesOwnApi && !this.blocking && this.callback != null) {
            this.callback.invoke(this.playerData);
         }
      } else {
         Object result = KotlinInterop.constructResult(value);
         this.playerData.setHypixelData(AsyncStates.fromResult(result));
         if (KotlinInterop.isSuccessResult(result)) {
            HypixelData hypixelData = (HypixelData)result;
            if (hypixelData != null) {
               String successCause = hypixelData.getError();
               if (successCause != null) {
                  String reason = successCause;
                  Logger logger = SeraphInitializer.getLogger();
                  Object[] reasonLogArgs = new Object[]{this.playerName, reason};
                  logger.warn("Could not fetch hypixel data for {}: {}", reasonLogArgs);
               }
            }
         }

         Throwable resultFailure = KotlinInterop.exceptionOrNullResult(result);
         if (resultFailure != null) {
            Throwable resultError = resultFailure;
            Logger logger = SeraphInitializer.getLogger();
            Object[] resultErrorArgs = new Object[]{this.playerName, resultError};
            logger.warn("Could not fetch hypixel data for {}", resultErrorArgs);
         }

         if (this.usesOwnApi && !this.blocking && this.callback != null) {
            this.callback.invoke(this.playerData);
         }
      }
      return Unit.INSTANCE;
   }
}
