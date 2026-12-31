package si.seraph.mod.asm;

import java.util.NoSuchElementException;

import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.IChatComponent;
import org.jetbrains.annotations.NotNull;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;

import si.seraph.mod.platform.ClientType;

public final class NameTagTransformer extends ClassHook {
   @NotNull
   public static final NameTagTransformerHooks hooks = new NameTagTransformerHooks(null);
   @NotNull
   private final String entityLivingBaseClass;
   @NotNull
   private final String renderNameMethod;
   @NotNull
   private final String getDisplayNameCall;

   public NameTagTransformer() {
      super(new String[]{"net/minecraft/client/renderer/entity/RendererLivingEntity"});
      this.entityLivingBaseClass = "net/minecraft/entity/EntityLivingBase";
      this.renderNameMethod = "func_177067_a(Lnet/minecraft/entity/EntityLivingBase;DDD)V";
      this.getDisplayNameCall = "net/minecraft/entity/EntityLivingBase.func_145748_c_()Lnet/minecraft/util/IChatComponent;";
   }

   public final void patchBadlion(@NotNull ClassNode cn) {
      MethodNode methodNode = AsmExtensions.findMethod(cn, this.renderNameMethod);
      methodNode.instructions.insert(AsmExtensions.buildInsnList(asmScope -> {
         asmScope.aload(1);
         asmScope.invokestatic(Type.getInternalName(NameTagHooks.class), "onRenderNamePre", "(L" + this.entityLivingBaseClass + ";)V");
         return Unit.INSTANCE;
      }));
      AsmExtensions.hookReturn(methodNode.instructions, hookReturnScope -> {
         hookReturnScope.invokestatic(Type.getInternalName(NameTagHooks.class), "onRenderNamePost", "()V");
         return Unit.INSTANCE;
      });
   }

   public final void patchLunar(@NotNull ClassNode cn) {
      int patchedCount = 0;

      for (MethodNode methodNode : cn.methods) {
         for (AbstractInsnNode abstractInsnNode : methodNode.instructions) {
            if (abstractInsnNode instanceof MethodInsnNode && Intrinsics.areEqual(((MethodInsnNode)abstractInsnNode).name, "bridge$getDisplayNameComponent")) {
               methodNode.instructions.insertBefore(abstractInsnNode, AsmExtensions.buildInsnList(asmScope -> {
                  asmScope.dup();
                  return Unit.INSTANCE;
               }));
               methodNode.instructions
                  .insert(
                     abstractInsnNode,
                     AsmExtensions.buildInsnList(
                        asmScope -> {
                           asmScope.swap();
                           asmScope.checkcast(this.entityLivingBaseClass);
                           asmScope.swap();
                           asmScope.invokestatic(
                              Type.getInternalName(AdventureNameTagHooks.class),
                              "getNameKyori",
                              "(L" + this.entityLivingBaseClass + ";Lnet/kyori/adventure/text/Component;)Lnet/kyori/adventure/text/Component;"
                           );
                           return Unit.INSTANCE;
                        }
                     )
                  );
               patchedCount++;
            }
         }
      }

      if (patchedCount <= 0) {
         String errorMessage = "failed to find bridge$getDisplayNameComponent";
         throw new IllegalStateException(errorMessage.toString());
      }
   }

   public final void patchForge(@NotNull ClassNode cn) {
      MethodNode methodNode = AsmExtensions.findMethod(cn, this.renderNameMethod);
      Iterable instructions = methodNode.instructions;
      InsnList insnList = methodNode.instructions;
      Object match = null;
      boolean found = false;

      for (Object candidate : instructions) {
         AbstractInsnNode abstractInsnNode = (AbstractInsnNode)candidate;
         if (abstractInsnNode instanceof MethodInsnNode && AsmExtensions.matchesCall((MethodInsnNode)abstractInsnNode, this.getDisplayNameCall)) {
            if (found) {
               throw new IllegalArgumentException("Collection contains more than one matching element.");
            }

            match = candidate;
            found = true;
         }
      }

      if (!found) {
         throw new NoSuchElementException("Collection contains no element matching the predicate.");
      } else {
         insnList.insert(
            (AbstractInsnNode)match,
            AsmExtensions.buildInsnList(
               asmScope -> {
                  asmScope.aload(1);
                  asmScope.swap();
                  asmScope.invokestatic(
                     this.hookOwnerName(),
                     "getNameICC",
                     "(Lnet/minecraft/entity/EntityLivingBase;Lnet/minecraft/util/IChatComponent;)Lnet/minecraft/util/IChatComponent;"
                  );
                  return Unit.INSTANCE;
               }
            )
         );
      }
   }

   @Override
   public void transform(@NotNull ClassNode cn, @NotNull ClientType client) {
      switch (NameTagClientSwitchMap.ordinalMap[client.ordinal()]) {
         case 1:
            this.patchForge(cn);
            break;
         case 2:
            this.patchLunar(cn);
            break;
         case 3:
            this.patchBadlion(cn);
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }
   }

   @JvmStatic
   @NotNull
   public static final String getNameString(@NotNull EntityLivingBase entityLivingBase, @NotNull String name) {
      return hooks.getNameString(entityLivingBase, name);
   }

   @JvmStatic
   @NotNull
   public static final IChatComponent getNameICC(@NotNull EntityLivingBase entityLivingBase, @NotNull IChatComponent iChatComponent) {
      return hooks.getNameICC(entityLivingBase, iChatComponent);
   }
}
