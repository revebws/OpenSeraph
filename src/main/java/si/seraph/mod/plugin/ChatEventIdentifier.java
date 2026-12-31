package si.seraph.mod.plugin;

import org.jetbrains.annotations.NotNull;

public final class ChatEventIdentifier extends PluginIdentifier<ChatData> {
   @NotNull
   public static final ChatEventIdentifier INSTANCE = new ChatEventIdentifier();
   private static final String EVENT_NAME = "chat";

   private ChatEventIdentifier() {
      super(EVENT_NAME, null);
   }
}
