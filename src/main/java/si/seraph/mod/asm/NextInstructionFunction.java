package si.seraph.mod.asm;

import kotlin.jvm.functions.Function1;
import org.objectweb.asm.tree.AbstractInsnNode;

public final class NextInstructionFunction implements Function1<AbstractInsnNode, AbstractInsnNode> {
   public static final NextInstructionFunction INSTANCE = new NextInstructionFunction();

   public final AbstractInsnNode invoke(AbstractInsnNode abstractInsnNode) {
      return abstractInsnNode.getNext();
   }
}
