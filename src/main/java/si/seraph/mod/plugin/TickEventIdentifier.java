package si.seraph.mod.plugin;

import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

public final class TickEventIdentifier extends PluginIdentifier<Unit> {
   @NotNull
   public static final TickEventIdentifier INSTANCE = new TickEventIdentifier();
   private static final String EVENT_NAME = "tick";

   private TickEventIdentifier() {
      super(EVENT_NAME, null);
   }
}
