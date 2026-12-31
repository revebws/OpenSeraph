package si.seraph.mod.asm;

import kotlin.jvm.JvmStatic;
import kotlin.text.CharsKt;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.util.KotlinDefaults;

public final class HexColorTags {
   @NotNull
   public static final HexColorTags INSTANCE = new HexColorTags();
   @NotNull
   public static final String HEX_TAG_PREFIX = "<#";

   private HexColorTags() {
   }

   @JvmStatic
   public static final int parseTagColor(@Nullable String source, int fallbackColor) {
      if (source != null && KotlinDefaults.contains(source, "<#", false, 2, null)) {
         try {
            int hexStart = KotlinDefaults.indexOf(source, "<#", 0, false, 6, null) + 2;
            String hexColor = source.substring(hexStart, hexStart + 6);
            return (int)Long.parseLong("FF" + hexColor, CharsKt.checkRadix(16));
         } catch (Exception exception) {
            return fallbackColor;
         }
      } else {
         return fallbackColor;
      }
   }

   @JvmStatic
   @Nullable
   public static final String stripColorTags(@Nullable String source) {
      if (source != null && KotlinDefaults.contains(source, "<#", false, 2, null)) {
         CharSequence input = source;
         Regex rege = new Regex("<#[A-Fa-f0-9]{6}>");
         String replacement = "";
         return rege.replace(input, replacement);
      } else {
         return source;
      }
   }
}
