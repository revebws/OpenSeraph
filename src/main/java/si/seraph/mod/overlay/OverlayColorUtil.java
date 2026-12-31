package si.seraph.mod.overlay;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.settings.ColorConfig;
import si.seraph.mod.settings.SettingsExtensions;
import si.seraph.mod.util.TextUtil;

public final class OverlayColorUtil {
   private OverlayColorUtil() {
   }

   @NotNull
   public final TextCell formatCell(@NotNull Number num, @NotNull ColorConfig colors, @NotNull Function1<? super Number, String> toString) {
      return new TextCell(toString.invoke(num), SettingsExtensions.colorFor(colors, num) | 0xFF000000);
   }

   public static TextCell formatCellDefault(OverlayColorUtil overlayColorUtil, Number num, ColorConfig colorConfig, Function1 callback, int mask, Object unused) {
      if ((mask & 4) != 0) {
         callback = it -> TextUtil.formatNumber(((Number)it).doubleValue());
      }

      return overlayColorUtil.formatCell(num, colorConfig, callback);
   }

   public OverlayColorUtil(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
