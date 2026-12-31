package si.seraph.mod.config;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.util.KotlinDefaults;

public final class ConfigFieldMove {
   @NotNull
   private final Map<String, JsonElement> fields;

   public ConfigFieldMove(@NotNull JsonObject source) {
      this.fields = MapsKt.toMutableMap(source);
   }

   @NotNull
   public final JsonObject toJsonObject() {
      return new JsonObject(this.fields);
   }

   @Nullable
   public final JsonElement get(@NotNull String path) {
      CharSequence pathChars = path;
      char[] delimiters = new char[]{'.'};
      List segments = KotlinDefaults.split(pathChars, delimiters, false, 0, 6, null);
      JsonElement jsonElement = this.fields.get(CollectionsKt.first(segments));
      Iterator iterator = CollectionsKt.drop(segments, 1).iterator();

      while (true) {
         if (!iterator.hasNext()) {
            return jsonElement;
         }

         String segment = (String)iterator.next();
         JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject)jsonElement : null;
         if (jsonObject == null) {
            break;
         }

         JsonElement child = jsonObject.get((Object)segment);
         if (child == null) {
            break;
         }

         jsonElement = child;
      }

      return null;
   }

   public final void set(@NotNull String path, @NotNull JsonElement value) {
      CharSequence pathChars = path;
      char[] delimiters = new char[]{'.'};
      List segments = KotlinDefaults.split(pathChars, delimiters, false, 0, 6, null);
      if (segments.size() == 1) {
         this.fields.put((String)CollectionsKt.first(segments), value);
      } else {
         Map target = this.fields;
         Object rootKey = CollectionsKt.first(segments);
         Object jsonObject = this.fields.get(CollectionsKt.first(segments));
         jsonObject = withNestedValue(value, jsonObject instanceof JsonObject ? (JsonObject)jsonObject : null, CollectionsKt.drop(segments, 1));
         target.put(rootKey, jsonObject);
      }
   }

   @Nullable
   public final JsonElement remove(@NotNull String path) {
      CharSequence pathChars = path;
      char[] delimiters = new char[]{'.'};
      List segments = KotlinDefaults.split(pathChars, delimiters, false, 0, 6, null);
      if (segments.size() == 1) {
         return this.fields.remove(CollectionsKt.first(segments));
      } else {
         String parentPath = KotlinDefaults.joinToString(CollectionsKt.dropLast(segments, 1), ".", null, null, 0, null, null, 62, null);
         JsonElement jsonElement = this.get(parentPath);
         JsonObject parentObject = jsonElement instanceof JsonObject ? (JsonObject)jsonElement : null;
         if (parentObject == null) {
            return null;
         } else {
            JsonObject jsonObject = parentObject;
            Map parentFields = MapsKt.toMutableMap(jsonObject);
            JsonElement removedElement = (JsonElement)parentFields.remove(CollectionsKt.last(segments));
            if (removedElement == null) {
               return null;
            } else {
               jsonElement = removedElement;
               this.set(parentPath, new JsonObject(parentFields));
               return jsonElement;
            }
         }
      }
   }

   public final void move(@NotNull String from, @NotNull String to) {
      JsonElement sourceElement = this.remove(from);
      if (sourceElement != null) {
         JsonElement jsonElement = sourceElement;
         if (this.get(to) == null) {
            this.set(to, jsonElement);
         }
      }
   }

   public final void transform(@NotNull String path, @NotNull Function1<? super JsonElement, ? extends JsonElement> transform) {
      JsonElement existingElement = this.get(path);
      if (existingElement != null) {
         JsonElement jsonElement = existingElement;
         JsonElement value = (JsonElement)transform.invoke(jsonElement);
         if (value == null) {
            this.remove(path);
         } else {
            this.set(path, value);
         }
      }
   }

   private static final JsonObject withNestedValue(JsonElement jsonElement, JsonObject jsonObject, List<String> segments) {
      Map existingFields;
      label21: {
         if (jsonObject != null) {
            existingFields = MapsKt.toMutableMap(jsonObject);
            if (existingFields != null) {
               break label21;
            }
         }

         existingFields = new LinkedHashMap();
      }

      Map updatedFields = existingFields;
      if (segments.size() == 1) {
         updatedFields.put(CollectionsKt.first(segments), jsonElement);
      } else {
         Object rootKey = CollectionsKt.first(segments);
         Object childElement = updatedFields.get(CollectionsKt.first(segments));
         childElement = withNestedValue(jsonElement, childElement instanceof JsonObject ? (JsonObject)childElement : null, CollectionsKt.drop(segments, 1));
         updatedFields.put(rootKey, childElement);
      }

      return new JsonObject(updatedFields);
   }
}
