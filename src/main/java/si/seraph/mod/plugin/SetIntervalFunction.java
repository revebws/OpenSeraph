package si.seraph.mod.plugin;

import kotlin.jvm.internal.Intrinsics;
import org.mozilla.javascript.BaseFunction;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.Scriptable;

public final class SetIntervalFunction extends BaseFunction {
   final PluginTimerApi pluginTimerApi;

   SetIntervalFunction(PluginTimerApi pluginTimerApi) {
      this.pluginTimerApi = pluginTimerApi;
   }

   @Override
   public Object call(Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
      if (args.length >= 2 && args[0] instanceof Function && args[1] instanceof Number) {
         PluginTimerApi pluginTimerApi = this.pluginTimerApi;
         Object fn = args[0];
         Intrinsics.checkNotNull(args[0], "null cannot be cast to non-null type org.mozilla.javascript.Function");
         fn = (Function)fn;
         Object delayValue = args[1];
         Intrinsics.checkNotNull(args[1], "null cannot be cast to non-null type kotlin.Number");
         return pluginTimerApi.setInterval((Function)fn, ((Number)delayValue).longValue());
      } else {
         return Context.getUndefinedValue();
      }
   }
}
