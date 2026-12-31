package si.seraph.mod.command;

public final class SeraphCommandHandlerSwitchMap {
   public static final int[] ordinalMap;

   static {
      int[] mapping = new int[CommandResult.values().length];

      try {
         mapping[CommandResult.OK.ordinal()] = 1;
      } catch (NoSuchFieldError throwable) {
      }

      try {
         mapping[CommandResult.WRONG_USAGE.ordinal()] = 2;
      } catch (NoSuchFieldError noSuchFieldError) {
      }

      ordinalMap = mapping;
   }
}
