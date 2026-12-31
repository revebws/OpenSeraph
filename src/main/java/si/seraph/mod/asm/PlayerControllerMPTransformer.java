package si.seraph.mod.asm;

import java.util.List;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.ranges.IntRange;
import net.minecraft.entity.player.EntityPlayer;
import org.jetbrains.annotations.NotNull;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodNode;

import si.seraph.mod.platform.ClientType;

public final class PlayerControllerMPTransformer extends ClassHook {
   @NotNull
   public static final PlayerControllerMPTransformerHooks hooks = new PlayerControllerMPTransformerHooks(null);

   public PlayerControllerMPTransformer() {
      super(new String[]{"net/minecraft/client/multiplayer/PlayerControllerMP"});
   }

   @Override
   public void transform(@NotNull ClassNode cn, @NotNull ClientType client) {
      MethodNode methodNode = AsmExtensions.findMethod(cn, "func_78753_a(IIIILnet/minecraft/entity/player/EntityPlayer;)Lnet/minecraft/item/ItemStack;");
      methodNode.instructions
         .insert(
            AsmExtensions.buildInsnList(
               asmScope -> {
                  asmScope.iload(2);
                  asmScope.iload(3);
                  asmScope.iload(4);
                  asmScope.aload(5);
                  asmScope.invokestatic(
                     Type.getInternalName(PlayerControllerMPTransformer.class),
                     "onWindowClick",
                     "(IIILnet/minecraft/entity/player/EntityPlayer;)Ljava/util/List;"
                  );

                  for (Object element : CollectionsKt.zip(new IntRange(0, 2), new IntRange(2, 4))) {
                     Pair indexAndSlot = (Pair)element;
                     int cst = ((Number)indexAndSlot.component1()).intValue();
                     int localSlot = ((Number)indexAndSlot.component2()).intValue();
                     asmScope.dup();
                     AsmExtensions.pushInt(asmScope, cst);
                     asmScope.invokeinterface("java/util/List", "get", "(I)Ljava/lang/Object;");
                     asmScope.checkcast("java/lang/Integer");
                     asmScope.invokevirtual("java/lang/Integer", "intValue", "()I");
                     asmScope.istore(localSlot);
                  }

                  asmScope.iconst_3();
                  asmScope.invokeinterface("java/util/List", "get", "(I)Ljava/lang/Object;");
                  asmScope.checkcast("net/minecraft/entity/player/EntityPlayer");
                  asmScope.astore(5);
                  return Unit.INSTANCE;
               }
            )
         );
   }

   @JvmStatic
   @NotNull
   public static final List<Object> onWindowClick(int slotId, int mouseButton, int clickMode, @NotNull EntityPlayer entityPlayer) {
      return hooks.onWindowClick(slotId, mouseButton, clickMode, entityPlayer);
   }
}
