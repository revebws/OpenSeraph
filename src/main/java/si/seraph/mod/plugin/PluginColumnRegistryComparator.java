package si.seraph.mod.plugin;

import java.util.Comparator;
import java.util.Map.Entry;

import kotlin.comparisons.ComparisonsKt;

public final class PluginColumnRegistryComparator implements Comparator {
   @Override
   public final int compare(Object first, Object second) {
      Entry entry = (Entry)first;
      String firstKey = (String)entry.getKey();
      entry = (Entry)second;
      String leftKey = firstKey;
      return ComparisonsKt.compareValues(leftKey, (String)entry.getKey());
   }
}
