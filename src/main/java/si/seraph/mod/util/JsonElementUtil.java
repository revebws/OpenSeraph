package si.seraph.mod.util;

import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class JsonElementUtil {
   @Nullable
   public static final String stringOrNull(@NotNull JsonElement receiver) {
      String content;
      if (receiver instanceof JsonPrimitive) {
         boolean isStringPrimitive = ((JsonPrimitive)receiver).isString();
         content = isStringPrimitive ? ((JsonPrimitive)receiver).getContent() : null;
      } else {
         content = null;
      }

      return content;
   }

   @Nullable
   public static final JsonElement getAtPath(@NotNull JsonElement receiver, @NotNull String... key) {
      JsonElement jsonElement = receiver;
      int index = 0;
      int keyCount = key.length;

      while (true) {
         if (index >= keyCount) {
            return jsonElement;
         }

         String segment = key[index];
         JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject)jsonElement : null;
         if (jsonObject == null) {
            break;
         }

         JsonElement child = jsonObject.get((Object)segment);
         if (child == null) {
            break;
         }

         jsonElement = child;
         index++;
      }

      return null;
   }
}
