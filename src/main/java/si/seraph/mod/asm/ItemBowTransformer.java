package si.seraph.mod.asm;

import java.util.Iterator;

import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;

import si.seraph.mod.platform.ClientType;

public final class ItemBowTransformer extends ClassHook {
   @NotNull
   public static final ItemBowTransformerCompanion Companion = new ItemBowTransformerCompanion(null);

   public ItemBowTransformer() {
      super(new String[]{"net/minecraft/item/ItemBow"});
   }

   @Override
   public void transform(@NotNull ClassNode cn, @NotNull ClientType client) {
      MethodNode methodNode = AsmExtensions.findMethod(
         cn, "func_77615_a(Lnet/minecraft/item/ItemStack;Lnet/minecraft/world/World;Lnet/minecraft/entity/player/EntityPlayer;I)V"
      );
      Iterable instructions = methodNode.instructions;
      InsnList insnList = methodNode.instructions;
      Iterator iterator = instructions.iterator();

      Object match;
      while (true) {
         if (!iterator.hasNext()) {
            match = null;
            break;
         }

         Object element = iterator.next();
         AbstractInsnNode abstractInsnNode = (AbstractInsnNode)element;
         if (abstractInsnNode instanceof MethodInsnNode
            && Intrinsics.areEqual(((MethodInsnNode)abstractInsnNode).owner, cn.name)
            && Intrinsics.areEqual(
               ((MethodInsnNode)abstractInsnNode).name + ((MethodInsnNode)abstractInsnNode).desc, "func_77626_a(Lnet/minecraft/item/ItemStack;)I"
            )) {
            match = element;
            break;
         }
      }

      insnList.insert((AbstractInsnNode)match, AsmExtensions.buildInsnList(asmScope -> {
         asmScope.invokestatic(Type.getInternalName(ItemBowTransformer.class), "onPlayerStoppedUsing", "()V");
         return Unit.INSTANCE;
      }));
   }

   @JvmStatic
   public static final void onPlayerStoppedUsing() {
      Companion.onPlayerStoppedUsing();
   }
}
