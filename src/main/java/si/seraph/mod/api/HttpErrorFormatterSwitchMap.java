package si.seraph.mod.api;

public final class HttpErrorFormatterSwitchMap {
   public static final int[] ordinalMap;

   static {
      int[] mapping = new int[ApiKeySource.values().length];

      try {
         mapping[ApiKeySource.HYPIXEL.ordinal()] = 1;
      } catch (NoSuchFieldError throwable) {
      }

      try {
         mapping[ApiKeySource.HYPIXEL_PROXY.ordinal()] = 2;
      } catch (NoSuchFieldError throwable) {
      }

      try {
         mapping[ApiKeySource.CUSTOM.ordinal()] = 3;
      } catch (NoSuchFieldError throwable) {
      }

      try {
         mapping[ApiKeySource.SERAPH.ordinal()] = 4;
      } catch (NoSuchFieldError noSuchFieldError) {
      }

      ordinalMap = mapping;
   }
}
