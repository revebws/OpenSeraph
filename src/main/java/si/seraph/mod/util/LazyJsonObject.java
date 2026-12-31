package si.seraph.mod.util;

import java.util.Collection;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;

import kotlin.jvm.internal.markers.KMappedMarker;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class LazyJsonObject implements JsonBacked, Map<String, JsonElement>, KMappedMarker {
   @NotNull
   private final JsonObject rawJson;

   public LazyJsonObject(@NotNull JsonObject rawJson) {
      this.rawJson = rawJson;
   }

   @NotNull
   @Override
   public JsonObject getRawJson() {
      return this.rawJson;
   }

   @Override
   public boolean isEmpty() {
      return this.rawJson.isEmpty();
   }

   public boolean containsKey(@NotNull String key) {
      return this.rawJson.containsKey((Object)key);
   }

   public boolean containsValue(@NotNull JsonElement value) {
      return this.rawJson.containsValue((Object)value);
   }

   @Nullable
   public JsonElement get(@NotNull String key) {
      return this.rawJson.get((Object)key);
   }

   @Override
   public int size() {
      return this.rawJson.size();
   }

   @NotNull
   @Override
   public Set<String> keySet() {
      return this.rawJson.keySet();
   }

   @NotNull
   @Override
   public Collection<JsonElement> values() {
      return this.rawJson.values();
   }

   @NotNull
   @Override
   public Set<Entry<String, JsonElement>> entrySet() {
      return this.rawJson.entrySet();
   }

   @Override
   public JsonElement put(String key, JsonElement jsonElement) {
      throw new UnsupportedOperationException("Operation is not supported for read-only collection");
   }

   public JsonElement remove(Object key) {
      throw new UnsupportedOperationException("Operation is not supported for read-only collection");
   }

   @Override
   public boolean remove(Object key, Object expected) {
      throw new UnsupportedOperationException("Operation is not supported for read-only collection");
   }

   @Override
   public void putAll(Map<? extends String, ? extends JsonElement> entries) {
      throw new UnsupportedOperationException("Operation is not supported for read-only collection");
   }

   @Override
   public void clear() {
      throw new UnsupportedOperationException("Operation is not supported for read-only collection");
   }

   @Override
   public void replaceAll(BiFunction<? super String, ? super JsonElement, ? extends JsonElement> biFunction) {
      throw new UnsupportedOperationException("Operation is not supported for read-only collection");
   }

   @Override
   public JsonElement putIfAbsent(String key, JsonElement jsonElement) {
      throw new UnsupportedOperationException("Operation is not supported for read-only collection");
   }

   @Override
   public boolean replace(String key, JsonElement jsonElement, JsonElement newElement) {
      throw new UnsupportedOperationException("Operation is not supported for read-only collection");
   }

   @Override
   public JsonElement replace(String key, JsonElement jsonElement) {
      throw new UnsupportedOperationException("Operation is not supported for read-only collection");
   }

   @Override
   public JsonElement computeIfAbsent(String key, Function<? super String, ? extends JsonElement> callback) {
      throw new UnsupportedOperationException("Operation is not supported for read-only collection");
   }

   @Override
   public JsonElement computeIfPresent(String key, BiFunction<? super String, ? super JsonElement, ? extends JsonElement> biFunction) {
      throw new UnsupportedOperationException("Operation is not supported for read-only collection");
   }

   @Override
   public JsonElement compute(String key, BiFunction<? super String, ? super JsonElement, ? extends JsonElement> biFunction) {
      throw new UnsupportedOperationException("Operation is not supported for read-only collection");
   }

   @Override
   public JsonElement merge(String key, JsonElement jsonElement, BiFunction<? super JsonElement, ? super JsonElement, ? extends JsonElement> biFunction) {
      throw new UnsupportedOperationException("Operation is not supported for read-only collection");
   }

   @Override
   public final boolean containsKey(Object key) {
      return key instanceof String && this.containsKey((String)key);
   }

   @Override
   public final boolean containsValue(Object value) {
      return value instanceof JsonElement && this.containsValue((JsonElement)value);
   }

   @Override
   public final JsonElement get(Object key) {
      return !(key instanceof String) ? null : this.get((String)key);
   }
}
