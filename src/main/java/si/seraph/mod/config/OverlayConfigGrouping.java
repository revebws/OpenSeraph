package si.seraph.mod.config;

import org.jetbrains.annotations.NotNull;

public final class OverlayConfigGrouping extends GroupingSerializer<WebsocketOverlayGeneral> {
   @NotNull
   public static final OverlayConfigGrouping INSTANCE = new OverlayConfigGrouping();

   private OverlayConfigGrouping() {
      super(WebsocketOverlayGeneral.Companion.serializer(), new String[]{"highlighting", "timers", "placement", "appearance", "data"});
   }
}
