package si.seraph.mod.plugin.engine;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

final class RejectedResolveReference extends FunctionReferenceImpl implements Function1 {
   RejectedResolveReference(Object promise) {
      super(1, promise, PluginPromise.class, "resolve", "resolve(Ljava/lang/Object;)V", 0);
   }

   public final Unit invoke(Object resolution) {
      ((PluginPromise)this.receiver).resolve(resolution);
      return Unit.INSTANCE;
   }
}
