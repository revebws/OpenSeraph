package si.seraph.mod.plugin;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;

import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.mozilla.javascript.BaseFunction;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.Scriptable;

public final class SubcommandTabCompleteFunction extends BaseFunction {
   final Scriptable scriptable;

   SubcommandTabCompleteFunction(Scriptable scriptable) {
      this.scriptable = scriptable;
   }

   @Override
   public Object call(Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
      Object argument = ArraysKt.getOrNull(args, 0);
      Scriptable scriptable = argument instanceof Scriptable ? (Scriptable)argument : null;
      if (scriptable == null) {
         return cx.newArray(scope, new Object[0]);
      } else {
         Scriptable argsArray = scriptable;
         Object lookup = argsArray.get("length", argsArray);
         int argCount = (lookup instanceof Number ? (Number)lookup : null) != null ? (lookup instanceof Number ? (Number)lookup : null).intValue() : 0;
         lookup = this.scriptable.getIds();
         Object[] ids = (Object[])lookup;
         ArrayList subcommandNames = new ArrayList(((Object[])lookup).length);
         int i = 0;

         for (int k = ((Object[])lookup).length; i < k; i++) {
            Object id = ids[i];
            subcommandNames.add(id.toString());
         }

         argument = subcommandNames;
         if (argCount <= 1) {
            lookup = argCount == 1 ? argsArray.get(0, argsArray).toString() : "";
            Iterable iterable = (Iterable)argument;
            ArrayList prefixMatches = new ArrayList();

            for (Object candidate : iterable) {
               String candidateName = (String)candidate;
               if (StringsKt.startsWith(candidateName, (String)lookup, true)) {
                  prefixMatches.add(candidate);
               }
            }

            List matches = prefixMatches;
            Iterable matchesIterable = matches;
            ArrayList jsMatches = new ArrayList(CollectionsKt.collectionSizeOrDefault(matchesIterable, 10));

            for (Object match : matchesIterable) {
               String matchName = (String)match;
               jsMatches.add(Context.javaToJS(matchName, scope));
            }

            List completions = jsMatches;
            Collection completionCollection = completions;
            return cx.newArray(scope, completionCollection.toArray(new Object[0]));
         } else {
            lookup = argsArray.get(0, argsArray).toString().toLowerCase(Locale.ROOT);
            Object subcommand = this.scriptable.get((String)lookup, this.scriptable);
            scriptable = subcommand instanceof Scriptable ? (Scriptable)subcommand : null;
            Object tabCompleteProperty;
            if ((subcommand instanceof Scriptable ? (Scriptable)subcommand : null) != null) {
               Intrinsics.checkNotNull(subcommand, "null cannot be cast to non-null type org.mozilla.javascript.Scriptable");
               tabCompleteProperty = scriptable.get("tabComplete", (Scriptable)subcommand);
            } else {
               tabCompleteProperty = null;
            }
            Function tabCompleteOrNull = tabCompleteProperty instanceof Function ? (Function)tabCompleteProperty : null;
            if (tabCompleteOrNull == null) {
               return cx.newArray(scope, new Object[0]);
            } else {
               Function tabCompleteFunction = tabCompleteOrNull;
               subcommandNames = new ArrayList();

               for (int l = 1; l < argCount; l++) {
                  subcommandNames.add(argsArray.get(l, argsArray));
               }

               tabCompleteProperty = cx.newArray(scope, subcommandNames.toArray());
               Scriptable[] scriptables = new Scriptable[]{(Scriptable)tabCompleteProperty};
               return tabCompleteFunction.call(cx, scope, scope, scriptables);
            }
         }
      }
   }
}
