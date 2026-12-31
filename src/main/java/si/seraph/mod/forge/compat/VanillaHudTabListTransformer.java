package si.seraph.mod.forge.compat;

import org.jetbrains.annotations.NotNull;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.MethodNode;

import si.seraph.mod.asm.ClassHook;
import si.seraph.mod.platform.ClientType;

public class VanillaHudTabListTransformer extends ClassHook {
   public VanillaHudTabListTransformer() {
      super("org/polyfrost/vanillahud/hud/TabList$TabHud");
   }

   @Override
   public void transform(@NotNull ClassNode classNode, @NotNull ClientType clientType) {
      Object unused = null;
      MethodNode methodNode = new MethodNode(9, "seraph$isToggleMode", "()Z", null, null);
      methodNode.instructions.add(new FieldInsnNode(178, classNode.name, "displayMode", "Z"));
      methodNode.instructions.add(new InsnNode(172));
      classNode.methods.add(methodNode);
   }
}
