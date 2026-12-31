package si.seraph.mod.plugin;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PluginLogger {
   @NotNull
   private final PluginModule pluginContext;
   private final Logger logger;

   public PluginLogger(@NotNull PluginModule pluginContext) {
      this.pluginContext = pluginContext;
      this.logger = LogManager.getLogger("SeraphPlugin");
   }

   private final String logPrefix() {
      return "[SeraphPlugin-" + this.pluginContext.getModuleName() + ']';
   }

   public final void log(@Nullable Object message) {
      this.logger.info(this.logPrefix() + ' ' + message);
   }

   public final void warn(@Nullable Object message) {
      this.logger.warn(this.logPrefix() + ' ' + message);
   }

   public final void error(@Nullable Object message) {
      this.logger.error(this.logPrefix() + ' ' + message);
   }

   public final void info(@Nullable Object message) {
      this.logger.info(this.logPrefix() + ' ' + message);
   }
}
