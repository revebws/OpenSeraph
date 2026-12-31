package si.seraph.mod.plugin;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.Scriptable;

import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.plugin.engine.MicrotaskPump;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.KotlinInterop;

public final class PluginTimerApi {
   @NotNull
   private final Scriptable scope;
   @NotNull
   private final PluginModule pluginContext;
   @NotNull
   private final Executor dispatcher;
   @NotNull
   private final ConcurrentHashMap<Integer, ScheduledFuture<?>> scheduledTasks;
   @NotNull
   private final AtomicInteger nextTimerId;
   private volatile boolean isShutdown;

   public PluginTimerApi(@NotNull Scriptable scope, @NotNull PluginModule pluginContext, @NotNull Executor dispatcher) {
      this.scope = scope;
      this.pluginContext = pluginContext;
      this.dispatcher = dispatcher;
      this.scheduledTasks = new ConcurrentHashMap<>();
      this.nextTimerId = new AtomicInteger(1);
   }

   public PluginTimerApi(Scriptable scriptable, PluginModule pluginModule, Executor executor, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(scriptable, pluginModule, ((mask & 4) != 0) ? runnable -> ChatUtil.getMinecraft().addScheduledTask(runnable) : executor);
   }

   @NotNull
   public final String getOwner() {
      return this.pluginContext.getModuleName();
   }

   private final void runCallback(Function callback, String label) {
      if (!this.isShutdown) {
         this.dispatcher
            .execute(
               () -> {
                  if (!this.isShutdown && PluginContext.INSTANCE.isPluginEnabled(this.pluginContext.getModuleName())) {
                     PluginRuntime.getContextFactory()
                        .call(
                           context -> {
                              PluginTimerApi pluginTimerApi = this;

                              Object result;
                              try {
                                 result = KotlinInterop.constructResult(
                                    PluginWatchdog.INSTANCE
                                       .guard(
                                          pluginTimerApi.pluginContext.getModuleName(),
                                          2000L,
                                          () -> callback.call(context, pluginTimerApi.scope, pluginTimerApi.scope, new Object[0])
                                       )
                                 );
                              } catch (Throwable throwable) {
                                 result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
                              }

                              Throwable callbackError = KotlinInterop.exceptionOrNullResult(result);
                              if (callbackError != null) {
                                 SeraphInitializer.getLogger().error("Error in " + label + " callback", callbackError);
                              }

                              MicrotaskPump.INSTANCE.pump(context, this.scope);
                              return Unit.INSTANCE;
                           }
                        );
                  }
               }
            );
      }
   }

   private final void trackTask(int timerId, ScheduledFuture<?> scheduledFuture) {
      if (this.isShutdown) {
         scheduledFuture.cancel(false);
      } else {
         this.scheduledTasks.put(timerId, scheduledFuture);
      }
   }

   public final int setTimeout(@NotNull Function fn, long delayMs) {
      int andIncrement = this.nextTimerId.getAndIncrement();
      this.trackTask(andIncrement, PluginTimerExecutor.INSTANCE.getExecutor().schedule(() -> {
         this.scheduledTasks.remove(andIncrement);
         this.runCallback(fn, "setTimeout");
      }, RangesKt.coerceAtLeast(delayMs, 0L), TimeUnit.MILLISECONDS));
      return andIncrement;
   }

   public final int setInterval(@NotNull Function fn, long intervalMs) {
      int andIncrement = this.nextTimerId.getAndIncrement();
      long period = RangesKt.coerceAtLeast(intervalMs, 1L);
      this.trackTask(andIncrement, PluginTimerExecutor.INSTANCE.getExecutor().scheduleWithFixedDelay(() -> this.runCallback(fn, "setInterval"), period, period, TimeUnit.MILLISECONDS));
      return andIncrement;
   }

   public final int cron(@NotNull String expression, @NotNull Function fn) {
      CronExpression cronExpression = CronExpression.Companion.parse(expression);
      if (cronExpression == null) {
         SeraphInitializer.getLogger().warn("Plugin '" + this.pluginContext.getModuleName() + "' supplied the unreadable cron expression '" + expression + '\'');
         return -1;
      } else {
         int andIncrement = this.nextTimerId.getAndIncrement();
         this.scheduleNextCronRun(andIncrement, cronExpression, fn);
         return andIncrement;
      }
   }

   private final void scheduleNextCronRun(int timerId, CronExpression cronExpression, Function callback) {
      if (!this.isShutdown) {
         LocalDateTime localDateTime = LocalDateTime.now();
         LocalDateTime nextRun = cronExpression.nextAfter(localDateTime);
         if (nextRun == null) {
            SeraphInitializer.getLogger()
               .warn("Cron expression '" + cronExpression + "' from '" + this.pluginContext.getModuleName() + "' will never come round again");
         } else {
            long delayMillis = RangesKt.coerceAtLeast(Duration.between(localDateTime, nextRun).toMillis(), 1L);
            this.trackTask(timerId, PluginTimerExecutor.INSTANCE.getExecutor().schedule(() -> {
               this.runCallback(callback, "cron '" + cronExpression + '\'');
               this.scheduleNextCronRun(timerId, cronExpression, callback);
            }, delayMillis, TimeUnit.MILLISECONDS));
         }
      }
   }

   public final boolean clear(int timerId) {
      ScheduledFuture removedTask = this.scheduledTasks.remove(timerId);
      if (removedTask != null) {
         ScheduledFuture scheduledFuture = removedTask;
         scheduledFuture.cancel(false);
         removedTask = scheduledFuture;
      } else {
         removedTask = null;
      }

      return removedTask != null;
   }

   public final void clearAll() {
      for (Object task : this.scheduledTasks.values()) {
         ScheduledFuture scheduledFuture = (ScheduledFuture)task;
         scheduledFuture.cancel(false);
      }

      this.scheduledTasks.clear();
   }

   public final void shutdown() {
      this.isShutdown = true;
      this.clearAll();
   }
}
