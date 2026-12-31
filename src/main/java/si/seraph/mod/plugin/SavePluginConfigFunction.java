package si.seraph.mod.plugin;

import org.mozilla.javascript.BaseFunction;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Scriptable;

public final class SavePluginConfigFunction extends BaseFunction {
   final PluginModule pluginModule;

   SavePluginConfigFunction(PluginModule pluginModule) {
      this.pluginModule = pluginModule;
   }

   @Override
   public Object call(Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
      PluginMetadata foundMetadata = (PluginMetadata)PluginManager.access$getPluginConfigs$p().get(this.pluginModule.getModuleName());
      if (foundMetadata == null) {
         return Context.getUndefinedValue();
      } else {
         PluginMetadata pluginMetadata = foundMetadata;
         PluginManager.access$persistPluginConfig(PluginManager.INSTANCE, pluginMetadata);
         return Context.getUndefinedValue();
      }
   }
}
