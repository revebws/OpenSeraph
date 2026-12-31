package si.seraph.mod.overlay;

public final class OverlayFetchException extends Exception {
   private static final String MESSAGE = "Player is nicked";

   public OverlayFetchException() {
      super(MESSAGE);
   }
}
