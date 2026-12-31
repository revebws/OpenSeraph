package si.seraph.mod.plugin.engine;

public final class PluginPromiseSwitchMap {
   public static final int[] ordinalMap;

   static {
      int[] mapping = new int[PromiseState.values().length];

      try {
         mapping[PromiseState.FULFILLED.ordinal()] = 1;
      } catch (NoSuchFieldError throwable) {
      }

      try {
         mapping[PromiseState.REJECTED.ordinal()] = 2;
      } catch (NoSuchFieldError throwable) {
      }

      try {
         mapping[PromiseState.PENDING.ordinal()] = 3;
      } catch (NoSuchFieldError noSuchFieldError) {
      }

      ordinalMap = mapping;
   }
}
