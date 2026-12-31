package si.seraph.mod.overlay;

import org.jetbrains.annotations.NotNull;

public final class NickedPlayerId implements PlayerIdSource {
   @NotNull
   public static final NickedPlayerId INSTANCE = new NickedPlayerId();

   private NickedPlayerId() {
   }
}
