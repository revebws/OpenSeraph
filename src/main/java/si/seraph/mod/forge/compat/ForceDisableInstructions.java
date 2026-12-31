package si.seraph.mod.forge.compat;

import org.objectweb.asm.Type;
import org.objectweb.asm.tree.FrameNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.MethodInsnNode;

class ForceDisableInstructions extends InsnList {
   final ForceDisableTransformer forceDisableTransformer;

   ForceDisableInstructions(ForceDisableTransformer forceDisableTransformer) {
      this.forceDisableTransformer = forceDisableTransformer;
      LabelNode labelNode = new LabelNode();
      this.add(new MethodInsnNode(184, Type.getInternalName(ForceDisableTransformer.class), "hookForceDisable", "()Z", false));
      this.add(new JumpInsnNode(153, labelNode));
      this.add(new InsnNode(4));
      this.add(new InsnNode(172));
      this.add(labelNode);
      this.add(new FrameNode(3, 0, null, 0, null));
   }
}
