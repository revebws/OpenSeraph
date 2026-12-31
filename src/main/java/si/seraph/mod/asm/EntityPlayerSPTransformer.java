package si.seraph.mod.asm;

import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import net.minecraft.client.entity.EntityPlayerSP;
import org.jetbrains.annotations.NotNull;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.MethodNode;

import si.seraph.mod.platform.ClientType;

public final class EntityPlayerSPTransformer extends ClassHook {
   @NotNull
   public static final EntityPlayerSPTransformerHooks hooks = new EntityPlayerSPTransformerHooks(null);

   public EntityPlayerSPTransformer() {
      super(new String[]{"net/minecraft/client/entity/EntityPlayerSP"});
   }

   @Override
   public void transform(@NotNull ClassNode cn, @NotNull ClientType client) {
      MethodNode methodNode = AsmExtensions.findMethod(cn, "func_71040_bB(Z)Lnet/minecraft/entity/item/EntityItem;");
      methodNode.instructions.insert(AsmExtensions.buildInsnList(asmScope -> {
         asmScope.aload(0);
         asmScope.iload(1);
         asmScope.invokestatic(Type.getInternalName(EntityPlayerSPTransformer.class), "onDropItem", "(Lnet/minecraft/client/entity/EntityPlayerSP;Z)Z");
         LabelNode labelNode = new LabelNode();
         asmScope.ifeq(labelNode);
         asmScope.aconst_null();
         asmScope.areturn();
         asmScope.add(labelNode);
         asmScope.frameSame();
         return Unit.INSTANCE;
      }));
   }

   @JvmStatic
   public static final boolean onDropItem(@NotNull EntityPlayerSP entityPlayerSP, boolean dropStack) {
      return hooks.onDropItem(entityPlayerSP, dropStack);
   }
}
