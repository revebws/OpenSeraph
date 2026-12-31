package si.seraph.mod.asm;

import kotlin.jvm.functions.Function1;
import org.objectweb.asm.tree.VarInsnNode;

public final class VarInstructionFilter implements Function1<Object, Boolean> {
   public static final VarInstructionFilter INSTANCE = new VarInstructionFilter();

   public final Boolean invoke(Object element) {
      return element instanceof VarInsnNode;
   }
}
