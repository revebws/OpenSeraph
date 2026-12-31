package si.seraph.mod.api;

import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

import si.seraph.mod.util.FutureUtil;
import si.seraph.mod.util.KotlinInterop;

public final class EvictFailedFetchCallback implements Function2 {
   final Pair cacheKey;

   public EvictFailedFetchCallback(Pair cacheKey) {
      this.cacheKey = cacheKey;
   }

   public final void invoke(Object value, Throwable throwable) {
      if (throwable != null) {
         Object result = KotlinInterop.constructResult(ResultKt.createFailure(FutureUtil.unwrapCompletion(throwable)));
         if (KotlinInterop.isFailureResult(result)) {
            PlayerCache.getCachedRequests().remove(this.cacheKey);
         }
      } else {
         Object result = KotlinInterop.constructResult(value);
         if (KotlinInterop.isFailureResult(result)) {
            PlayerCache.getCachedRequests().remove(this.cacheKey);
         }
      }
   }

   @Override
   public Object invoke(Object value, Object throwable) {
      this.invoke(value, (Throwable)throwable);
      return Unit.INSTANCE;
   }
}
