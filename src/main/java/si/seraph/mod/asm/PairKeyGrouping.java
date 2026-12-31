package si.seraph.mod.asm;

import java.util.Iterator;

import kotlin.Pair;
import kotlin.collections.Grouping;
import kotlin.jvm.internal.ArrayIteratorKt;

public final class PairKeyGrouping implements Grouping {
   final Object[] pairs;

   public PairKeyGrouping(Object[] pairs) {
      this.pairs = pairs;
   }

   @Override
   public Iterator sourceIterator() {
      return ArrayIteratorKt.iterator(this.pairs);
   }

   @Override
   public Object keyOf(Object element) {
      Pair pair = (Pair)element;
      return (String)pair.getFirst();
   }
}
