package si.seraph.mod.util;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationKt;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

public final class ChatFilterFactory {
   @NotNull
   public static final ChatFilter createChatFilter(@NotNull Function2<? super ChatFilterContext, ? super Continuation<? super Unit>, ? extends Object> block) {
      ChatFilterScope chatFilterScope = new ChatFilterScope();
      chatFilterScope.setContinuation(ContinuationKt.createCoroutine(block, chatFilterScope, chatFilterScope));
      return chatFilterScope;
   }
}
