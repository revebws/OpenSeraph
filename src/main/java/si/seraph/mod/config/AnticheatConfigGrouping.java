package si.seraph.mod.config;

import org.jetbrains.annotations.NotNull;

public final class AnticheatConfigGrouping extends GroupingSerializer<WebsocketAnticheat> {
   @NotNull
   public static final AnticheatConfigGrouping INSTANCE = new AnticheatConfigGrouping();

   private AnticheatConfigGrouping() {
      super(WebsocketAnticheat.Companion.serializer(), new String[]{"checks", "thresholds", "alerts"});
   }
}
