package si.seraph.mod.asm;

import java.util.Iterator;
import java.util.List;

import kotlin.Unit;
import kotlin.collections.IntIterator;
import kotlin.jvm.JvmStatic;
import kotlin.ranges.IntRange;
import net.minecraft.util.AxisAlignedBB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.MethodNode;

import si.seraph.mod.platform.ClientType;

public final class RenderGlobalTransformer extends ClassHook {
   @NotNull
   public static final RenderGlobalTransformerCompanion Companion = new RenderGlobalTransformerCompanion(null);

   public RenderGlobalTransformer() {
      super(new String[]{"net/minecraft/client/renderer/RenderGlobal"});
   }

   @Override
   public void transform(@NotNull ClassNode cn, @NotNull ClientType client) {
      MethodNode methodNode = AsmExtensions.findMethod(cn, "func_181563_a(Lnet/minecraft/util/AxisAlignedBB;IIII)V");
      methodNode.instructions.insert(AsmExtensions.buildInsnList(asmScope -> {
         Object unused = null;
         asmScope.aload(0);
         Iterable iterable = new IntRange(1, 4);
         Iterator iterator = iterable.iterator();

         while (iterator.hasNext()) {
            int varIndex = ((IntIterator)iterator).nextInt();
            asmScope.iload(varIndex);
         }

         asmScope.invokestatic(Type.getInternalName(RenderGlobalTransformer.class), "getEvent", "(Lnet/minecraft/util/AxisAlignedBB;IIII)Ljava/util/List;");
         asmScope.dup();
         LabelNode labelNode = new LabelNode();
         asmScope.ifnonnull(labelNode);
         asmScope.pop();
         asmScope.return_();
         asmScope.add(labelNode);
         asmScope.frameSame1("java/util/List");
         asmScope.dup();
         asmScope.iconst_0();
         asmScope.invokeinterface("java/util/List", "get", "(I)Ljava/lang/Object;");
         asmScope.checkcast("net/minecraft/util/AxisAlignedBB");
         asmScope.astore(0);
         Iterable argumentSlots = new IntRange(1, 4);
         Iterator slotIterator = argumentSlots.iterator();

         while (slotIterator.hasNext()) {
            int cst = ((IntIterator)slotIterator).nextInt();
            asmScope.dup();
            AsmExtensions.pushInt(asmScope, cst);
            asmScope.invokeinterface("java/util/List", "get", "(I)Ljava/lang/Object;");
            asmScope.checkcast("java/lang/Integer");
            asmScope.invokevirtual("java/lang/Integer", "intValue", "()I");
            asmScope.istore(cst);
         }

         asmScope.pop();
         return Unit.INSTANCE;
      }));
   }

   @JvmStatic
   @Nullable
   public static final List<Object> getEvent(@NotNull AxisAlignedBB axisAlignedBB, int red, int green, int blue, int alpha) {
      return Companion.getEvent(axisAlignedBB, red, green, blue, alpha);
   }
}
