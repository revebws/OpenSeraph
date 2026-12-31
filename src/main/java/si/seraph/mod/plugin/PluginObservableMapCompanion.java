package si.seraph.mod.plugin;

import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.mozilla.javascript.Context;

public final class PluginObservableMapCompanion {

   private PluginObservableMapCompanion() {
   }

   @NotNull
   public final Object sanitise(@NotNull Object rawValue) {
      Object converted = Context.jsToJava(rawValue, Object.class);
      if (converted instanceof Map) {
         ConcurrentHashMap sanitisedMap = new ConcurrentHashMap();

         for (Entry entry : (Iterable<Entry>)((Map)converted).entrySet()) {
            Object entryKey = entry.getKey();
            Object entryValue = entry.getValue();
            if (entryKey != null && entryValue != null) {
               sanitisedMap.put(entryKey.toString(), this.sanitise(entryValue));
            }
         }

         return sanitisedMap;
      } else if (converted instanceof List) {
         Iterable iterable = (Iterable)converted;
         ArrayList sanitisedList = new ArrayList();

         for (Object element : iterable) {
            Object sanitisedElement = element != null ? PluginObservableMap.Companion.sanitise(element) : null;
            if (sanitisedElement != null) {
               Object nonNullElement = sanitisedElement;
               sanitisedList.add(nonNullElement);
            }
         }

         return sanitisedList;
      } else {
         return converted;
      }
   }

   public PluginObservableMapCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
