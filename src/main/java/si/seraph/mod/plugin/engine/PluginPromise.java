package si.seraph.mod.plugin.engine;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.JavaScriptException;
import org.mozilla.javascript.Scriptable;

import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.plugin.PluginRuntime;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.KotlinInterop;

public final class PluginPromise {
   @NotNull
   public static final PromiseSupport promiseSupport = new PromiseSupport(null);
   @NotNull
   private final Scriptable scope;
   @NotNull
   private final Executor executor;
   @NotNull
   private volatile PromiseState promiseState;
   @Nullable
   private volatile Object settledValue;
   @NotNull
   private final AtomicBoolean isSettled;
   @NotNull
   private final CopyOnWriteArrayList<Pair<Function1<Object, Unit>, Function1<Object, Unit>>> handlers;

   public PluginPromise(@NotNull Scriptable scope, @NotNull Executor executor) {
      this.scope = scope;
      this.executor = executor;
      this.promiseState = PromiseState.PENDING;
      this.isSettled = new AtomicBoolean(false);
      this.handlers = new CopyOnWriteArrayList<>();
   }

   public PluginPromise(Scriptable scriptable, Executor executor, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(scriptable, ((mask & 2) != 0) ? runnable -> ChatUtil.getMinecraft().addScheduledTask(runnable) : executor);
   }

   public final void resolve(@Nullable Object resolution) {
      if (this.isSettled.compareAndSet(false, true)) {
         this.promiseState = PromiseState.FULFILLED;
         this.settledValue = resolution;
         this.flushHandlers();
      }
   }

   public final void reject(@Nullable Object reason) {
      if (this.isSettled.compareAndSet(false, true)) {
         this.promiseState = PromiseState.REJECTED;
         this.settledValue = reason;
         this.flushHandlers();
      }
   }

   private final void addHandlers(Function1<Object, Unit> callback, Function1<Object, Unit> onRejected) {
      this.handlers.add(TuplesKt.to(callback, onRejected));
      if (this.isSettled.get()) {
         this.flushHandlers();
      }
   }

   private final void flushHandlers() {
      List pending = CollectionsKt.toList(this.handlers);
      if (!pending.isEmpty()) {
         this.handlers.removeAll(pending);
         this.executor.execute(() -> {
            for (Pair handler : (Iterable<Pair>)pending) {
               Function1 fulfilledHandler = (Function1)handler.component1();
               Function1 rejectedHandler = (Function1)handler.component2();
               PluginPromise pluginPromise = this;

               Object result;
               try {
                  switch (PluginPromiseSwitchMap.ordinalMap[pluginPromise.promiseState.ordinal()]) {
                     case 1:
                        fulfilledHandler.invoke(pluginPromise.settledValue);
                        break;
                     case 2:
                        rejectedHandler.invoke(pluginPromise.settledValue);
                     case 3:
                        break;
                     default:
                        throw new NoWhenBranchMatchedException();
                  }

                  result = KotlinInterop.constructResult(Unit.INSTANCE);
               } catch (Throwable throwable) {
                  result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
               }

               Throwable handlerError = KotlinInterop.exceptionOrNullResult(result);
               if (handlerError != null) {
                  SeraphInitializer.getLogger().error("Error in plugin promise handler", handlerError);
               }
            }

            PluginRuntime.getContextFactory().call(context -> {
               MicrotaskPump.INSTANCE.pump(context, this.scope);
               return Unit.INSTANCE;
            });
         });
      }
   }

   public final void subscribe(@NotNull Function1<Object, Unit> onFulfilled, @NotNull Function1<Object, Unit> onRejected) {
      this.addHandlers(onFulfilled, onRejected);
   }

