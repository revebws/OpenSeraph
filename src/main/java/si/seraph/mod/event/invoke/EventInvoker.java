package si.seraph.mod.event.invoke;

import java.lang.reflect.Method;

import org.jetbrains.annotations.NotNull;

public interface EventInvoker {
   @NotNull
   InvokerFactory createInvoker(@NotNull Object listener, @NotNull Method method, @NotNull Class<?> eventClass);
}
