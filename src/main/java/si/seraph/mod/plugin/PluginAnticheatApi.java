package si.seraph.mod.plugin;

import kotlin.jvm.JvmOverloads;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.Scriptable;

public final class PluginAnticheatApi {
   @NotNull
   private final Scriptable scope;
   @NotNull
   private final PluginModule pluginContext;

   public PluginAnticheatApi(@NotNull Scriptable scope, @NotNull PluginModule pluginContext) {
      this.scope = scope;
      this.pluginContext = pluginContext;
   }

   private final boolean hasAnticheatPermission() {
      return PluginContext.INSTANCE.isAllowed(this.pluginContext.getModuleName(), "anticheat");
   }

   @JvmOverloads
   public final void registerCheck(@NotNull String name, @NotNull Function tickFn, @Nullable String friendlyName, @Nullable String blacklistCode) {
      if (this.hasAnticheatPermission()) {
         PluginAnticheatRegistry pluginAnticheatRegistry = PluginAnticheatRegistry.INSTANCE;
         String moduleName = this.pluginContext.getModuleName();
         String userFriendlyName = friendlyName;
         if (friendlyName == null) {
            userFriendlyName = name;
         }

         pluginAnticheatRegistry.register(moduleName, name, userFriendlyName, blacklistCode, this.scope, tickFn);
      }
   }

   public static void registerCheck$default(
      PluginAnticheatApi pluginAnticheatApi, String name, Function callback, String friendlyName, String blacklistCode, int mask, Object unused
   ) {
      if ((mask & 4) != 0) {
         friendlyName = null;
      }

      if ((mask & 8) != 0) {
         blacklistCode = null;
      }

      pluginAnticheatApi.registerCheck(name, callback, friendlyName, blacklistCode);
   }

   public final void unregisterCheck(@NotNull String name) {
      PluginAnticheatRegistry.INSTANCE.unregister(this.pluginContext.getModuleName(), name);
   }

   public final void onFlag(@NotNull Function fn) {
      if (this.hasAnticheatPermission()) {
         PluginManager.INSTANCE.addListener("anticheatFlag", this.pluginContext, this.scope, fn);
      }
   }

   @JvmOverloads
   public final void registerCheck(@NotNull String name, @NotNull Function tickFn, @Nullable String friendlyName) {
      registerCheck$default(this, name, tickFn, friendlyName, null, 8, null);
   }

   @JvmOverloads
   public final void registerCheck(@NotNull String name, @NotNull Function tickFn) {
      registerCheck$default(this, name, tickFn, null, null, 12, null);
   }
}
