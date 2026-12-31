package si.seraph.mod.plugin;

import org.jetbrains.annotations.NotNull;

public final class PluginTimeoutError extends Error {
   public PluginTimeoutError(@NotNull String pluginName, long timeoutMs) {
      super("Plugin '" + pluginName + "' ran for longer than " + timeoutMs + "ms and was stopped");
   }
}
