package si.seraph.mod.asm;

import kotlin.Pair;
import kotlin.TuplesKt;
import org.jetbrains.annotations.NotNull;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.MethodNode;

import si.seraph.mod.platform.ClientType;
import si.seraph.mod.util.KotlinDefaults;

public final class LCNetHandlerClientTransformer extends ClassHook {
   public LCNetHandlerClientTransformer() {
      super(new Pair[]{TuplesKt.to("com/lunarclient/bukkitapi/nethandler/client/LCNetHandlerClient", ClientType.Lunar)}, null, 2, null);
   }

   @Override
   public void transform(@NotNull ClassNode cn, @NotNull ClientType client) {
      for (MethodNode methodNode : cn.methods) {
         if (KotlinDefaults.startsWith(methodNode.desc, "(Lcom/lunarclient/bukkitapi/nethandler/client/LCPacketModSettings;", false, 2, null)) {
            methodNode.instructions.clear();
            methodNode.localVariables.clear();
            methodNode.tryCatchBlocks.clear();
            methodNode.exceptions.clear();
            methodNode.instructions.add(new InsnNode(177));
            methodNode.maxStack = 0;
         }
      }
   }
}
