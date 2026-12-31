package si.seraph.mod.asm;

import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodNode;

import si.seraph.mod.platform.ClientType;

public final class EntityRendererTransformer extends ClassHook {
   @NotNull
   public static final EntityRendererTransformerCompanion Companion = new EntityRendererTransformerCompanion(null);

   public EntityRendererTransformer() {
      super(new String[]{"net/minecraft/client/renderer/EntityRenderer"});
   }

   @Override
   public void transform(@NotNull ClassNode cn, @NotNull ClientType client) {
      MethodNode methodNode = AsmExtensions.findMethod(cn, "func_181560_a(FJ)V");
      AsmExtensions.hookStart(methodNode.instructions, hookStartScope -> {
         hookStartScope.invokestatic(this.hookOwnerName(), "preRenderTick", "()V");
         return Unit.INSTANCE;
      });
      AsmExtensions.hookReturn(methodNode.instructions, hookReturnScope -> {
         hookReturnScope.invokestatic(this.hookOwnerName(), "postRenderTick", "()V");
         return Unit.INSTANCE;
      });
   }

   @JvmStatic
   public static final void preRenderTick() {
      Companion.preRenderTick();
   }

   @JvmStatic
   public static final void postRenderTick() {
      Companion.postRenderTick();
   }
}
