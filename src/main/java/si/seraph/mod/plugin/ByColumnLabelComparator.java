package si.seraph.mod.plugin;

import java.util.Comparator;

import kotlin.comparisons.ComparisonsKt;

public final class ByColumnLabelComparator implements Comparator {
   @Override
   public final int compare(Object first, Object second) {
      PluginOverlayColumn pluginOverlayColumn = (PluginOverlayColumn)first;
      Comparable label = pluginOverlayColumn.getLabel();
      pluginOverlayColumn = (PluginOverlayColumn)second;
      Comparable firstLabel = label;
      return ComparisonsKt.compareValues(firstLabel, pluginOverlayColumn.getLabel());
   }
}
