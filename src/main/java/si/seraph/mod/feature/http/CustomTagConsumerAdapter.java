package si.seraph.mod.feature.http;

import java.util.function.Consumer;

import kotlin.jvm.functions.Function1;

final class CustomTagConsumerAdapter implements Consumer {
   private final Function1 callback;

   CustomTagConsumerAdapter(Function1 callback) {
      this.callback = callback;
   }

   @Override
   public final void accept(Object input) {
      this.callback.invoke(input);
   }
}
