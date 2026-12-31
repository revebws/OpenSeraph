package si.seraph.mod.plugin;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.Scriptable;

import si.seraph.mod.feature.anticheat.PluginAnticheatCheck;

public final class PluginAnticheatRegistry {
   @NotNull
   public static final PluginAnticheatRegistry INSTANCE = new PluginAnticheatRegistry();
   @NotNull
   private static final ConcurrentHashMap<String, RegisteredAnticheatCheck> checks = new ConcurrentHashMap<>();

   private PluginAnticheatRegistry() {
   }

   public final void register(
      @NotNull String pluginName,
      @NotNull String name,
      @NotNull String userFriendlyName,
      @Nullable String blacklistCode,
      @NotNull Scriptable scope,
      @NotNull Function tickFn
   ) {
      String id = pluginName + ':' + name;
      checks.put(
         id, new RegisteredAnticheatCheck(id, pluginName, userFriendlyName, blacklistCode, () -> new PluginAnticheatCheck(pluginName, scope, tickFn))
      );
   }

   public final void unregister(@NotNull String pluginName, @NotNull String name) {
      checks.remove(pluginName + ':' + name);
   }

   public final void unregisterAll(@NotNull String pluginName) {
      CollectionsKt.removeAll(checks.entrySet(), it -> Intrinsics.areEqual(it.getValue().getPluginName(), pluginName));
   }

   public final void clear() {
      checks.clear();
   }

   @NotNull
   public final List<RegisteredAnticheatCheck> entries() {
      return CollectionsKt.toList(checks.values());
   }
}
