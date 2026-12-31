package si.seraph.mod.overlay;

import org.jetbrains.annotations.NotNull;

public final class LookupPlayerId implements PlayerIdSource {
   @NotNull
   public static final LookupPlayerId INSTANCE = new LookupPlayerId();

   private LookupPlayerId() {
   }
}
