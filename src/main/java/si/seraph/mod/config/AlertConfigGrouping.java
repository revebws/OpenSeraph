package si.seraph.mod.config;

import org.jetbrains.annotations.NotNull;

public final class AlertConfigGrouping extends GroupingSerializer<WebsocketTags> {
   @NotNull
   public static final AlertConfigGrouping INSTANCE = new AlertConfigGrouping();

   private AlertConfigGrouping() {
      super(WebsocketTags.Companion.serializer(), new String[]{"display", "blacklist", "nickname", "party"});
   }
}
