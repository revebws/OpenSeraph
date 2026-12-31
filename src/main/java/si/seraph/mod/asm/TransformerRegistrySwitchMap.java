package si.seraph.mod.asm;

public final class TransformerRegistrySwitchMap {
   public static final int[] ordinalMap;

   static {
      int[] mapping = new int[FrameExpansion.values().length];

      try {
         mapping[FrameExpansion.Expanded.ordinal()] = 1;
      } catch (NoSuchFieldError throwable) {
      }

      try {
         mapping[FrameExpansion.Compressed.ordinal()] = 2;
      } catch (NoSuchFieldError noSuchFieldError) {
      }

      ordinalMap = mapping;
   }
}
