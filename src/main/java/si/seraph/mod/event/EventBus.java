package si.seraph.mod.event;

import java.lang.reflect.Method;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.event.error.EventExceptionHandler;
import si.seraph.mod.event.error.LoggingExceptionHandler;
import si.seraph.mod.event.invoke.EventInvoker;
import si.seraph.mod.event.invoke.InvokerFactory;
import si.seraph.mod.event.invoke.LambdaInvokerFactory;
import si.seraph.mod.util.KotlinDefaults;

public final class EventBus {
   @NotNull
   private final EventInvoker invoker;
   @NotNull
   private final EventExceptionHandler exceptionHandler;
   private final boolean threadSafe;
   @NotNull
   private final AbstractMap<Class<?>, List<EventListener>> abstractMap;

   public EventBus(@NotNull EventInvoker invoker, @NotNull EventExceptionHandler exceptionHandler, boolean threadSafe) {
      this.invoker = invoker;
      this.exceptionHandler = exceptionHandler;
      this.threadSafe = threadSafe;
      this.abstractMap = this.threadSafe ? new ConcurrentHashMap<>() : (AbstractMap)new HashMap<>();
   }

   public EventBus(
      EventInvoker eventInvoker, EventExceptionHandler eventExceptionHandler, boolean threadSafe, int mask, DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(
         ((mask & 1) != 0) ? new LambdaInvokerFactory() : eventInvoker,
         ((mask & 2) != 0) ? LoggingExceptionHandler.INSTANCE : eventExceptionHandler,
         ((mask & 4) != 0 || threadSafe)
      );
   }

   public final void register(@NotNull Object listener) {
      Method[] methods = listener.getClass().getDeclaredMethods();
      int i = 0;

      for (int j = methods.length; i < j; i++) {
         Method method = methods[i];
         Subscribe annotation = method.getAnnotation(Subscribe.class);
         if (annotation != null) {
            Subscribe subscribe = annotation;
            Class parameterType = ArraysKt.singleOrNull(method.getParameterTypes());
            if (parameterType == null) {
               throw new IllegalArgumentException("Subscribed method must only have one parameter.");
            }

            Class eventClass = parameterType;
            if (!Event.class.isAssignableFrom(eventClass)) {
               throw new IllegalArgumentException("Cannot subscribe method to an object that is not an instance of Event");
            }

            InvokerFactory invokerFactory = this.invoker.createInvoker(listener, method, eventClass);
            ReflectiveListener reflectiveListener = new ReflectiveListener(listener, subscribe.priority(), invokerFactory);
            this.addListener(eventClass, reflectiveListener);
         }
      }
   }

   public final void unregister(@NotNull Object listener) {
      for (Object entry : this.abstractMap.values()) {
         List listenerList = (List)entry;
         Function1 belongsToListener = it -> {
            return it instanceof ReflectiveListener && Intrinsics.areEqual(((ReflectiveListener)it).getTarget(), listener);
         };
         listenerList.removeIf(candidate -> (Boolean)belongsToListener.invoke(candidate));
      }
   }

   @NotNull
   public final <T extends Event> Function0<Unit> subscribe(@NotNull Class<T> cl, int priority, @NotNull Function1<? super T, Unit> cb) {
      if ((cl.getModifiers() & 1536) != 0) {
         throw new IllegalArgumentException("Cannot subscribe method to a polymorphic class.");
      } else {
         Function1 callback = (Function1)TypeIntrinsics.beforeCheckcastToFunctionOfArity(cb, 1);
         InvokerFactory invokerFactory = new CallbackInvoker(callback);
         CallbackListener callbackListener = new CallbackListener(priority, invokerFactory);
         this.addListener(cl, callbackListener);
         return () -> {
            List listeners = this.abstractMap.get(cl);
            if (listeners != null) {
               listeners.remove(callbackListener);
            }

            return Unit.INSTANCE;
         };
      }
   }

   public final <T extends Event> Function0<Unit> subscribe(int priority, Function1<? super T, Unit> cb) {
      Intrinsics.reifiedOperationMarker(4, "T");
      return this.subscribe((Class)Event.class, priority, (Function1)cb);
   }

   public final void post(@NotNull Event event) {
      List listeners = this.abstractMap.get(event.getClass());
      if (listeners != null) {
         for (EventListener eventListener : (Iterable<EventListener>)listeners) {
            try {
               if (event.isStopped()) {
                  break;
               }

               eventListener.getInvokerFactory().invoke(event);
            } catch (Exception exception) {
               this.exceptionHandler.handle(exception, event);
            }
         }
      }
   }

   private final void addListener(Class<?> eventClass, EventListener eventListener) {
      AbstractMap abstractMap = this.abstractMap;
      Function1 createList = eventType -> {
         return this.threadSafe ? new CopyOnWriteArrayList() : new ArrayList();
      };
      List ifAbsent = (List)abstractMap.computeIfAbsent(eventClass, key -> (List)createList.invoke(key));
      if (this.threadSafe) {
         synchronized (ifAbsent) {
            this.insertByPriority(ifAbsent, eventListener);
         }
      } else {
         this.insertByPriority(ifAbsent, eventListener);
      }
   }

   private final void insertByPriority(List<EventListener> listeners, EventListener eventListener) {
      if (listeners.isEmpty()) {
         listeners.add(eventListener);
      } else {
         int index = KotlinDefaults.binarySearch(listeners, eventListener, new EventBusComparator(), 0, 0, 12, null);
         if (index < 0) {
            index = -(index + 1);
         }

         listeners.add(index, eventListener);
      }
   }

   public EventBus() {
      this(null, null, false, 7, null);
   }
}
