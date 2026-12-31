package si.seraph.mod.plugin.engine;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

final class FulfilledRejectReference extends FunctionReferenceImpl implements Function1 {
   FulfilledRejectReference(Object promise) {
      super(1, promise, PluginPromise.class, "reject", "reject(Ljava/lang/Object;)V", 0);
   }

   public final Unit invoke(Object reason) {
      ((PluginPromise)this.receiver).reject(reason);
      return Unit.INSTANCE;
   }
}
