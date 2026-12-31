package si.seraph.mod.event;

import org.jetbrains.annotations.NotNull;

import si.seraph.mod.event.invoke.InvokerFactory;

public final class CallbackListener extends EventListener {

   public CallbackListener(int priority, @NotNull InvokerFactory invokerFactory) {
      super(priority, invokerFactory, null);
   }
}
