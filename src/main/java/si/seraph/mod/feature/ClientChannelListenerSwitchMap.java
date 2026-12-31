package si.seraph.mod.feature;

import si.seraph.mod.platform.ClientType;

public final class ClientChannelListenerSwitchMap {
   public static final int[] ordinalMap;

   static {
      int[] mapping = new int[ClientType.values().length];

      try {
         mapping[ClientType.Badlion.ordinal()] = 1;
      } catch (NoSuchFieldError throwable) {
      }

      try {
         mapping[ClientType.Lunar.ordinal()] = 2;
      } catch (NoSuchFieldError noSuchFieldError) {
      }

      ordinalMap = mapping;
   }
}
