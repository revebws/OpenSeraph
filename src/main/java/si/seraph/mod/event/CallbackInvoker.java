package si.seraph.mod.event;

import kotlin.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.event.invoke.InvokerFactory;

final class CallbackInvoker implements InvokerFactory, FunctionAdapter {
   private final Function1 callback;

   CallbackInvoker(Function1 callback) {
      this.callback = callback;
   }

   @Override
   public final void invoke(Event event) {
      this.callback.invoke(event);
   }

   @NotNull
   @Override
   public final Function<?> getFunctionDelegate() {
      return this.callback;
   }

   @Override
   public final boolean equals(@Nullable Object other) {
      return other instanceof InvokerFactory && (other instanceof FunctionAdapter && Intrinsics.areEqual(this.getFunctionDelegate(), ((FunctionAdapter)other).getFunctionDelegate()));
   }

   @Override
   public final int hashCode() {
      return this.getFunctionDelegate().hashCode();
   }
}
