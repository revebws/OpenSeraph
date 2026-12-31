package si.seraph.mod.asm;

import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodNode;

import si.seraph.mod.platform.ClientType;

public final class ItemStackTransformer extends ClassHook {
   @NotNull
   public static final ItemStackTransformerCompanion Companion = new ItemStackTransformerCompanion(null);

   public ItemStackTransformer() {
      super(new String[]{"net/minecraft/item/ItemStack"});
   }

   @Override
   public void transform(@NotNull ClassNode cn, @NotNull ClientType client) {
      MethodNode methodNode = AsmExtensions.findMethod(
         cn, "func_77950_b(Lnet/minecraft/world/World;Lnet/minecraft/entity/player/EntityPlayer;)Lnet/minecraft/item/ItemStack;"
      );

      for (AbstractInsnNode abstractInsnNode : methodNode.instructions) {
         if (abstractInsnNode.getOpcode() == 176) {
            methodNode.instructions
               .insertBefore(
                  abstractInsnNode,
                  AsmExtensions.buildInsnList(
                     asmScope -> {
                        asmScope.dup();
                        asmScope.aload(0);
                        asmScope.aload(2);
                        asmScope.invokestatic(
                           Type.getInternalName(ItemStackTransformer.class),
                           "onItemUseFinish",
                           "(Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ItemStack;Lnet/minecraft/entity/player/EntityPlayer;)V"
                        );
                        return Unit.INSTANCE;
                     }
                  )
               );
         }
      }
   }

   @JvmStatic
   public static final void onItemUseFinish(@NotNull ItemStack itemStack, @NotNull ItemStack oldItem, @NotNull EntityPlayer entityPlayer) {
      Companion.onItemUseFinish(itemStack, oldItem, entityPlayer);
   }
}
