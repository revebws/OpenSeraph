package si.seraph.mod.asm;

import java.util.NoSuchElementException;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import net.minecraft.client.particle.EntityFX;
import org.jetbrains.annotations.NotNull;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;

import si.seraph.mod.platform.ClientType;

public final class ForgeEffectRendererTransformer extends ClassHook {
   @NotNull
   public static final ForgeEffectRendererTransformerHooks hooks = new ForgeEffectRendererTransformerHooks(null);

   public ForgeEffectRendererTransformer() {
      super(
         new Pair[]{
         TuplesKt.to("net/minecraft/client/particle/EffectRenderer", ClientType.Badlion),
         TuplesKt.to("net/minecraft/client/particle/EffectRenderer", ClientType.Forge)
      },
         null,
         2,
         null
      );
   }

   @Override
   public void transform(@NotNull ClassNode cn, @NotNull ClientType client) {
      MethodNode methodNode = AsmExtensions.findMethod(cn, "func_178927_a(IDDDDDD[I)Lnet/minecraft/client/particle/EntityFX;");
      LabelNode labelNode = new LabelNode();
      Iterable instructions = methodNode.instructions;
      InsnList insnList = methodNode.instructions;

      for (Object element : instructions) {
         AbstractInsnNode abstractInsnNode = (AbstractInsnNode)element;
         if (abstractInsnNode instanceof MethodInsnNode
            && AsmExtensions.matchesCall(
               (MethodInsnNode)abstractInsnNode, "net/minecraft/client/particle/EffectRenderer.func_78873_a(Lnet/minecraft/client/particle/EntityFX;)V"
            )) {
            insnList.insertBefore((AbstractInsnNode)element, AsmExtensions.buildInsnList(asmScope -> {
               asmScope.dup();
               asmScope.iload(1);
               asmScope.invokestatic(Type.getInternalName(ForgeEffectRendererTransformer.class), "onSpawnParticle", "(Lnet/minecraft/client/particle/EntityFX;I)Z");
               asmScope.ifne(labelNode);
               return Unit.INSTANCE;
            }));
            methodNode.instructions.add(AsmExtensions.buildInsnList(asmScope -> {
               asmScope.add(labelNode);
               Object[] local = new Object[]{cn.name};
               Object[] stack = new Object[]{"java/lang/Object", "net/minecraft/client/particle/EntityFX"};
               asmScope.frameFull(local, stack);
               asmScope.swap();
               asmScope.pop();
               asmScope.areturn();
               return Unit.INSTANCE;
            }));
            return;
         }
      }

      throw new NoSuchElementException("Collection contains no element matching the predicate.");
   }

   @JvmStatic
   public static final boolean onSpawnParticle(@NotNull EntityFX entityFX, int particleId) {
      return hooks.onSpawnParticle(entityFX, particleId);
   }
}
