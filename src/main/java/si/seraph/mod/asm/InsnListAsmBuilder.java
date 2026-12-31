package si.seraph.mod.asm;

import org.jetbrains.annotations.NotNull;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.InsnList;

final class InsnListAsmBuilder extends AsmBuilder {
   @NotNull
   private final InsnList insnList = new InsnList();

   public InsnListAsmBuilder() {
   }

   @NotNull
   public final InsnList getInsnList() {
      return this.insnList;
   }

   @Override
   public void add(@NotNull AbstractInsnNode receiver) {
      this.insnList.add(receiver);
   }

   @Override
   public void add(@NotNull InsnList receiver) {
      this.insnList.add(receiver);
   }
}
