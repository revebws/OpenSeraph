package si.seraph.mod.overlay.hud;

public final class DuelsStatsOverlaySwitchMap {
   public static final int[] ordinalMap;

   static {
      int[] ordinals = new int[OverlayGameMode.values().length];

      try {
         ordinals[OverlayGameMode.Bedwars.ordinal()] = 1;
      } catch (NoSuchFieldError throwable) {
      }

      try {
         ordinals[OverlayGameMode.Skywars.ordinal()] = 2;
      } catch (NoSuchFieldError throwable) {
      }

      try {
         ordinals[OverlayGameMode.Duels.ordinal()] = 3;
      } catch (NoSuchFieldError noSuchFieldError) {
      }

      ordinalMap = ordinals;
   }
}
