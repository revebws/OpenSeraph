package si.seraph.mod.asm;

import si.seraph.mod.platform.ClientType;

public final class NameTagClientSwitchMap {
   public static final int[] ordinalMap;

   static {
      int[] mapping = new int[ClientType.values().length];

      try {
         mapping[ClientType.Forge.ordinal()] = 1;
      } catch (NoSuchFieldError throwable) {
      }

      try {
         mapping[ClientType.Lunar.ordinal()] = 2;
      } catch (NoSuchFieldError throwable) {
      }

      try {
         mapping[ClientType.Badlion.ordinal()] = 3;
      } catch (NoSuchFieldError noSuchFieldError) {
      }

      ordinalMap = mapping;
   }
}
