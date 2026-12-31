package si.seraph.mod.overlay;

public final class PlayerLookupException extends Exception {
   private static final String MESSAGE = "Unknown UUID";

   public PlayerLookupException() {
      super(MESSAGE);
   }
}
