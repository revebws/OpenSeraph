package si.seraph.mod.plugin;

import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

public final class PluginWatchdog {
   @NotNull
   public static final PluginWatchdog INSTANCE = new PluginWatchdog();
   public static final long DISPATCH_BUDGET_MS = 2000L;
   @NotNull
   private static final ThreadLocal<Long> threadLocal = new ThreadLocal<>();
   @NotNull
   private static final ThreadLocal<String> currentPlugin = new ThreadLocal<>();
   @NotNull
   private static final ThreadLocal<Long> currentBudget = new ThreadLocal<>();

   private PluginWatchdog() {
   }

   public final <T> T guard(@NotNull String pluginName, long budgetMs, @NotNull Function0<? extends T> block) {
      Long previousDeadline = threadLocal.get();
      String previousPlugin = currentPlugin.get();
      Long previousLimit = currentBudget.get();
      threadLocal.set(System.currentTimeMillis() + budgetMs);
      currentPlugin.set(pluginName);
      currentBudget.set(budgetMs);

      Object blockResult;
      try {
         blockResult = block.invoke();
      } finally {
         threadLocal.set(previousDeadline);
         currentPlugin.set(previousPlugin);
         currentBudget.set(previousLimit);
      }

      return (T)blockResult;
   }

   public final void check() {
      Long deadline = threadLocal.get();
      if (deadline != null) {
         long deadlineMillis = deadline;
         if (System.currentTimeMillis() > deadlineMillis) {
            threadLocal.set(null);
            String runningPlugin = currentPlugin.get();
            if (runningPlugin == null) {
               runningPlugin = "unknown";
            }

            Long budget = currentBudget.get();
            long budgetMs = budget != null ? budget : 0L;
            String pluginName = runningPlugin;
            throw new PluginTimeoutError(pluginName, budgetMs);
         }
      }
   }
}
