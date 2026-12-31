package si.seraph.mod.plugin;

import java.util.List;
import java.util.UUID;

import kotlin.jvm.JvmOverloads;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PluginColumnApi {
   @NotNull
   private final PluginModule pluginContext;

   public PluginColumnApi(@NotNull PluginModule pluginContext) {
      this.pluginContext = pluginContext;
   }

   private final boolean hasRenderPermission() {
      return PluginContext.INSTANCE.isAllowed(this.pluginContext.getModuleName(), "render");
   }

   public final boolean addColumn(@NotNull String label) {
      return this.hasRenderPermission() && PluginColumnRegistry.INSTANCE.add(this.pluginContext.getModuleName(), label);
   }

   public final boolean removeColumn(@NotNull String label) {
      return PluginColumnRegistry.INSTANCE.remove(this.pluginContext.getModuleName(), label);
   }

   @JvmOverloads
   public final boolean setColumn(@NotNull String label, @NotNull String nameOrId, @Nullable String text) {
      if (!this.hasRenderPermission()) {
         return false;
      } else {
         UUID playerId = PlayerIdResolver.resolvePlayerId(nameOrId);
         if (playerId == null) {
            return false;
         } else {
            UUID uUID = playerId;
            return PluginColumnRegistry.INSTANCE.set(this.pluginContext.getModuleName(), label, uUID, text);
         }
      }
   }

   public static boolean setColumn$default(PluginColumnApi pluginColumnApi, String label, String nameOrId, String text, int mask, Object unused) {
      if ((mask & 4) != 0) {
         text = null;
      }

      return pluginColumnApi.setColumn(label, nameOrId, text);
   }

   @Nullable
   public final String getColumn(@NotNull String label, @NotNull String nameOrId) {
      UUID playerId = PlayerIdResolver.resolvePlayerId(nameOrId);
      if (playerId == null) {
         return null;
      } else {
         UUID uUID = playerId;
         return PluginColumnRegistry.INSTANCE.get(this.pluginContext.getModuleName(), label, uUID);
      }
   }

   public final boolean clearColumn(@NotNull String label) {
      return PluginColumnRegistry.INSTANCE.clear(this.pluginContext.getModuleName(), label);
   }

   public final void clearColumns() {
      PluginColumnRegistry.INSTANCE.clear(this.pluginContext.getModuleName());
   }

   @NotNull
   public final List<String> columns() {
      return PluginColumnRegistry.INSTANCE.labels(this.pluginContext.getModuleName());
   }

   @JvmOverloads
   public final boolean setColumn(@NotNull String label, @NotNull String nameOrId) {
      return setColumn$default(this, label, nameOrId, null, 4, null);
   }
}