   @JvmOverloads
   @NotNull
   public final PluginPromise then(@Nullable Object onFulfilled, @Nullable Object onRejected) {
      Function fulfilledFunction = onFulfilled instanceof Function ? (Function)onFulfilled : null;
      Function rejectedFunction = onRejected instanceof Function ? (Function)onRejected : null;
      PluginPromise pluginPromise = new PluginPromise(this.scope, this.executor);
      this.addHandlers(fulfilledValue -> {
         if (fulfilledFunction != null) {
            PluginRuntime.getContextFactory().call(context -> {
               PluginPromise parentPromise = this;

               Object result;
               try {
                  Scriptable scriptable = parentPromise.scope;
                  Scriptable scope = parentPromise.scope;
                  Object[] args = new Object[]{fulfilledValue};
                  result = KotlinInterop.constructResult(fulfilledFunction.call(context, scriptable, scope, args));
               } catch (Throwable throwable) {
                  result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
               }

               if (KotlinInterop.isSuccessResult(result)) {
                  if (result instanceof PluginPromise) {
                     ((PluginPromise)result).subscribe(new FulfilledResolveReference(pluginPromise), new FulfilledRejectReference(pluginPromise));
                  } else {
                     pluginPromise.resolve(result);
                  }
               }

               Throwable callbackError = KotlinInterop.exceptionOrNullResult(result);
               if (callbackError != null) {
                  pluginPromise.reject(this.toRejectionReason(callbackError));
               }

               return Unit.INSTANCE;
            });
         } else {
            pluginPromise.resolve(fulfilledValue);
         }

         return Unit.INSTANCE;
      }, rejectionReason -> {
         if (rejectedFunction != null) {
            PluginRuntime.getContextFactory().call(context -> {
               PluginPromise parentPromise = this;

               Object result;
               try {
                  Scriptable scriptable = parentPromise.scope;
                  Scriptable scope = parentPromise.scope;
                  Object[] args = new Object[]{rejectionReason};
                  result = KotlinInterop.constructResult(rejectedFunction.call(context, scriptable, scope, args));
               } catch (Throwable throwable) {
                  result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
               }

               if (KotlinInterop.isSuccessResult(result)) {
                  if (result instanceof PluginPromise) {
                     ((PluginPromise)result).subscribe(new RejectedResolveReference(pluginPromise), new RejectedRejectReference(pluginPromise));
                  } else {
                     pluginPromise.resolve(result);
                  }
               }

               Throwable callbackError = KotlinInterop.exceptionOrNullResult(result);
               if (callbackError != null) {
                  pluginPromise.reject(this.toRejectionReason(callbackError));
               }

               return Unit.INSTANCE;
            });
         } else {
            pluginPromise.reject(rejectionReason);
         }

         return Unit.INSTANCE;
      });
      return pluginPromise;
   }

   public static PluginPromise then$default(PluginPromise pluginPromise, Object onFulfilled, Object onRejected, int mask, Object unused) {
      if ((mask & 1) != 0) {
         onFulfilled = null;
      }

      if ((mask & 2) != 0) {
         onRejected = null;
      }

      return pluginPromise.then(onFulfilled, onRejected);
   }

   @NotNull
   public final PluginPromise catchError(@Nullable Object onRejected) {
      return this.then(null, onRejected);
   }

   @NotNull
   public final PluginPromise onFinally(@Nullable Object onFinally) {
      Function callback = onFinally instanceof Function ? (Function)onFinally : null;
      PluginPromise pluginPromise = new PluginPromise(this.scope, this.executor);
      this.addHandlers(fulfilledValue -> {
         this.runFinallyCallback(callback);
         pluginPromise.resolve(fulfilledValue);
         return Unit.INSTANCE;
      }, rejectionReason -> {
         this.runFinallyCallback(callback);
         pluginPromise.reject(rejectionReason);
         return Unit.INSTANCE;
      });
      return pluginPromise;
   }

   private final void runFinallyCallback(Function callback) {
      if (callback != null) {
         PluginRuntime.getContextFactory().call(context -> {
            PluginPromise pluginPromise = this;

            Object value;
            try {
               value = KotlinInterop.constructResult(callback.call(context, pluginPromise.scope, pluginPromise.scope, new Object[0]));
            } catch (Throwable throwable) {
               value = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
            }

            return KotlinInterop.boxResult(value);
         });
      }
   }

   private final Object toRejectionReason(Throwable throwable) {
      JavaScriptException javaScriptException = throwable instanceof JavaScriptException ? (JavaScriptException)throwable : null;
      if (javaScriptException != null) {
         Object thrownValue = javaScriptException.getValue();
         if (thrownValue != null) {
            return thrownValue;
         }
      }

      return throwable;
   }

   @JvmOverloads
   @NotNull
   public final PluginPromise then(@Nullable Object onFulfilled) {
      return then$default(this, onFulfilled, null, 2, null);
   }

   @JvmOverloads
   @NotNull
   public final PluginPromise getPluginPromise() {
      return then$default(this, null, null, 3, null);
   }
}
