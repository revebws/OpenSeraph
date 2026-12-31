package si.seraph.mod.util;

import java.util.Arrays;
import java.util.Collection;
import java.util.Map;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.properties.ReadOnlyProperty;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface JsonBacked extends Map<String, JsonElement>, KMappedMarker {
   @NotNull
   JsonObject getRawJson();

   @Nullable
   default JsonElement findElement(@NotNull String path) {
      JsonElement jsonElement = this.getRawJson();
      CharSequence pathChars = path;
      char[] delimiters = new char[]{'.'};
      Collection segments = KotlinDefaults.split(pathChars, delimiters, false, 0, 6, null);
      String[] segmentArray = (String[])segments.toArray(new String[0]);
      return JsonElementUtil.getAtPath(jsonElement, Arrays.copyOf(segmentArray, segmentArray.length));
   }

   @NotNull
   default <T> ReadOnlyProperty<Object, T> jsonProperty(@NotNull String key, T fallback, @NotNull Function1<? super JsonPrimitive, ? extends T> transform) {
      return (thisRef, unused) -> {
         JsonElement jsonElement = this.findElement(key);
         JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive)jsonElement : null;
         if (jsonPrimitive != null) {
            T value = transform.invoke(jsonPrimitive);
            if (value != null) {
               return value;
            }
         }

         return fallback;
      };
   }

   @NotNull
   default ReadOnlyProperty<Object, Integer> intProperty(@NotNull String key, int fallback) {
      return this.jsonProperty(key, fallback, it -> JsonElementKt.getIntOrNull(it));
   }

   @NotNull
   default ReadOnlyProperty<Object, Long> longProperty(@NotNull String key, long fallback) {
      return this.jsonProperty(key, fallback, it -> JsonElementKt.getLongOrNull(it));
   }

   @NotNull
   default ReadOnlyProperty<Object, Double> doubleProperty(@NotNull String key, double fallback) {
      return this.jsonProperty(key, fallback, it -> JsonElementKt.getDoubleOrNull(it));
   }

   @NotNull
   default ReadOnlyProperty<Object, Float> floatProperty(@NotNull String key, float fallback) {
      return this.jsonProperty(key, fallback, it -> JsonElementKt.getFloatOrNull(it));
   }

   @NotNull
   default ReadOnlyProperty<Object, Boolean> booleanProperty(@NotNull String key, boolean fallback) {
      return this.jsonProperty(key, fallback, it -> JsonElementKt.getBooleanOrNull(it));
   }

   @NotNull
   default ReadOnlyProperty<Object, String> stringProperty(@NotNull String key, @NotNull String defaultValue) {
      return this.jsonProperty(key, defaultValue, it -> JsonElementUtil.stringOrNull(it));
   }

}
