package si.seraph.mod.asm;

import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import net.minecraft.entity.Entity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.MethodNode;

import si.seraph.mod.platform.ClientType;

public final class RenderManagerTransformer extends ClassHook {
   @NotNull
   public static final RenderManagerTransformerCompanion Companion = new RenderManagerTransformerCompanion(null);

   public RenderManagerTransformer() {
      super(new String[]{"net/minecraft/client/renderer/entity/RenderManager"});
   }

   public final void patchDebugBoundingBox(@NotNull ClassNode cn) {
      MethodNode methodNode = AsmExtensions.findMethod(cn, "func_85094_b(Lnet/minecraft/entity/Entity;DDDFF)V");
      methodNode.instructions.insert(AsmExtensions.buildInsnList(asmScope -> {
         asmScope.aload(1);
         asmScope.invokestatic(Type.getInternalName(RenderManagerTransformer.class), "onRenderDebugBoundingBox", "(Lnet/minecraft/entity/Entity;)V");
         return Unit.INSTANCE;
      }));

      for (AbstractInsnNode abstractInsnNode : methodNode.instructions) {
         if (abstractInsnNode.getOpcode() == 177) {
            methodNode.instructions.insertBefore(abstractInsnNode, AsmExtensions.buildInsnList(asmScope -> {
               asmScope.invokestatic(Type.getInternalName(RenderManagerTransformer.class), "onRenderDebugBoundingBoxPost", "()V");
               return Unit.INSTANCE;
            }));
         }
      }
   }

   public final void patchRenderEntityStatic(@NotNull ClassNode cn) {
      MethodNode methodNode = AsmExtensions.findMethod(cn, "func_147936_a(Lnet/minecraft/entity/Entity;FZ)Z");
      methodNode.instructions
         .insert(
            AsmExtensions.buildInsnList(
               asmScope -> {
                  LabelNode labelNode = new LabelNode();
                  asmScope.aload(1);
                  asmScope.fload(2);
                  asmScope.iload(3);
                  asmScope.invokestatic(
                     Type.getInternalName(RenderManagerTransformer.class), "onRenderEntityStatic", "(Lnet/minecraft/entity/Entity;FZ)Ljava/lang/Boolean;"
                  );
                  asmScope.dup();
                  asmScope.ifnonnull(labelNode);
                  asmScope.pop();
                  asmScope.iconst_0();
                  asmScope.ireturn();
                  asmScope.add(labelNode);
                  asmScope.frameSame1("java/lang/Boolean");
                  asmScope.invokevirtual("java/lang/Boolean", "booleanValue", "()Z");
                  asmScope.istore(3);
                  return Unit.INSTANCE;
               }
            )
         );
   }

   @Override
   public void transform(@NotNull ClassNode cn, @NotNull ClientType client) {
      this.patchDebugBoundingBox(cn);
      this.patchRenderEntityStatic(cn);
   }

   @JvmStatic
   @Nullable
   public static final Boolean onRenderEntityStatic(@NotNull Entity entity, float partialTicks, boolean hideDebugBox) {
      return Companion.onRenderEntityStatic(entity, partialTicks, hideDebugBox);
   }

   @JvmStatic
   public static final void onRenderDebugBoundingBox(@NotNull Entity entity) {
      Companion.onRenderDebugBoundingBox(entity);
   }

   @JvmStatic
   public static final void onRenderDebugBoundingBoxPost() {
      Companion.onRenderDebugBoundingBoxPost();
   }
}
