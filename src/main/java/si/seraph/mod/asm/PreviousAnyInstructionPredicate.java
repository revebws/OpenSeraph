package si.seraph.mod.asm;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.objectweb.asm.tree.AbstractInsnNode;

public final class PreviousAnyInstructionPredicate implements Function1 {
   public static final PreviousAnyInstructionPredicate INSTANCE = new PreviousAnyInstructionPredicate();

   public final Boolean invoke(AbstractInsnNode abstractInsnNode) {
      return true;
   }

   @Override
   public Object invoke(Object abstractInsnNode) {
      return this.invoke((AbstractInsnNode)abstractInsnNode);
   }

   static {
      Intrinsics.needClassReification();
   }
}
