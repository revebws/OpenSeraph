package si.seraph.mod.util;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

public final class MainThreadCompletionCallback implements Function2 {
   final Function1 callback;

   public MainThreadCompletionCallback(Function1 callback) {
      this.callback = callback;
   }

   public final void invoke(Object value, Throwable throwable) {
      if (throwable != null) {
         this.callback.invoke(KotlinInterop.boxResult(KotlinInterop.constructResult(ResultKt.createFailure(FutureUtil.unwrapCompletion(throwable)))));
      } else {
         this.callback.invoke(KotlinInterop.boxResult(KotlinInterop.constructResult(value)));
      }
   }

   @Override
   public Object invoke(Object value, Object throwable) {
      this.invoke(value, (Throwable)throwable);
      return Unit.INSTANCE;
   }
}
