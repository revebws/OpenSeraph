package si.seraph.mod.overlay;

import si.seraph.mod.api.SeraphClientType;

public final class LabelledTagColumnSwitchMap {
   public static final int[] ordinalMap;

   static {
      int[] ordinals = new int[SeraphClientType.values().length];

      try {
         ordinals[SeraphClientType.LUNAR.ordinal()] = 1;
      } catch (NoSuchFieldError throwable) {
      }

      try {
         ordinals[SeraphClientType.BADLION.ordinal()] = 2;
      } catch (NoSuchFieldError throwable) {
      }

      try {
         ordinals[SeraphClientType.ESSENTIAL.ordinal()] = 3;
      } catch (NoSuchFieldError throwable) {
      }

      try {
         ordinals[SeraphClientType.FEATHER.ordinal()] = 4;
      } catch (NoSuchFieldError throwable) {
      }

      try {
         ordinals[SeraphClientType.LABYMOD.ordinal()] = 5;
      } catch (NoSuchFieldError throwable) {
      }

      try {
         ordinals[SeraphClientType.UNKNOWN.ordinal()] = 6;
      } catch (NoSuchFieldError noSuchFieldError) {
      }

      ordinalMap = ordinals;
   }
}
