package si.seraph.mod.asm;

import org.jetbrains.annotations.NotNull;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.InsnList;

final class NestedAsmBuilder extends AsmBuilder {
   @NotNull
   private final MethodVisitor parent;

   public NestedAsmBuilder(@NotNull MethodVisitor parent) {
      this.parent = parent;
   }

   @Override
   public void add(@NotNull AbstractInsnNode receiver) {
      receiver.accept(this.parent);
   }

   @Override
   public void add(@NotNull InsnList receiver) {
      receiver.accept(this.parent);
   }
}
