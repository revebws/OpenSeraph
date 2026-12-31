package si.seraph.mod.util;

import java.util.function.BiConsumer;

import kotlin.jvm.functions.Function2;

public final class BiConsumerAdapter implements BiConsumer {
   private final Function2 callback;

   public BiConsumerAdapter(Function2 callback) {
      this.callback = callback;
   }

   @Override
   public final void accept(Object first, Object second) {
      this.callback.invoke(first, second);
   }
}
