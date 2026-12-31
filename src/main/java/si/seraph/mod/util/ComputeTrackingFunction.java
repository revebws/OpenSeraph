package si.seraph.mod.util;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref.BooleanRef;

public final class ComputeTrackingFunction implements Function1 {
   final BooleanRef booleanRef;
   final Function0 callback;

   public ComputeTrackingFunction(BooleanRef booleanRef, Function0 callback) {
      this.booleanRef = booleanRef;
      this.callback = callback;
   }

   @Override
   public final Object invoke(Object key) {
      this.booleanRef.element = true;
      return this.callback.invoke();
   }
}
