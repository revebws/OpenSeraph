package si.seraph.mod.asm;

import kotlin.jvm.functions.Function1;
import org.objectweb.asm.tree.MethodInsnNode;

public final class MethodCallFilter implements Function1<Object, Boolean> {
   public static final MethodCallFilter INSTANCE = new MethodCallFilter();

   public final Boolean invoke(Object element) {
      return element instanceof MethodInsnNode;
   }
}
