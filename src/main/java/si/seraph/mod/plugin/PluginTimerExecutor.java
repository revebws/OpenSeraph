package si.seraph.mod.plugin;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

import org.jetbrains.annotations.NotNull;

public final class PluginTimerExecutor {
   @NotNull
   public static final PluginTimerExecutor INSTANCE = new PluginTimerExecutor();
   @NotNull
   private static final ScheduledExecutorService executor = Executors.newScheduledThreadPool(2, runnable -> {
      Thread thread = new Thread(runnable, "seraph-plugin-timers");
      thread.setDaemon(true);
      return thread;
   });

   private PluginTimerExecutor() {
   }

   @NotNull
   public final ScheduledExecutorService getExecutor() {
      return executor;
   }
}
