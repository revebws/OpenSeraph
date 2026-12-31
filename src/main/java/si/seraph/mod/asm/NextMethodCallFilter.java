package si.seraph.mod.asm;

import kotlin.jvm.functions.Function1;
import org.objectweb.asm.tree.MethodInsnNode;

public final class NextMethodCallFilter implements Function1<Object, Boolean> {
   public static final NextMethodCallFilter INSTANCE = new NextMethodCallFilter();

   public final Boolean invoke(Object element) {
      return element instanceof MethodInsnNode;
   }
}
