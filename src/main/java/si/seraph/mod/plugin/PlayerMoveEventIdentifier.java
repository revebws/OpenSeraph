package si.seraph.mod.plugin;

import org.jetbrains.annotations.NotNull;

public final class PlayerMoveEventIdentifier extends PluginIdentifier<MovementData> {
   @NotNull
   public static final PlayerMoveEventIdentifier INSTANCE = new PlayerMoveEventIdentifier();
   private static final String EVENT_NAME = "playerMove";

   private PlayerMoveEventIdentifier() {
      super(EVENT_NAME, null);
   }
}
