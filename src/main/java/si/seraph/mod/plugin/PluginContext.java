package si.seraph.mod.plugin;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap.KeySetView;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.SeraphInitializer;

public final class PluginContext {
   @NotNull
   public static final PluginContext INSTANCE = new PluginContext();
   @NotNull
   public static final String CHAT = "chat";
   @NotNull
   public static final String COMMANDS = "commands";
   @NotNull
   public static final String PLAYER = "player";
   @NotNull
   public static final String WORLD = "world";
   @NotNull
   public static final String NETWORK = "network";
   @NotNull
   public static final String STORAGE = "storage";
   @NotNull
   public static final String RENDER = "render";
   @NotNull
   public static final String ANTICHEAT = "anticheat";
   @NotNull
   public static final String TRAY = "tray";
   @NotNull
   public static final String NOTIFY = "notify";
   @NotNull
   private static final List<String> all;
   @NotNull
   private static final Map<String, String> descriptions;
   private static final KeySetView<String, Boolean> keySetView = ConcurrentHashMap.newKeySet();
   private static final List<AuditEntry> auditLog = Collections.synchronizedList(new ArrayList<>());
   @NotNull
   private static final ConcurrentHashMap<String, List<Long>> requestTimestamps = new ConcurrentHashMap<>();

   private PluginContext() {
   }

   @NotNull
   public final List<String> getAll() {
      return all;
   }

   @NotNull
   public final Map<String, String> getDescriptions() {
      return descriptions;
   }

   @NotNull
   public final List<AuditEntry> getAuditLog() {
      return CollectionsKt.toList(auditLog);
   }

   public final boolean isWithinRateLimit(@NotNull String pluginName) {
      long now = System.currentTimeMillis();
      ConcurrentMap timestampMap = requestTimestamps;
      Object existingTimestamps = timestampMap.get(pluginName);
      if (existingTimestamps == null) {
         List newTimestamps = new ArrayList();
         existingTimestamps = timestampMap.putIfAbsent(pluginName, newTimestamps);
         if (existingTimestamps == null) {
            existingTimestamps = newTimestamps;
         }
      }

      List listx = (List)existingTimestamps;
      boolean withinLimit;
      synchronized (listx) {
         CollectionsKt.removeAll(listx, timestamp -> now - (Long)timestamp > 60000L);
         if (listx.size() < 30) {
            listx.add(now);
            return true;
         }

         withinLimit = false;
      }

      return withinLimit;
   }

   public final boolean isMasterEnabled() {
      return Seraph.INSTANCE.getWebsocketConfig().getPlugins().isMasterEnabled();
   }

   public final boolean isPluginEnabled(@NotNull String pluginName) {
      return this.isMasterEnabled() && Seraph.INSTANCE.getWebsocketConfig().getPlugins().getEnabledPlugins().contains(pluginName);
   }

   public final boolean hasPermission(@NotNull String pluginName, @NotNull String permission) {
      Iterable allPluginConfigs = PluginManager.INSTANCE.getAllPluginConfigs();
      Iterator iterator = allPluginConfigs.iterator();

      Object found;
      while (true) {
         if (iterator.hasNext()) {
            Object candidate = iterator.next();
            PluginMetadata pluginMetadata = (PluginMetadata)candidate;
            if (!Intrinsics.areEqual(pluginMetadata.getName(), pluginName)) {
               continue;
            }

            found = candidate;
            break;
         }

         found = null;
         break;
      }

      found = (PluginMetadata)found;
      if ((PluginMetadata)found == null) {
         return false;
      } else {
         PluginMetadata pluginMetadata = (PluginMetadata)found;
         return pluginMetadata.getPermissions().contains(permission);
      }
   }

   public final boolean isAllowed(@NotNull String pluginName, @NotNull String permission) {
      boolean allowed = this.isPluginEnabled(pluginName) && this.hasPermission(pluginName, permission);
      if (!allowed && keySetView.add(pluginName + ':' + permission)) {
         SeraphInitializer.getLogger()
            .warn(
               "Plugin '"
                  + pluginName
                  + "' attempted to use '"
                  + permission
                  + "' without being enabled or without declaring that permission. Enable it and grant the permission in the Plugins tab."
            );
      }

      if (allowed) {
         List listx = auditLog;
         synchronized (listx) {
            auditLog.add(new AuditEntry(pluginName, permission, System.currentTimeMillis()));

            while (auditLog.size() > 200) {
               auditLog.remove(0);
            }
         }
      }

      return allowed;
   }

   static {
      String[] permissionNames = new String[]{"chat", "commands", "player", "world", "network", "storage", "render", "anticheat", "tray", "notify"};
      all = CollectionsKt.listOf(permissionNames);
      Pair[] pairs = new Pair[]{
         TuplesKt.to("chat", "Read and send chat messages"),
         TuplesKt.to("commands", "Register and run chat commands"),
         TuplesKt.to("player", "Read and control the local player"),
         TuplesKt.to("world", "Read and interact with the world and entities"),
         TuplesKt.to("network", "Make network requests (HTTP fetch)"),
         TuplesKt.to("storage", "Read and write its own persistent storage"),
         TuplesKt.to("render", "Draw overlays on your screen"),
         TuplesKt.to("anticheat", "Register custom anti-cheat checks and receive flag events"),
         TuplesKt.to("tray", "Show OS system tray icons and toast notifications"),
         TuplesKt.to("notify", "Show titles and action bar text, and play sounds")
      };
      descriptions = MapsKt.mapOf(pairs);
   }
}
