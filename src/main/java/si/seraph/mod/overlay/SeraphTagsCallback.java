package si.seraph.mod.overlay;

import java.util.List;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

import si.seraph.mod.api.CustomTagSchema;
import si.seraph.mod.util.AsyncStates;
import si.seraph.mod.util.FutureUtil;
import si.seraph.mod.util.KotlinInterop;

public final class SeraphTagsCallback implements Function2<List<? extends CustomTagSchema>, Throwable, Unit> {
   final PlayerData playerData;

   public SeraphTagsCallback(PlayerData playerData) {
      this.playerData = playerData;
   }

   public final Unit invoke(List<? extends CustomTagSchema> value, Throwable throwable) {
      if (throwable != null) {
         Object result = KotlinInterop.constructResult(ResultKt.createFailure(FutureUtil.unwrapCompletion(throwable)));
         this.playerData.setSeraphTags(AsyncStates.fromResult(result));
      } else {
         Object result = KotlinInterop.constructResult(value);
         this.playerData.setSeraphTags(AsyncStates.fromResult(result));
      }
      return Unit.INSTANCE;
   }
}
