package si.seraph.mod.event.invoke;

import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodType;
import java.lang.reflect.Method;

import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import lombok.SneakyThrows;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.event.Event;
import si.seraph.mod.util.KotlinInterop;

public final class LambdaInvokerFactory implements EventInvoker {
   @NotNull
   private final Function1<Class<?>, Lookup> callback;

   public LambdaInvokerFactory() {
      Object result;
      try {
         result = KotlinInterop.constructResult(JavaVersionLookup.JAVA_9.createLookupFactory());
      } catch (Throwable throwable) {
         result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
      }

      LambdaInvokerFactory lambdaInvokerFactory = this;
      Object callback;
      if (KotlinInterop.exceptionOrNullResult(result) == null) {
         callback = result;
      } else {
         callback = JavaVersionLookup.JAVA_8.createLookupFactory();
         lambdaInvokerFactory = this;
      }

      this.callback = (Function1<Class<?>, Lookup>)callback;
   }

   @NotNull
   @Override
   @SneakyThrows
   public InvokerFactory createInvoker(@NotNull Object listener, @NotNull Method method, @NotNull Class<?> eventClass) {
      method.setAccessible(true);
      Lookup lookup = this.callback.invoke(listener.getClass());
      CallSite callSite = LambdaMetafactory.metafactory(
         lookup,
         "invoke",
         MethodType.methodType(InvokerFactory.class, listener.getClass()),
         MethodType.methodType(void.class, Event.class),
         lookup.unreflect(method),
         MethodType.methodType(void.class, eventClass)
      );
      MethodHandle methodHandle = callSite.getTarget();
      return (InvokerFactory)methodHandle.bindTo(listener).invokeExact();
   }
}
