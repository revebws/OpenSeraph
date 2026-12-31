package si.seraph.mod.plugin;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.TextUtil;

public final class PluginTextApi {
   @NotNull
   public final String colour(@Nullable String text) {
      if (text != null) {
         String coloured = TextUtil.translateColorCodes(text);
         if (coloured != null) {
            return coloured;
         }
      }

      return "";
   }

   @NotNull
   public final String color(@Nullable String text) {
      return this.colour(text);
   }

   @NotNull
   public final String strip(@Nullable String text) {
      if (text != null) {
         String stripped = ChatUtil.stripFormatting(text);
         if (stripped != null) {
            return stripped;
         }
      }

      return "";
   }

   @NotNull
   public final String formatNumber(double number) {
      return TextUtil.formatNumber(number);
   }
}
