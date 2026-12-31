package si.seraph.mod.plugin;

import kotlin.collections.ArraysKt;
import org.mozilla.javascript.BaseFunction;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Scriptable;

import si.seraph.mod.plugin.engine.PluginModuleLoader;

public final class RequireFunction extends BaseFunction {
   final PluginModuleLoader pluginModuleLoader;

   RequireFunction(PluginModuleLoader pluginModuleLoader) {
      this.pluginModuleLoader = pluginModuleLoader;
   }

   @Override
   public Object call(Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
      Object specifierValue = ArraysKt.getOrNull(args, 0);
      if (specifierValue != null) {
         specifierValue = specifierValue.toString();
         if (specifierValue != null) {
            String specifier = (String)specifierValue;
            specifierValue = this.pluginModuleLoader.require(cx, specifier);
            if (specifierValue == null) {
               specifierValue = Context.getUndefinedValue();
            }

            return specifierValue;
         }
      }

      return Context.getUndefinedValue();
   }
}
