package si.seraph.mod.asm;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class PreviousReifiedTypeFilter implements Function1<Object, Boolean> {
   public static final PreviousReifiedTypeFilter INSTANCE = new PreviousReifiedTypeFilter();

   public final Boolean invoke(Object element) {
      Intrinsics.reifiedOperationMarker(3, "T");
      return element instanceof Object;
   }
}
