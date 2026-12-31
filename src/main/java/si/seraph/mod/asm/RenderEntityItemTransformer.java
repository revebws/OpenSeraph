package si.seraph.mod.asm;

import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import net.minecraft.entity.item.EntityItem;
import org.jetbrains.annotations.NotNull;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.MethodNode;

import si.seraph.mod.platform.ClientType;

public final class RenderEntityItemTransformer extends ClassHook {
   @NotNull
   public static final RenderEntityItemTransformerCompanion Companion = new RenderEntityItemTransformerCompanion(null);

   public RenderEntityItemTransformer() {
      super(new String[]{"net/minecraft/client/renderer/entity/RenderEntityItem"});
   }

   @Override
   public void transform(@NotNull ClassNode cn, @NotNull ClientType client) {
      MethodNode methodNode = AsmExtensions.findMethod(cn, "func_76986_a(Lnet/minecraft/entity/item/EntityItem;DDDFF)V");
      methodNode.instructions.insert(AsmExtensions.buildInsnList(asmScope -> {
         LabelNode labelNode = new LabelNode();
         asmScope.aload(1);
         asmScope.invokestatic(Type.getInternalName(RenderEntityItemTransformer.class), "onRenderEntityItem", "(Lnet/minecraft/entity/item/EntityItem;)Z");
         asmScope.ifeq(labelNode);
         asmScope.return_();
         asmScope.add(labelNode);
         asmScope.frameSame();
         return Unit.INSTANCE;
      }));
   }

   @JvmStatic
   public static final boolean onRenderEntityItem(@NotNull EntityItem entityItem) {
      return Companion.onRenderEntityItem(entityItem);
   }
}
