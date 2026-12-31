package si.seraph.mod.config;

import org.jetbrains.annotations.NotNull;

public final class GeneralConfigGrouping extends GroupingSerializer<WebsocketMiscGeneral> {
   @NotNull
   public static final GeneralConfigGrouping INSTANCE = new GeneralConfigGrouping();

   private GeneralConfigGrouping() {
      super(
         WebsocketMiscGeneral.Companion.serializer(),
         new String[]{"keybinds", "autotext", "reminders", "bedwars", "chat", "replay", "httpServer", "client"}
      );
   }
}
