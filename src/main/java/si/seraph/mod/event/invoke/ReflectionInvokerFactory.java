package si.seraph.mod.event.invoke;

import java.lang.reflect.Method;

import org.jetbrains.annotations.NotNull;

import si.seraph.mod.util.KotlinInterop;

public final class ReflectionInvokerFactory implements EventInvoker {
   @NotNull
   @Override
   public InvokerFactory createInvoker(@NotNull Object listener, @NotNull Method method, @NotNull Class<?> eventClass) {
      method.setAccessible(true);
      return event -> {
         Object[] arguments = new Object[]{event};
         KotlinInterop.unchecked(() -> method.invoke(listener, arguments));
      };
   }
}
