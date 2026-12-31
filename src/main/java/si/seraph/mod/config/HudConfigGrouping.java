package si.seraph.mod.config;

import org.jetbrains.annotations.NotNull;

public final class HudConfigGrouping extends GroupingSerializer<WebsocketTabList> {
   @NotNull
   public static final HudConfigGrouping INSTANCE = new HudConfigGrouping();

   private HudConfigGrouping() {
      super(WebsocketTabList.Companion.serializer(), new String[]{"header", "rows", "layout"});
   }
}
