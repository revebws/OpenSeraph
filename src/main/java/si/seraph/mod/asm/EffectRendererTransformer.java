package si.seraph.mod.asm;

import java.util.Iterator;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;

import si.seraph.mod.platform.ClientType;

public final class EffectRendererTransformer extends ClassHook {
   @NotNull
   public static final EffectRendererTransformerCompanion Companion = new EffectRendererTransformerCompanion(null);

   public EffectRendererTransformer() {
      super(new Pair[]{TuplesKt.to("net/minecraft/client/particle/EffectRenderer", ClientType.Lunar)}, null, 2, null);
   }

   @Override
   public void transform(@NotNull ClassNode cn, @NotNull ClientType client) {
      MethodNode spawnMethod = AsmExtensions.findMethodOrNull(cn, "func_178927_a(IDDDDDD[I)Lnet/minecraft/client/particle/EntityFX;");
      if (spawnMethod != null) {
         MethodNode methodNode = spawnMethod;
         Iterable instructions = methodNode.instructions;
         Iterator iterator = instructions.iterator();
         AbstractInsnNode addEffectCall;

         while (true) {
            if (!iterator.hasNext()) {
               addEffectCall = null;
               break;
            }

            AbstractInsnNode instruction = (AbstractInsnNode)iterator.next();
            if (instruction instanceof MethodInsnNode
               && AsmExtensions.matchesCall(
                  (MethodInsnNode)instruction, "net/minecraft/client/particle/EffectRenderer.func_78873_a(Lnet/minecraft/client/particle/EntityFX;)V"
               )) {
               addEffectCall = instruction;
               break;
            }
         }

         if (addEffectCall != null) {
            AbstractInsnNode abstractInsnNode = addEffectCall;
            LabelNode labelNode = new LabelNode();
            methodNode.instructions.insertBefore(abstractInsnNode, AsmExtensions.buildInsnList(asmScope -> {
               asmScope.dup();
               asmScope.iload(1);
               asmScope.invokestatic(Type.getInternalName(EffectRendererTransformer.class), "onSpawnParticle", "(Ljava/lang/Object;I)Z");
               asmScope.ifeq(labelNode);
               asmScope.pop();
               asmScope.aconst_null();
               asmScope.areturn();
               asmScope.add(labelNode);
               return Unit.INSTANCE;
            }));
         }
      }
   }

   @JvmStatic
   public static final boolean onSpawnParticle(@Nullable Object particle, int particleId) {
      return Companion.onSpawnParticle(particle, particleId);
   }
}
