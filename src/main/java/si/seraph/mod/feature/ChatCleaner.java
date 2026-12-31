package si.seraph.mod.feature;

import org.jetbrains.annotations.NotNull;

import si.seraph.mod.util.ChatFilter;
import si.seraph.mod.util.ChatFilterFactory;

public final class ChatCleaner {
   @NotNull
   public static final ChatFilter createChatFilter() {
      return ChatFilterFactory.createChatFilter(new ChatCleanerCoroutine(null));
   }
}
