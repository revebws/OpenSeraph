package si.seraph.mod.util;

import java.util.function.Function;

import kotlin.jvm.functions.Function1;

public final class FunctionAdapter implements Function {
   private final Function1 callback;

   public FunctionAdapter(Function1 callback) {
      this.callback = callback;
   }

   @Override
   public final Object apply(Object input) {
      return this.callback.invoke(input);
   }
}
