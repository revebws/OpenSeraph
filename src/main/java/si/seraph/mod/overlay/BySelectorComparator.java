package si.seraph.mod.overlay;

import java.util.Comparator;

import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;

public final class BySelectorComparator implements Comparator {
   final Function1 callback;

   public BySelectorComparator(Function1 callback) {
      this.callback = callback;
   }

   @Override
   public final int compare(Object first, Object second) {
      Function1 callback = this.callback;
      return ComparisonsKt.compareValues((Comparable)callback.invoke(first), (Comparable)callback.invoke(second));
   }
}
