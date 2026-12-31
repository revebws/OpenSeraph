package si.seraph.mod.overlay;

import si.seraph.mod.settings.TextAlignment;

public final class OverlayRendererSwitchMap {
   public static final int[] ordinalMap;

   static {
      int[] ordinals = new int[TextAlignment.values().length];

      try {
         ordinals[TextAlignment.LEFT.ordinal()] = 1;
      } catch (NoSuchFieldError throwable) {
      }

      try {
         ordinals[TextAlignment.RIGHT.ordinal()] = 2;
      } catch (NoSuchFieldError throwable) {
      }

      try {
         ordinals[TextAlignment.CENTRE.ordinal()] = 3;
      } catch (NoSuchFieldError noSuchFieldError) {
      }

      ordinalMap = ordinals;
   }
}
