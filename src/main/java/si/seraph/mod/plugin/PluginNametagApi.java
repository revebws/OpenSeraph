package si.seraph.mod.plugin;

import java.util.UUID;

import kotlin.jvm.JvmOverloads;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PluginNametagApi {
   @NotNull
   private final PluginModule pluginContext;

   public PluginNametagApi(@NotNull PluginModule pluginContext) {
      this.pluginContext = pluginContext;
   }

   private final boolean canRender() {
      return PluginContext.INSTANCE.isAllowed(this.pluginContext.getModuleName(), "render");
   }

   @JvmOverloads
   public final boolean set(@NotNull String nameOrId, @Nullable String prefix, @Nullable String suffix) {
      if (!this.canRender()) {
         return false;
      } else {
         UUID playerId = PlayerIdResolver.resolvePlayerId(nameOrId);
         if (playerId == null) {
            return false;
         } else {
            UUID uUID = playerId;
            PluginNametagRegistry.INSTANCE.set(this.pluginContext.getModuleName(), uUID, prefix, suffix);
            return true;
         }
      }
   }

   public static boolean set$default(PluginNametagApi pluginNametagApi, String nameOrId, String prefix, String suffix, int mask, Object unused) {
      if ((mask & 2) != 0) {
         prefix = null;
      }

      if ((mask & 4) != 0) {
         suffix = null;
      }

      return pluginNametagApi.set(nameOrId, prefix, suffix);
   }

   public final boolean setPrefix(@NotNull String nameOrId, @Nullable String prefix) {
      return this.set(nameOrId, prefix, null);
   }

   public final boolean setSuffix(@NotNull String nameOrId, @Nullable String suffix) {
      return this.set(nameOrId, null, suffix);
   }

   public final boolean clear(@NotNull String nameOrId) {
      UUID playerId = PlayerIdResolver.resolvePlayerId(nameOrId);
      if (playerId == null) {
         return false;
      } else {
         UUID uUID = playerId;
         PluginNametagRegistry.INSTANCE.clear(this.pluginContext.getModuleName(), uUID);
         return true;
      }
   }

   public final void clearAll() {
      PluginNametagRegistry.INSTANCE.clear(this.pluginContext.getModuleName());
   }

   @JvmOverloads
   public final boolean set(@NotNull String nameOrId, @Nullable String prefix) {
      return set$default(this, nameOrId, prefix, null, 4, null);
   }

   @JvmOverloads
   public final boolean set(@NotNull String nameOrId) {
      return set$default(this, nameOrId, null, null, 6, null);
   }
}
