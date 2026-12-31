package si.seraph.mod.plugin;

import org.jetbrains.annotations.NotNull;

import si.seraph.mod.event.WorldUnloadEvent;

public final class WorldUnloadEventIdentifier extends PluginIdentifier<WorldUnloadEvent> {
   @NotNull
   public static final WorldUnloadEventIdentifier INSTANCE = new WorldUnloadEventIdentifier();
   private static final String EVENT_NAME = "worldUnload";

   private WorldUnloadEventIdentifier() {
      super(EVENT_NAME, null);
   }
}
