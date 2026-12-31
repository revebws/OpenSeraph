package si.seraph.mod.ui;

import io.github.nilsen84.ultralight.UltralightLogger.Level;

public final class UltralightManagerSwitchMap {
   public static final int[] ordinalMap;

   static {
      int[] mapping = new int[Level.values().length];

      try {
         mapping[Level.Info.ordinal()] = 1;
      } catch (NoSuchFieldError throwable) {
      }

      try {
         mapping[Level.Warning.ordinal()] = 2;
      } catch (NoSuchFieldError throwable) {
      }

      try {
         mapping[Level.Error.ordinal()] = 3;
      } catch (NoSuchFieldError noSuchFieldError) {
      }

      ordinalMap = mapping;
   }
}
