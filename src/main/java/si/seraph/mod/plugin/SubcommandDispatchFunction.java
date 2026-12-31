package si.seraph.mod.plugin;

import java.util.ArrayList;
import java.util.Locale;

import kotlin.collections.ArraysKt;
import org.mozilla.javascript.BaseFunction;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.Scriptable;

public final class SubcommandDispatchFunction extends BaseFunction {
   final PluginClientEventsApi pluginClientEventsApi;
   final String commandName;
   final Object subcommands;

   SubcommandDispatchFunction(PluginClientEventsApi pluginClientEventsApi, String commandName, Object subcommands) {
      this.pluginClientEventsApi = pluginClientEventsApi;
      this.commandName = commandName;
      this.subcommands = subcommands;
   }

   @Override
   public Object call(Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
      Object argument = ArraysKt.getOrNull(args, 0);
      Scriptable argsArrayOrNull = argument instanceof Scriptable ? (Scriptable)argument : null;
      if (argsArrayOrNull == null) {
         return null;
      } else {
         Scriptable scriptable = argsArrayOrNull;
         Object property = scriptable.get("length", scriptable);
         Number lengthOrNull = property instanceof Number ? (Number)property : null;
         if (lengthOrNull == null) {
            return null;
         } else {
            Number length = lengthOrNull;
            if (length.intValue() == 0) {
               PluginClientEventsApi.access$displayHelpMenu(this.pluginClientEventsApi, this.commandName, (Scriptable)this.subcommands);
               return null;
            } else {
               argument = scriptable.get(0, scriptable).toString().toLowerCase(Locale.ROOT);
               property = ((Scriptable)this.subcommands).get((String)argument, (Scriptable)this.subcommands);
               if (property instanceof Function) {
                  ArrayList remainingArgs = new ArrayList();
                  int i = 1;

                  for (int j = length.intValue(); i < j; i++) {
                     remainingArgs.add(scriptable.get(i, scriptable));
                  }

                  Scriptable remainingArgsArray = cx.newArray(scope, remainingArgs.toArray());
                  Function subcommandFunction = (Function)property;
                  Scriptable thisScope = (Scriptable)this.subcommands;
                  Scriptable[] scriptables = new Scriptable[]{remainingArgsArray};
                  subcommandFunction.call(cx, scope, thisScope, scriptables);
               } else {
                  PluginClientEventsApi.access$displayHelpMenu(this.pluginClientEventsApi, this.commandName, (Scriptable)this.subcommands);
               }

               return null;
            }
         }
      }
   }
}
