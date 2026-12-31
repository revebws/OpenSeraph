package si.seraph.mod.asm;

import kotlin.jvm.functions.Function1;
import org.objectweb.asm.tree.AbstractInsnNode;

public final class PreviousInstructionFunction implements Function1<AbstractInsnNode, AbstractInsnNode> {
   public static final PreviousInstructionFunction INSTANCE = new PreviousInstructionFunction();

   public final AbstractInsnNode invoke(AbstractInsnNode abstractInsnNode) {
      return abstractInsnNode.getPrevious();
   }
}
