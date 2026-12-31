package si.seraph.mod.plugin;

import kotlin.jvm.internal.Intrinsics;
import org.mozilla.javascript.BaseFunction;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.Scriptable;

public final class CronFunction extends BaseFunction {
   final PluginTimerApi pluginTimerApi;

   CronFunction(PluginTimerApi pluginTimerApi) {
      this.pluginTimerApi = pluginTimerApi;
   }

   @Override
   public Object call(Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
      if (args.length >= 2 && args[1] instanceof Function) {
         PluginTimerApi pluginTimerApi = this.pluginTimerApi;
         String expression = Context.toString(args[0]);
         Object fn = args[1];
         Intrinsics.checkNotNull(args[1], "null cannot be cast to non-null type org.mozilla.javascript.Function");
         return pluginTimerApi.cron(expression, (Function)fn);
      } else {
         return Context.getUndefinedValue();
      }
   }
}
