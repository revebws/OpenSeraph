package si.seraph.mod.event;

import org.jetbrains.annotations.NotNull;

import si.seraph.mod.event.invoke.InvokerFactory;

public final class ReflectiveListener extends EventListener {
   @NotNull
   private final Object target;

   public ReflectiveListener(@NotNull Object target, int priority, @NotNull InvokerFactory invoker) {
      super(priority, invoker, null);
      this.target = target;
   }

   @NotNull
   public final Object getTarget() {
      return this.target;
   }
}
