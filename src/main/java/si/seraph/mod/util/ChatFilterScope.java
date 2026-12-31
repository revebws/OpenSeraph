package si.seraph.mod.util;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.IChatComponent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class ChatFilterScope implements ChatFilterContext, ChatFilter, Continuation<Unit> {
   public String value;
   public IChatComponent iChatComponent;
   @Nullable
   private Continuation<? super Unit> continuation;
   private boolean hideMessage;

   public ChatFilterScope() {
   }

   @NotNull
   @Override
   public String getUnformatted() {
      if (this.value != null) {
         return this.value;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("unformatted");
         return null;
      }
   }

   public void setValue(@NotNull String value) {
      this.value = value;
   }

   @NotNull
   @Override
   public IChatComponent getComponent() {
      if (this.iChatComponent != null) {
         return this.iChatComponent;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("component");
         return null;
      }
   }

   public void setIChatComponent(@NotNull IChatComponent value) {
      this.iChatComponent = value;
   }

   @Nullable
   public final Continuation<Unit> getContinuation() {
      return (Continuation)this.continuation;
   }

   public final void setContinuation(@Nullable Continuation<? super Unit> continuation) {
      this.continuation = continuation;
   }

   public final boolean isHideMessage() {
      return this.hideMessage;
   }

   public final void setHideMessage(boolean hide) {
      this.hideMessage = hide;
   }

   @Override
   public boolean shouldHide(@NotNull IChatComponent comp, @NotNull String unformatted) {
      this.setValue(unformatted);
      this.setIChatComponent(comp);
      Continuation continuation = this.continuation;
      this.continuation = null;
      continuation.resumeWith(KotlinInterop.constructResult(Unit.INSTANCE));
      return this.hideMessage;
   }

   @Nullable
   @Override
   public Object hideAndAwaitNext(@NotNull Continuation<? super Unit> continuation) {
      Object suspendResult = this.awaitNextMessage(true, continuation);
      return suspendResult == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? suspendResult : Unit.INSTANCE;
   }

   @Nullable
   @Override
   public Object keepAndAwaitNext(@NotNull Continuation<? super Unit> continuation) {
      Object suspendResult = this.awaitNextMessage(false, continuation);
      return suspendResult == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? suspendResult : Unit.INSTANCE;
   }

   @Nullable
   public final Object awaitNextMessage(boolean hide, @NotNull Continuation<? super Unit> continuation) {
      this.hideMessage = hide;
      Object suspendResult = null;
      SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
      Continuation safeContinuationRef = safeContinuation;
      this.continuation = safeContinuationRef;
      suspendResult = safeContinuation.getOrThrow();
      if (suspendResult == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
         DebugProbesKt.probeCoroutineSuspended(continuation);
      }

      return suspendResult == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? suspendResult : Unit.INSTANCE;
   }

   @Override
   public void resumeWith(@NotNull Object resumedWith) {
      throw new IllegalStateException("coroutine filter should not return".toString());
   }

   @NotNull
   @Override
   public CoroutineContext getContext() {
      return EmptyCoroutineContext.INSTANCE;
   }
}
