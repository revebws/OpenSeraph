package si.seraph.mod.asm;

import java.util.Iterator;

import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.SoundEventAccessorComposite;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;

import si.seraph.mod.platform.ClientType;

public final class SoundManagerTransformer extends ClassHook {
   @NotNull
   public static final SoundManagerTransformerCompanion Companion = new SoundManagerTransformerCompanion(null);

   public SoundManagerTransformer() {
      super(new String[]{"net/minecraft/client/audio/SoundManager"});
   }

   public final void patchPlaySound(@NotNull ClassNode cn) {
      MethodNode methodNode = AsmExtensions.findMethod(cn, "func_148611_c(Lnet/minecraft/client/audio/ISound;)V");
      LabelNode labelNode = new LabelNode();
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
            && Intrinsics.areEqual(((MethodInsnNode)abstractInsnNode).owner, "net/minecraft/client/audio/SoundHandler")
            && Intrinsics.areEqual(
               ((MethodInsnNode)abstractInsnNode).name + ((MethodInsnNode)abstractInsnNode).desc,
               "func_147680_a(Lnet/minecraft/util/ResourceLocation;)Lnet/minecraft/client/audio/SoundEventAccessorComposite;"
            )) {
            match = element;
            break;
         }
      }

      insnList.insert(
         (AbstractInsnNode)match,
         AsmExtensions.buildInsnList(
            asmScope -> {
               asmScope.dup();
               asmScope.aload(1);
               asmScope.invokestatic(
                  Type.getInternalName(SoundManagerTransformer.class),
                  "onPlaySound",
                  "(Lnet/minecraft/client/audio/SoundEventAccessorComposite;Lnet/minecraft/client/audio/ISound;)Z"
               );
               asmScope.ifne(labelNode);
               return Unit.INSTANCE;
            }
         )
      );
      methodNode.instructions.add(AsmExtensions.buildInsnList(asmScope -> {
         asmScope.add(labelNode);
         Object[] local = new Object[]{cn.name};
         Object[] stack = new Object[]{"java/lang/Object"};
         asmScope.frameFull(local, stack);
         asmScope.pop();
         asmScope.return_();
         return Unit.INSTANCE;
      }));
   }

   public final void patchCategoryVolume(@NotNull ClassNode cn) {
      MethodNode methodNode = AsmExtensions.findMethod(cn, "func_148595_a(Lnet/minecraft/client/audio/SoundCategory;)F");

      for (AbstractInsnNode abstractInsnNode : methodNode.instructions) {
         if (abstractInsnNode.getOpcode() == 174) {
            methodNode.instructions.insertBefore(abstractInsnNode, AsmExtensions.buildInsnList(asmScope -> {
               asmScope.invokestatic(Type.getInternalName(SoundManagerTransformer.class), "onCategoryVolume", "(F)F");
               return Unit.INSTANCE;
            }));
         }
      }
   }

   @Override
   public void transform(@NotNull ClassNode cn, @NotNull ClientType client) {
      this.patchPlaySound(cn);
      this.patchCategoryVolume(cn);
   }

   @JvmStatic
   public static final boolean onPlaySound(@Nullable SoundEventAccessorComposite soundEventAccessorComposite, @NotNull ISound iSound) {
      return Companion.onPlaySound(soundEventAccessorComposite, iSound);
   }

   @JvmStatic
   public static final float onCategoryVolume(float volume) {
      return Companion.onCategoryVolume(volume);
   }
}
