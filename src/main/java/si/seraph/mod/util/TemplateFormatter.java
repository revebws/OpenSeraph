package si.seraph.mod.util;

import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

public final class TemplateFormatter {
   @NotNull
   public static final TemplateFormatter INSTANCE = new TemplateFormatter();
   @NotNull
   private static final Regex placeholderPattern = new Regex("\\{\\{\\s*(\\w+)\\s*\\}\\}");

   private TemplateFormatter() {
   }

   @NotNull
   public final RenderResult render(@NotNull String template, @NotNull Map<String, ? extends Object> values) {
      Set usedKeys = new LinkedHashSet();
      String result = placeholderPattern.replace(template, matchResult -> {
         String key = matchResult.getGroupValues().get(1);
         CharSequence replacement;
         if (values.containsKey(key)) {
            label14: {
               usedKeys.add(key);
               Object found = values.get(key);
               if (found != null) {
                  replacement = found.toString();
                  if (replacement != null) {
                     break label14;
                  }
               }

               replacement = "";
            }

            replacement = replacement;
         } else {
            replacement = "";
         }

         return replacement;
      });
      return new RenderResult(result, usedKeys);
   }
}
