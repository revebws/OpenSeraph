package si.seraph.mod.plugin;

import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap.KeySetView;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PluginHudRegistry {
   @NotNull
   public static final PluginHudRegistry INSTANCE = new PluginHudRegistry();
   @NotNull
   private static final ConcurrentHashMap<String, ConcurrentHashMap<String, Waypoint>> waypointsByPlugin = new ConcurrentHashMap<>();
   private static volatile int anchorX = 4;
   private static volatile int anchorY = 4;

   private PluginHudRegistry() {
   }

   public final int getAnchorX() {
      return anchorX;
   }

   public final int getAnchorY() {
      return anchorY;
   }

   public final boolean set(@NotNull String pluginName, @NotNull String name, double x, double y, double z, int colour) {
      if (StringsKt.isBlank(name)) {
         return false;
      } else {
         ConcurrentMap pluginMap = waypointsByPlugin;
         Object existingWaypoints = pluginMap.get(pluginName);
         if (existingWaypoints == null) {
            ConcurrentHashMap newWaypoints = new ConcurrentHashMap();
            existingWaypoints = pluginMap.putIfAbsent(pluginName, newWaypoints);
            if (existingWaypoints == null) {
               existingWaypoints = newWaypoints;
            }
         }

         Map waypoints = (Map)existingWaypoints;
         Waypoint waypoint = new Waypoint(pluginName, name, x, y, z, colour);
         waypoints.put(name, waypoint);
         return true;
      }
   }

   public final boolean remove(@NotNull String pluginName, @NotNull String name) {
      ConcurrentHashMap waypoints = waypointsByPlugin.get(pluginName);
      return (waypoints != null ? (Waypoint)waypoints.remove(name) : null) != null;
   }

   @Nullable
   public final Waypoint get(@NotNull String pluginName, @NotNull String name) {
      ConcurrentHashMap waypoints = waypointsByPlugin.get(pluginName);
      return waypoints != null ? (Waypoint)waypoints.get(name) : null;
   }

   @NotNull
   public final List<String> names(@NotNull String pluginName) {
      List sortedNames;
      label16: {
         ConcurrentHashMap waypoints = waypointsByPlugin.get(pluginName);
         if (waypoints != null) {
            KeySetView keySetView = waypoints.keySet();
            if (keySetView != null) {
               sortedNames = CollectionsKt.sorted(keySetView);
               break label16;
            }
         }

         sortedNames = null;
      }

      if (sortedNames == null) {
         sortedNames = CollectionsKt.emptyList();
      }

      return sortedNames;
   }

   public final void clear(@NotNull String pluginName) {
      waypointsByPlugin.remove(pluginName);
   }

   public final void clearAll() {
      waypointsByPlugin.clear();
      anchorX = 4;
      anchorY = 4;
   }

   public final void anchor(int x, int y) {
      anchorX = x;
      anchorY = y;
   }

   @NotNull
   public final List<Waypoint> active() {
      if (waypointsByPlugin.isEmpty()) {
         return CollectionsKt.emptyList();
      } else {
         Iterable iterable = waypointsByPlugin.entrySet();
         ArrayList enabledEntries = new ArrayList();

         for (Object candidate : iterable) {
            Entry candidateEntry = (Entry)candidate;
            if (!((Map)candidateEntry.getValue()).isEmpty() && PluginContext.INSTANCE.isPluginEnabled((String)candidateEntry.getKey())) {
               enabledEntries.add(candidate);
            }
         }

         iterable = enabledEntries;
         enabledEntries = new ArrayList();

         for (Object element : iterable) {
            Entry entry1 = (Entry)element;
            Iterable pluginWaypoints = ((ConcurrentHashMap)entry1.getValue()).values();
            CollectionsKt.addAll(enabledEntries, pluginWaypoints);
         }

         return enabledEntries;
      }
   }

   static {
      short unused = 29760;
   }
}
