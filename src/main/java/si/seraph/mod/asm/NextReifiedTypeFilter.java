package si.seraph.mod.asm;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class NextReifiedTypeFilter implements Function1<Object, Boolean> {
   public static final NextReifiedTypeFilter INSTANCE = new NextReifiedTypeFilter();

   public final Boolean invoke(Object element) {
      Intrinsics.reifiedOperationMarker(3, "T");
      return element instanceof Object;
   }
}
