package si.seraph.mod.asm;

import java.util.EnumSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.Grouping;
import kotlin.jvm.functions.Function2;

import si.seraph.mod.platform.ClientType;

public final class ClientSetGrouping {
   private static final <T> Map<String, EnumSet<ClientType>> groupByTarget(
      Pair<String, ? extends T>[] pairs, Function2<? super EnumSet<ClientType>, ? super T, Unit> callback
   ) {
      Grouping grouping = new PairKeyGrouping(pairs);
      Grouping sourceGrouping = grouping;
      Map groups = new LinkedHashMap();
      Iterator iterator = grouping.sourceIterator();

      while (iterator.hasNext()) {
         Object element = iterator.next();
         Object key = sourceGrouping.keyOf(element);
         Object existing = groups.get(key);
         Object accumulator = existing == null && !groups.containsKey(key) ? EnumSet.noneOf(ClientType.class) : existing;
         Pair entry = (Pair)element;
         EnumSet enumSet = (EnumSet)accumulator;
         Object item = entry.component2();
         ((Function2)callback).invoke(enumSet, item);
         groups.put(key, enumSet);
      }

      return groups;
   }
}
