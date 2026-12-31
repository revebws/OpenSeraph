package si.seraph.mod.plugin.engine;

import java.util.concurrent.Executor;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.mozilla.javascript.Scriptable;

import si.seraph.mod.util.ChatUtil;

public final class PromiseSupport {
   private PromiseSupport() {
   }

   @NotNull
   public final PluginPromise resolved(@NotNull Scriptable scope, @Nullable Object resolution, @NotNull Executor executor) {
      PluginPromise pluginPromise = new PluginPromise(scope, executor);
      pluginPromise.resolve(resolution);
      return pluginPromise;
   }

   public static PluginPromise resolved(PromiseSupport promiseSupport, Scriptable scriptable, Object resolution, Executor executor, int mask, Object unused) {
      if ((mask & 4) != 0) {
         executor = runnable -> ChatUtil.getMinecraft().addScheduledTask(runnable);
      }

      return promiseSupport.resolved(scriptable, resolution, executor);
   }

   @NotNull
   public final PluginPromise rejected(@NotNull Scriptable scope, @Nullable Object reason, @NotNull Executor executor) {
      PluginPromise pluginPromise = new PluginPromise(scope, executor);
      pluginPromise.reject(reason);
      return pluginPromise;
   }

   public static PluginPromise rejected(PromiseSupport promiseSupport, Scriptable scriptable, Object reason, Executor executor, int mask, Object unused) {
      if ((mask & 4) != 0) {
         executor = runnable -> ChatUtil.getMinecraft().addScheduledTask(runnable);
      }

      return promiseSupport.rejected(scriptable, reason, executor);
   }

   public PromiseSupport(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
