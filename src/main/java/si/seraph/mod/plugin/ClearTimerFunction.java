package si.seraph.mod.plugin;

import kotlin.collections.ArraysKt;
import org.mozilla.javascript.BaseFunction;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Scriptable;

public final class ClearTimerFunction extends BaseFunction {
   final PluginTimerApi pluginTimerApi;

   ClearTimerFunction(PluginTimerApi pluginTimerApi) {
      this.pluginTimerApi = pluginTimerApi;
   }

   @Override
   public Object call(Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
      Object idValue = ArraysKt.getOrNull(args, 0);
      Number idNumber = idValue instanceof Number ? (Number)idValue : null;
      if (idNumber != null) {
         int timerId = idNumber.intValue();
         return this.pluginTimerApi.clear(timerId);
      } else {
         return false;
      }
   }
}
