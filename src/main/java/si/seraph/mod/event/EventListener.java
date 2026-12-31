package si.seraph.mod.event;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.event.invoke.InvokerFactory;

abstract class EventListener {
   private final int priority;
   @NotNull
   private final InvokerFactory invokerFactory;

   private EventListener(int priority, InvokerFactory invokerFactory) {
      this.priority = priority;
      this.invokerFactory = invokerFactory;
   }

   public final int getPriority() {
      return this.priority;
   }

   @NotNull
   public final InvokerFactory getInvokerFactory() {
      return this.invokerFactory;
   }

   public EventListener(int priority, InvokerFactory invokerFactory, DefaultConstructorMarker defaultConstructorMarker) {
      this(priority, invokerFactory);
   }
}
