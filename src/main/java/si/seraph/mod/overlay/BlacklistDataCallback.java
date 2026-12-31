package si.seraph.mod.overlay;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

import si.seraph.mod.api.SeraphBlacklistData;
import si.seraph.mod.util.AsyncStates;
import si.seraph.mod.util.FutureUtil;
import si.seraph.mod.util.KotlinInterop;

public final class BlacklistDataCallback implements Function2<SeraphBlacklistData, Throwable, Unit> {
   final PlayerData playerData;

   public BlacklistDataCallback(PlayerData playerData) {
      this.playerData = playerData;
   }

   public final Unit invoke(SeraphBlacklistData value, Throwable throwable) {
      if (throwable != null) {
         Object result = KotlinInterop.constructResult(ResultKt.createFailure(FutureUtil.unwrapCompletion(throwable)));
         this.playerData.setBlacklistData(AsyncStates.fromResult(result));
      } else {
         Object result = KotlinInterop.constructResult(value);
         this.playerData.setBlacklistData(AsyncStates.fromResult(result));
      }
      return Unit.INSTANCE;
   }
}
