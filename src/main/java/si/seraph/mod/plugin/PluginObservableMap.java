package si.seraph.mod.plugin;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.internal.markers.KMutableMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PluginObservableMap implements Map<String, Object>, KMutableMap {
   @NotNull
   public static final PluginObservableMapCompanion Companion = new PluginObservableMapCompanion(null);
   @NotNull
   private final Map<String, Object> data;
   @NotNull
   private final Function0<Unit> onMutation;

   public PluginObservableMap(@NotNull Map<String, Object> data, @NotNull Function0<Unit> onMutation) {
      this.data = data;
      this.onMutation = onMutation;
   }

   @Nullable
   public Object put(@NotNull String key, @NotNull Object value) {
      Object sanitised = Companion.sanitise(value);
      Object previous = this.data.put(key, sanitised);
      this.onMutation.invoke();
      return previous;
   }

   @Nullable
   public Object remove(@NotNull String key) {
      Object removed = this.data.remove(key);
      this.onMutation.invoke();
      return removed;
   }

   @Nullable
   public Object get(@NotNull String key) {
      Object stored = this.data.get(key);
      if (TypeIntrinsics.isMutableMap(stored)) {
         Intrinsics.checkNotNull(stored, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
         return new PluginObservableMap(TypeIntrinsics.asMutableMap(stored), this.onMutation);
      } else {
         return stored;
      }
   }

   @Override
   public void putAll(@NotNull Map<? extends String, ? extends Object> from) {
      this.data.putAll(from);
   }

   @Override
   public void clear() {
      this.data.clear();
   }

   @NotNull
   @Override
   public Set<String> keySet() {
      return this.data.keySet();
   }

   @NotNull
   @Override
   public Collection<Object> values() {
      return this.data.values();
   }

   @NotNull
   @Override
   public Set<Map.Entry<String, Object>> entrySet() {
      return this.data.entrySet();
   }

   @Override
   public int size() {
      return this.data.size();
   }

   @Override
   public boolean isEmpty() {
      return this.data.isEmpty();
   }

   public boolean containsKey(@NotNull String key) {
      return this.data.containsKey(key);
   }

   @Override
   public boolean containsValue(@Nullable Object element) {
      return element != null && this.data.containsValue(element);
   }

   @Override
   public final Object remove(Object key) {
      return !(key instanceof String) ? null : this.remove((String)key);
   }

   @Override
   public final Object get(Object key) {
      return !(key instanceof String) ? null : this.get((String)key);
   }

   @Override
   public final boolean containsKey(Object key) {
      return key instanceof String && this.containsKey((String)key);
   }
}
