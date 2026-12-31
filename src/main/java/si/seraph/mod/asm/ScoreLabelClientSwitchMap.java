package si.seraph.mod.asm;

import si.seraph.mod.platform.ClientType;

public final class ScoreLabelClientSwitchMap {
   public static final int[] ordinalMap;

   static {
      int[] mapping = new int[ClientType.values().length];

      try {
         mapping[ClientType.Lunar.ordinal()] = 1;
      } catch (NoSuchFieldError noSuchFieldError) {
      }

      ordinalMap = mapping;
   }
}
