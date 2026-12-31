package si.seraph.mod.asm;

import java.util.NoSuchElementException;

import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.entity.Entity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.MethodNode;

import si.seraph.mod.platform.ClientType;

public final class HitboxesTransformer extends ClassHook {
   @NotNull
   public static final HitboxesTransformerCompanion Companion = new HitboxesTransformerCompanion(null);

   public HitboxesTransformer() {
      super(ClientType.Badlion, new String[]{"net/badlion/client/mods/render/Hitboxes"});
   }

   @Override
   public void transform(@NotNull ClassNode cn, @NotNull ClientType client) {
      Iterable methods = cn.methods;
      Object match = null;
      boolean found = false;

      for (Object candidate : methods) {
         MethodNode methodNode = (MethodNode)candidate;
         if (Intrinsics.areEqual(methodNode.name, "getHitboxColorForEntity")) {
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
         MethodNode methodNode = (MethodNode)match;
         String internalName = Type.getReturnType(methodNode.desc).getInternalName();
         methodNode.instructions.insert(AsmExtensions.buildInsnList(asmScope -> {
            asmScope.aload(0);
            asmScope.invokestatic(Type.getInternalName(HitboxesTransformer.class), "onGetHitboxColor", "(Lnet/minecraft/entity/Entity;)Ljava/lang/Integer;");
            asmScope.dup();
            LabelNode labelNode = new LabelNode();
            asmScope.ifnull(labelNode);
            asmScope.new_(internalName);
            asmScope.dup_x1();
            asmScope.swap();
            asmScope.invokevirtual("java/lang/Integer", "intValue", "()I");
            asmScope.invokespecial(internalName, "<init>", "(I)V");
            asmScope.areturn();
            asmScope.add(labelNode);
            asmScope.frameSame1("java/lang/Integer");
            asmScope.pop();
            return Unit.INSTANCE;
         }));
      }
   }

   @JvmStatic
   @Nullable
   public static final Integer onGetHitboxColor(@NotNull Entity entity) {
      return Companion.onGetHitboxColor(entity);
   }
}
