package si.seraph.mod.plugin;

import org.jetbrains.annotations.NotNull;

import si.seraph.mod.event.PacketReceiveEvent;

public final class PacketEventIdentifier extends PluginIdentifier<PacketReceiveEvent> {
   @NotNull
   public static final PacketEventIdentifier INSTANCE = new PacketEventIdentifier();
   private static final String EVENT_NAME = "packet";

   private PacketEventIdentifier() {
      super(EVENT_NAME, null);
   }
}
