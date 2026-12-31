package si.seraph.mod.plugin;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class PluginDependencySorter {
   @NotNull
   public static final PluginDependencySorter INSTANCE = new PluginDependencySorter();

   private PluginDependencySorter() {
   }

   @NotNull
   public final List<String> sort(
      @NotNull List<String> names, @NotNull Map<String, ? extends List<String>> dependencies, @NotNull Function1<? super List<String>, Unit> onCycle
   ) {
      Set nameSet = CollectionsKt.toSet(names);
      List sorted = new ArrayList();
      boolean unusedFlag = false;
      LinkedHashSet visiting = new LinkedHashSet();
      Set visited = new LinkedHashSet();

      for (Object element : names) {
         String name = (String)element;
         visit(visited, visiting, onCycle, dependencies, nameSet, sorted, name);
      }

      return sorted;
   }

   private static final void visit(
      Set<String> visited,
      LinkedHashSet<String> visiting,
      Function1<? super List<String>, Unit> callback,
      Map<String, ? extends List<String>> dependencies,
      Set<String> knownNames,
      List<String> sorted,
      String name
   ) {
      if (!visited.contains(name)) {
         if (!visiting.add(name)) {
            Iterable iterable = CollectionsKt.toList(visiting);
            boolean inCycle = false;
            ArrayList cyclePath = new ArrayList();

            for (Object element : iterable) {
               if (inCycle) {
                  cyclePath.add(element);
               } else {
                  String visitingName = (String)element;
                  if (Intrinsics.areEqual(visitingName, name)) {
                     cyclePath.add(element);
                     inCycle = true;
                  }
               }
            }

            ((Function1)callback).invoke(CollectionsKt.plus(cyclePath, name));
         } else {
            List requirements = (List)dependencies.get(name);
            if (requirements == null) {
               requirements = CollectionsKt.emptyList();
            }

            for (String dependency : (Iterable<String>)requirements) {
               if (knownNames.contains(dependency) && !Intrinsics.areEqual(dependency, name)) {
                  visit(visited, visiting, callback, dependencies, knownNames, sorted, dependency);
               }
            }

            visiting.remove(name);
            visited.add(name);
            sorted.add(name);
         }
      }
   }
}
