package si.seraph.mod.feature;

import java.util.List;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.minecraft.util.IChatComponent;

import si.seraph.mod.util.ChatFilterContext;
import si.seraph.mod.util.ChatUtil;

final class ChatCleanerCoroutine extends RestrictedSuspendLambda implements Function2<ChatFilterContext, Continuation<? super Unit>, Object> {
   Object separator;
   Object held;
   int state;
   private Object chat;
   private static final int FIND_SEPARATOR = 0;
   private static final int READ_TITLE = 1;
   private static final int SKIP_BLOCK = 2;
   private static final int SKIP_SEPARATORS = 3;

   ChatCleanerCoroutine(Continuation continuation) {
      super(2, continuation);
   }

   // Rewritten by hand: the original coroutine state machine could not be decompiled.
   // Hides the "Slumber Items Gained" block that sits between two separator lines, and keeps every other block.
   @Override
   public final Object invokeSuspend(Object result) {
      ChatFilterContext chat = (ChatFilterContext)this.chat;
      Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      ResultKt.throwOnFailure(result);
      String separator = (String)this.separator;
      List<IChatComponent> held = (List<IChatComponent>)this.held;
      int step;
      switch (this.state) {
         case 0:
            separator = StringsKt.repeat("?", 64);
            step = FIND_SEPARATOR;
            break;
         case 1:
         case 4:
            step = FIND_SEPARATOR;
            break;
         case 2:
         case 3:
            step = READ_TITLE;
            break;
         case 5:
         case 6:
            step = SKIP_BLOCK;
            break;
         case 7:
            step = SKIP_SEPARATORS;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      while (true) {
         int state;
         boolean hide = true;
         switch (step) {
            case FIND_SEPARATOR:
               if (!Intrinsics.areEqual(chat.getUnformatted(), separator)) {
                  held = null;
                  state = 1;
                  hide = false;
               } else {
                  held = CollectionsKt.mutableListOf(chat.getComponent());
                  state = 2;
                  step = READ_TITLE;
               }
               break;
            case READ_TITLE:
               if (StringsKt.isBlank(chat.getUnformatted())) {
                  held.add(chat.getComponent());
                  state = 3;
               } else if (!chat.getUnformatted().contains("Slumber Items Gained")) {
                  for (IChatComponent component : held) {
                     if (ChatUtil.getMinecraft().thePlayer != null) {
                        ChatUtil.getMinecraft().thePlayer.addChatMessage(component);
                     }
                  }

                  state = 4;
                  hide = false;
                  step = FIND_SEPARATOR;
               } else {
                  state = 5;
                  step = SKIP_BLOCK;
               }
               break;
            case SKIP_BLOCK:
               if (!Intrinsics.areEqual(chat.getUnformatted(), separator)) {
                  state = 6;
               } else {
                  state = 7;
                  step = SKIP_SEPARATORS;
               }
               break;
            default:
               if (!Intrinsics.areEqual(chat.getUnformatted(), separator)) {
                  step = FIND_SEPARATOR;
                  continue;
               }

               state = 7;
         }

         this.chat = chat;
         this.separator = separator;
         this.held = held;
         this.state = state;
         if ((hide ? chat.hideAndAwaitNext(this) : chat.keepAndAwaitNext(this)) == suspended) {
            return suspended;
         }
      }
   }

   @Override
   public final Continuation<Unit> create(Object chat, Continuation<?> continuation) {
      ChatCleanerCoroutine chatCleanerCoroutine = new ChatCleanerCoroutine(continuation);
      chatCleanerCoroutine.chat = chat;
      return (Continuation)chatCleanerCoroutine;
   }

   public final Object invoke(ChatFilterContext chatFilterContext, Continuation<? super Unit> continuation) {
      return ((ChatCleanerCoroutine)(Object)this.create(chatFilterContext, continuation)).invokeSuspend(Unit.INSTANCE);
   }
}
