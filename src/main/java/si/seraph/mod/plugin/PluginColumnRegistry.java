package si.seraph.mod.plugin;

import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap.KeySetView;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.overlay.OverlayColumn;

public final class PluginColumnRegistry {
   @NotNull
   public static final PluginColumnRegistry INSTANCE = new PluginColumnRegistry();
   @NotNull
   private static final ConcurrentHashMap<String, ConcurrentHashMap<String, PluginOverlayColumn>> columnsByPlugin = new ConcurrentHashMap<>();

   private PluginColumnRegistry() {
   }

   public final boolean add(@NotNull String pluginName, @NotNull String label) {
      if (StringsKt.isBlank(label)) {
         return false;
      } else {
         ConcurrentMap pluginMap = columnsByPlugin;
         Object existingColumns = pluginMap.get(pluginName);
         if (existingColumns == null) {
            ConcurrentHashMap newColumns = new ConcurrentHashMap();
            existingColumns = pluginMap.putIfAbsent(pluginName, newColumns);
            if (existingColumns == null) {
               existingColumns = newColumns;
            }
         }

         ConcurrentHashMap columns = (ConcurrentHashMap)existingColumns;
         return columns.putIfAbsent(label, new PluginOverlayColumn(label)) == null;
      }
   }

   public final boolean remove(@NotNull String pluginName, @NotNull String label) {
      ConcurrentHashMap columns = columnsByPlugin.get(pluginName);
      return (columns != null ? (PluginOverlayColumn)columns.remove(label) : null) != null;
   }

   public final boolean set(@NotNull String pluginName, @NotNull String label, @NotNull UUID id, @Nullable String text) {
      ConcurrentHashMap columns = columnsByPlugin.get(pluginName);
      if (columns != null) {
         PluginOverlayColumn foundColumn = (PluginOverlayColumn)columns.get(label);
         if (foundColumn != null) {
            PluginOverlayColumn pluginOverlayColumn = foundColumn;
            CharSequence textSequence = text;
            if (textSequence == null || textSequence.length() == 0) {
               pluginOverlayColumn.getValuesByPlayer().remove(id);
            } else {
               pluginOverlayColumn.getValuesByPlayer().put(id, text);
            }

            return true;
         }
      }

      return false;
   }

   @Nullable
   public final String get(@NotNull String pluginName, @NotNull String label, @NotNull UUID id) {
      ConcurrentHashMap columns = columnsByPlugin.get(pluginName);
      if (columns != null) {
         PluginOverlayColumn pluginOverlayColumn = (PluginOverlayColumn)columns.get(label);
         if (pluginOverlayColumn != null) {
            columns = pluginOverlayColumn.getValuesByPlayer();
            if (columns != null) {
               return (String)columns.get(id);
            }
         }
      }

      return null;
   }

   public final boolean clear(@NotNull String pluginName, @NotNull String label) {
      ConcurrentHashMap columns = columnsByPlugin.get(pluginName);
      if (columns != null) {
         PluginOverlayColumn foundColumn = (PluginOverlayColumn)columns.get(label);
         if (foundColumn != null) {
            PluginOverlayColumn pluginOverlayColumn = foundColumn;
            pluginOverlayColumn.getValuesByPlayer().clear();
            return true;
         }
      }

      return false;
   }

   public final void clear(@NotNull String pluginName) {
      columnsByPlugin.remove(pluginName);
   }

   public final void clearAll() {
      columnsByPlugin.clear();
   }

   @NotNull
   public final List<String> labels(@NotNull String pluginName) {
      List sortedLabels;
      label16: {
         ConcurrentHashMap columns = columnsByPlugin.get(pluginName);
         if (columns != null) {
            KeySetView keySetView = columns.keySet();
            if (keySetView != null) {
               sortedLabels = CollectionsKt.sorted(keySetView);
               break label16;
            }
         }

         sortedLabels = null;
      }

      if (sortedLabels == null) {
         sortedLabels = CollectionsKt.emptyList();
      }

      return sortedLabels;
   }

   @NotNull
   public final List<OverlayColumn> active() {
      if (columnsByPlugin.isEmpty()) {
         return CollectionsKt.emptyList();
      } else {
         Iterable iterable = columnsByPlugin.entrySet();
         ArrayList enabledEntries = new ArrayList();

         for (Object candidate : iterable) {
            Entry candidateEntry = (Entry)candidate;
            if (!((Map)candidateEntry.getValue()).isEmpty() && PluginContext.INSTANCE.isPluginEnabled((String)candidateEntry.getKey())) {
               enabledEntries.add(candidate);
            }
         }

         iterable = enabledEntries;
         iterable = CollectionsKt.sortedWith(iterable, new PluginColumnRegistryComparator());
         enabledEntries = new ArrayList();

         for (Object element : iterable) {
            Entry entry1 = (Entry)element;
            Iterable pluginColumns = ((ConcurrentHashMap)entry1.getValue()).values();
            Iterable sortedColumns = CollectionsKt.sortedWith(pluginColumns, new ByColumnLabelComparator());
            CollectionsKt.addAll(enabledEntries, sortedColumns);
         }

         return enabledEntries;
      }
   }
}
